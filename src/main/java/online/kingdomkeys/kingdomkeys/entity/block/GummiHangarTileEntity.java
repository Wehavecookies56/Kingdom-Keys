package online.kingdomkeys.kingdomkeys.entity.block;

import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiBlockBase;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCostLevel;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiHangarBlock;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.entity.GummiPieceEntity;
import online.kingdomkeys.kingdomkeys.entity.GummiShipEntity;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.item.GummiCostChipItem;
import online.kingdomkeys.kingdomkeys.item.GummiShipBlueprintItem;
import online.kingdomkeys.kingdomkeys.item.ModComponents;
import online.kingdomkeys.kingdomkeys.lib.GummiStructure;
import online.kingdomkeys.kingdomkeys.lib.LineDisplay;
import online.kingdomkeys.kingdomkeys.menu.GummiHangarMenu;
import online.kingdomkeys.kingdomkeys.util.Utils;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GummiHangarTileEntity extends BlockEntity implements MenuProvider {
	public static final int NUMBER_OF_SLOTS = 3;
	public static final int COST_SLOT = 2;
	private final ItemStackHandler itemStackHandler = createInventory();
	public final Lazy<IItemHandler> inventory = Lazy.of(() -> itemStackHandler);
	private String lastShipName = "";
	private LineDisplay areaWidth = LineDisplay.OFF, areaDepth = LineDisplay.OFF;
	private int areaLevel = GummiHangarBlock.MAX_LEVEL;
	/** The size of the area when the blueprint was placed, so resizing it does not move the hologram. 0 if it has not been placed */
	private int blueprintSize;

    public int burnTime;
    private int buildCooldown;
    private boolean building;
    public int maxBurnTime;

    public HangarEnergyStorage energyStorage = Utils.getEnergyStoragePerLevel(0);

	public GummiHangarTileEntity(BlockPos pos, BlockState state) {
		super(ModEntities.TYPE_GUMMI_HANGAR.get(), pos, state);
	}

	public void setLastShipName(String name) {
        this.lastShipName = name;
        setChanged();
        this.getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_ALL);
    }

	/** The ship being imported keeps the name its blueprint has */
	public void useBlueprintName() {
		String name = itemStackHandler.getStackInSlot(0).getOrDefault(ModComponents.BLUEPRINT_NAME, "");
		if (!name.isEmpty()) {
			setLastShipName(name);
		}
	}

	/** Shows the blueprint in the current area, or where it was if its ship is half built */
	public void loadBlueprint() {
		useBlueprintName();
		if (blueprintSize == 0 || plateBounds() == null) {
			placeBlueprint();
		}
	}

	public void placeBlueprint() {
		blueprintSize = getAreaSize();
		setChanged();
		getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
	}

	/** The corners of the blocks in the build area, null if there are none */
	@Nullable
	public int[] plateBounds() {
		return Utils.occupiedBounds(Utils.getGummiStructureWithFacing(Util.NIL_UUID, "", getLevel(), getBlockPos(), getBlockState().getValue(GummiHangarBlock.FACING), getAreaSize()));
	}

	/** Whether the area can go down a size without cutting the ship in it, nor the hologram it is being built from */
	public boolean canShrinkArea(@Nullable int[] plateBounds) {
		int size = getAreaSize();
		if (plateBounds == null) {
			return true;
		}
		GummiStructure blueprint = itemStackHandler.getStackInSlot(0).get(ModComponents.GUMMI_STRUCTURE);
		GummiStructure hologram = blueprint != null && getBlockState().getValue(GummiHangarBlock.DISPLAY_BLUEPRINT) ? fitted(blueprint, size) : null;
		return Utils.fitsSmallerArea(plateBounds, size) && (hologram == null || Utils.fitsSmallerArea(Utils.occupiedBounds(hologram), size));
	}

	public String getLastShipName() {
		return lastShipName;
	}

	/** The side of the build area, which can be set smaller than what the level of the hangar allows */
	public int getAreaSize() {
		return GummiHangarBlock.getSize(Math.min(areaLevel, getBlockState().getValue(GummiHangarBlock.LEVEL)));
	}

	public void resizeArea(boolean bigger) {
		int level = getBlockState().getValue(GummiHangarBlock.LEVEL);
		int resized = Mth.clamp(Math.min(areaLevel, level) + (bigger ? 1 : -1), 0, level);
		// At its biggest it keeps growing with the upgrades
		areaLevel = resized == level ? GummiHangarBlock.MAX_LEVEL : resized;
		setChanged();
		getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
	}

	public LineDisplay getAreaWidth() {
		return areaWidth;
	}

	public LineDisplay getAreaDepth() {
		return areaDepth;
	}

	/** Moves one of the two on to its next option. An outline needs both, so they turn on and off together */
	public void cycleArea(boolean depth) {
		LineDisplay next = (depth ? areaDepth : areaWidth).next();
		LineDisplay other = depth ? areaWidth : areaDepth;
		if (next == LineDisplay.OFF || other == LineDisplay.OFF) {
			other = next;
		}
		areaWidth = depth ? other : next;
		areaDepth = depth ? next : other;
		setChanged();
		getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
	}

	/** Sets both to odd or even, matching the ship in the build area */
	public void detectArea() {
		int[] bounds = plateBounds();
		if (bounds == null) {
			return;
		}
		areaWidth = (bounds[1] - bounds[0] + 1) % 2 == 0 ? LineDisplay.EVEN : LineDisplay.ODD;
		areaDepth = (bounds[5] - bounds[4] + 1) % 2 == 0 ? LineDisplay.EVEN : LineDisplay.ODD;
		setChanged();
		getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
	}

    public boolean isBuilding() {
        return building;
    }

    public void setBuilding(boolean building) {
        this.building = building;
        setChanged();
        getLevel().sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_ALL);
    }

    public int getMaxEnergy() {
        return energyStorage.getMaxEnergyStored();
    }

    private ItemStackHandler createInventory() {
		return new ItemStackHandler(NUMBER_OF_SLOTS) {
			@Override
			public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
                return switch (slot) {
                    case 0 -> stack.getItem() instanceof GummiShipBlueprintItem;
                    case COST_SLOT -> stack.getItem() instanceof GummiCostChipItem;
                    default -> stack.getBurnTime(RecipeType.SMELTING) > 0;
                };
			}

			@Override
			public int getSlotLimit(int slot) {
				return slot == COST_SLOT ? GummiCostLevel.maxChips(getBlockState().getValue(GummiHangarBlock.LEVEL)) : super.getSlotLimit(slot);
			}

			@Override
			protected void onContentsChanged(int slot) {
                if (slot == 0 && level != null && !level.isClientSide) {
                    blueprintSize = 0;
                    setChanged();
                    level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
                    // Remove display if blueprint is removed
                    getLevel().setBlockAndUpdate(getBlockPos(), getBlockState().setValue(GummiHangarBlock.DISPLAY_BLUEPRINT, false));
                } else if (slot == COST_SLOT && level != null && !level.isClientSide) {
                    // Increasing the limit updates the hologram too
                    setChanged();
                    level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
                }
				super.onContentsChanged(slot);
			}
		};
	}

	@Override
	public void loadAdditional(CompoundTag compound, HolderLookup.Provider provider) {
		super.loadAdditional(compound, provider);
		CompoundTag invCompound = compound.getCompound("inv");
		invCompound.putInt("Size", NUMBER_OF_SLOTS); // Hangars from older versions were saved with fewer slots
		itemStackHandler.deserializeNBT(provider, invCompound);

		if (compound.contains("LastShipName"))
			lastShipName = compound.getString("LastShipName");
		areaWidth = LineDisplay.values()[Mth.clamp(compound.getInt("AreaWidth"), 0, LineDisplay.values().length - 1)];
		areaDepth = LineDisplay.values()[Mth.clamp(compound.getInt("AreaDepth"), 0, LineDisplay.values().length - 1)];
		areaLevel = compound.contains("AreaLevel") ? compound.getInt("AreaLevel") : GummiHangarBlock.MAX_LEVEL;
		blueprintSize = compound.getInt("BlueprintSize");
        building = compound.getBoolean("Building");
        burnTime = compound.getInt("BurnTime");
        maxBurnTime = compound.getInt("MaxBurnTime");
        if(compound.contains("EnergyFE"))
            energyStorage.deserializeNBT(provider,compound.getCompound("EnergyFE"));
        servicing = compound.getBoolean("Servicing");
        tooManyCores = compound.getBoolean("TooManyCores");
    }

	@Override
	protected void saveAdditional(CompoundTag compound, HolderLookup.Provider provider) {
		super.saveAdditional(compound, provider);
		compound.put("inv", itemStackHandler.serializeNBT(provider));
		compound.putString("LastShipName", lastShipName);
		compound.putInt("AreaWidth", areaWidth.ordinal());
		compound.putInt("AreaDepth", areaDepth.ordinal());
		compound.putInt("AreaLevel", areaLevel);
		compound.putInt("BlueprintSize", blueprintSize);

        compound.putBoolean("Building", building);
        compound.putInt("BurnTime", burnTime);
        compound.putInt("MaxBurnTime", maxBurnTime);
        compound.put("EnergyFE", energyStorage.serializeNBT(provider));
        compound.putBoolean("Servicing", servicing);
        compound.putBoolean("TooManyCores", tooManyCores);
    }

	@Override
	public Component getDisplayName() {
		return Component.translatable("container.gummi_hangar");
	}

	@Nullable
	@Override
	public AbstractContainerMenu createMenu(int windowID, Inventory playerInventory, Player playerEntity) {
		return new GummiHangarMenu(windowID, playerInventory, this);
	}

	@Nullable
	@Override
	public ClientboundBlockEntityDataPacket getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
		loadAdditional(tag, registries);
	}

	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
		CompoundTag tag = new CompoundTag();
		saveAdditional(tag, pRegistries);
		return tag;
	}

    // The speeds are per tick and hangar level
    private static final int BURN_SPEED = 5, ENERGY_PER_BURN_MULTIPLIER = 1, REFUEL_SPEED = 160;

    // Not limited by the extraction rate of the storage, which is for cables and saved with each hangar
    private int takeFuel(int amount) {
        int taken = Math.min(amount, energyStorage.getEnergyStored());
        energyStorage.setEnergy(energyStorage.getEnergyStored() - taken);
        return taken;
    }

    public static <T> void tick(Level level, BlockPos pos, BlockState state, T blockEntity) {
        if (blockEntity instanceof GummiHangarTileEntity hangar) {
            if (level == null || level.isClientSide)
                return;

            //If has some combustible store it
	        if (hangar.burnTime > 0 && hangar.energyStorage.getEnergyStored() < hangar.getMaxEnergy()) {
		        int burnt = Math.min((state.getValue(GummiHangarBlock.LEVEL) + 1) * BURN_SPEED, hangar.burnTime);
		        hangar.burnTime -= burnt;
		        hangar.energyStorage.receiveEnergy(burnt * ENERGY_PER_BURN_MULTIPLIER, false);
	        }
            //If has finished consuming find a new combustible
            if (hangar.burnTime <= 0 && hangar.energyStorage.getEnergyStored() < hangar.getMaxEnergy()) {
                hangar.maxBurnTime = 0;
                ItemStack fuelStack = hangar.inventory.get().getStackInSlot(1);
                int fuel = fuelStack.getBurnTime(RecipeType.SMELTING);
                if (fuel > 0) {
                    hangar.burnTime = fuel;
                    hangar.maxBurnTime = fuel;
                    ItemStack remainder = fuelStack.getCraftingRemainingItem();
                    fuelStack.shrink(1);
                    if (!remainder.isEmpty() && fuelStack.isEmpty()) {
                        hangar.itemStackHandler.setStackInSlot(1, remainder);
                    }
                    hangar.setChanged();
                }
            }

            if (hangar.building && ModConfigs.SERVER.gummiHangarAutoBuild.get()) {
                hangar.buildFromBlueprint(level, pos, state);
            }

            boolean servicedAny = false;

            //Refuel ships, unless a redstone signal is holding it back
            if (state.getValue(GummiHangarBlock.ACTIVE)) {
                int size = hangar.getAreaSize();
                int repairAmount = state.getValue(GummiHangarBlock.LEVEL) + 1, transfer = repairAmount * REFUEL_SPEED;
                List <GummiShipEntity> ships = Utils.getAllGummiShipsInBuildPlate(level, pos, state.getValue(GummiHangarBlock.FACING), size);
                //Refuel all ships found in the area
                if (!ships.isEmpty() && hangar.energyStorage.getEnergyStored() > 0) {
                    for (GummiShipEntity ship: ships) {
                        boolean serviced = false;
                        //Heal first, refuel later
                        if(ship.getDamage() > 0){
                            ship.setDamage(ship.getDamage() - hangar.energyStorage.extractEnergy(repairAmount, false));
                            serviced = true;
                        } else {
                            if(ModConfigs.SERVER.gummiShipFuelSystem.get()) { //Only refuel (and lose energy) if the fuel system is enabled
                                if (ship.getFuel() < ship.getMaxFuel()) { // Extract the energy from the block and insert it to the ship
                                    ship.addFuel(hangar.takeFuel(Math.min(transfer, ship.getMaxFuel() - ship.getFuel())));
                                    serviced = true;
                                }
                            }
                        }

                        servicedAny |= serviced;

                        if (serviced && ship.getDamage() > 0 && level instanceof ServerLevel server) {
                            repairSparks(server, ship.getBoundingBox());
                        }
                    }
                }

                GummiCoreTileEntity core = hangar.editedCore(level, pos, state, size);
                if (core != null && hangar.energyStorage.getEnergyStored() > 0) {
                    boolean serviced = false;

                    if (core.getDamage() > 0) {
                        core.setDamage(core.getDamage() - hangar.energyStorage.extractEnergy(repairAmount, false));
                        serviced = true;
                    } else if (ModConfigs.SERVER.gummiShipFuelSystem.get() && core.getFuel() < GummiShipEntity.getMaxFuelForSize(size)) {
                        int room = GummiShipEntity.getMaxFuelForSize(size) - core.getFuel();
                        core.setFuel(core.getFuel() + hangar.takeFuel(Math.min(transfer, room)));
                        serviced = true;
                    }

                    servicedAny |= serviced;

                    if (serviced && core.getDamage() > 0 && level instanceof ServerLevel server) {
                        repairSparks(server, buildPlate(pos, state, size));
                    }
                }
            }

            hangar.updateServicing(level, state, servicedAny);
        }
    }

    // A bigger hangar repairs faster, so it sends more streams and they travel quicker. The streams themselves are drawn by the renderer
    private static final int TRAILS_BASE = 6, TRAILS_PER_LEVEL = 2, TRAILS_MAX = 24;
    private static final int TRIP_TICKS_BASE = 44, TRIP_TICKS_PER_LEVEL = 6, TRIP_TICKS_MIN = 12;
    private static final int SERVICING_HOLD = 10;

    public static int trailCount(int hangarLevel) {
        return Math.min(TRAILS_MAX, TRAILS_BASE + hangarLevel * TRAILS_PER_LEVEL);
    }

    public static int tripTicks(int hangarLevel) {
        return Math.max(TRIP_TICKS_MIN, TRIP_TICKS_BASE - hangarLevel * TRIP_TICKS_PER_LEVEL);
    }

    // Synced to the client so it knows when to draw the streams and why the hangar is not charging
    public boolean servicing;
    public boolean tooManyCores;
    private int servicingHold;
    private static final int HUM_INTERVAL = 40;

    private void updateServicing(Level level, BlockState state, boolean serviced) {
        servicingHold = serviced ? SERVICING_HOLD : Math.max(0, servicingHold - 1);
        boolean now = servicingHold > 0;

        if (now && level.getGameTime() % HUM_INTERVAL == 0) {
            level.playSound(null, worldPosition, SoundEvents.BEACON_AMBIENT, SoundSource.BLOCKS, 0.5F, 1.4F);
        }

        if (now != servicing) {
            // Stopping with the power on and the lever off means there was nothing left to do: the ship is full and whole
            if (!now && state.getValue(GummiHangarBlock.ACTIVE) && energyStorage.getEnergyStored() > 0 && stillHasShip(level, state)) {
                level.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5F, 1.2F);
                level.playSound(null, worldPosition, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.6F, 1.6F);
            }

            servicing = now;
            setChanged();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    private boolean stillHasShip(Level level, BlockState state) {
        int size = getAreaSize();
        return editedCorePos != null || !Utils.getAllGummiShipsInBuildPlate(level, worldPosition, state.getValue(GummiHangarBlock.FACING), size).isEmpty();
    }

    private void setTooManyCores(Level level, boolean tooMany) {
        if (tooMany != tooManyCores) {
            tooManyCores = tooMany;
            setChanged();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    private static void repairSparks(ServerLevel level, AABB hull) {
        if (level.getGameTime() % 10 == 0) {
            Vec3 to = hull.getCenter();
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, to.x, to.y, to.z, 6, hull.getXsize() * 0.3D, hull.getYsize() * 0.3D, hull.getZsize() * 0.3D, 0D);
        }
    }

    private static final int HULL_TRIES = 24;
    private static final int CORE_SEARCH_INTERVAL = 20;

    @Nullable
    private BlockPos editedCorePos;

    // The plate is recounted every so often: with more than one core on it there is no telling which ship is being edited, so none is serviced
    @Nullable
    public GummiCoreTileEntity editedCore(Level level, BlockPos pos, BlockState state, int size) {
        if (level.getGameTime() % CORE_SEARCH_INTERVAL == 0) {
            editedCorePos = null;
            AABB plate = buildPlate(pos, state, size);
            int cores = 0;

            for (BlockPos at : BlockPos.betweenClosed((int) plate.minX, (int) plate.minY, (int) plate.minZ, (int) plate.maxX - 1, (int) plate.maxY - 1, (int) plate.maxZ - 1)) {
                if (level.getBlockEntity(at) instanceof GummiCoreTileEntity) {
                    if (++cores > 1) {
                        editedCorePos = null;
                        break;
                    }
                    editedCorePos = at.immutable();
                }
            }

            if (!level.isClientSide) {
                setTooManyCores(level, cores > 1);
            }
        }

        if (editedCorePos != null && level.getBlockEntity(editedCorePos) instanceof GummiCoreTileEntity core) {
            return core;
        }

        editedCorePos = null;
        return null;
    }

    public static AABB buildPlate(BlockPos pos, BlockState state, int size) {
        int[] offsets = Utils.getShipOffset(state.getValue(GummiHangarBlock.FACING), size);
        int x = pos.getX() + (offsets == null ? 0 : offsets[0]);
        int z = pos.getZ() + (offsets == null ? 0 : offsets[1]);
        return new AABB(x, pos.getY(), z, x + size, pos.getY() + size, z + size);
    }

    // A random placed block of the ship being edited; air is skipped
    public static Vec3 platePoint(Level level, AABB plate, BlockPos core, RandomSource random) {
        for (int i = 0; i < HULL_TRIES; i++) {
            BlockPos at = BlockPos.containing(Mth.lerp(random.nextDouble(), plate.minX, plate.maxX), Mth.lerp(random.nextDouble(), plate.minY, plate.maxY), Mth.lerp(random.nextDouble(), plate.minZ, plate.maxZ));

            if (!level.getBlockState(at).isAir()) {
                return Vec3.atCenterOf(at);
            }
        }

        return Vec3.atCenterOf(core);
    }

    // A random block of the ship itself, placed the same way the renderer places it; air is skipped
    public static Vec3 hullPoint(GummiShipEntity ship, RandomSource random) {
        GummiStructure structure = ship.structure;

        if (structure != null && structure.getWidth() > 0 && structure.getHeight() > 0 && structure.getDepth() > 0) {
            int w = structure.getWidth(), h = structure.getHeight(), d = structure.getDepth();
            boolean[] even = Utils.isStructureEven(structure);

            for (int i = 0; i < HULL_TRIES; i++) {
                int x = random.nextInt(w), y = random.nextInt(h), z = random.nextInt(d);
                BlockState state = structure.getBlocks()[x][y][z];

                if (state == null || state.isAir()) {
                    continue;
                }

                double bx = (even[0] ? x + 0.5D : x) + 0.5D - w / 2.0D;
                double bz = (even[1] ? z - 0.5D : z) + 0.5D - d / 2.0D;
                Vec3 local = new Vec3(bx, y + 0.5D, bz).xRot((float) Math.toRadians(ship.getXRot())).yRot((float) Math.toRadians(180.0F - ship.getYRot()));

                return ship.position().add(local);
            }
        }

        AABB hull = ship.getBoundingBox();
        return new Vec3(Mth.lerp(random.nextDouble(), hull.minX, hull.maxX), Mth.lerp(random.nextDouble(), hull.minY, hull.maxY), Mth.lerp(random.nextDouble(), hull.minZ, hull.maxZ));
    }

    private static boolean originLaid(Level level, BlockPos target, BlockState part, Set<BlockPos> pending) {
        if (!(part.getBlock() instanceof GummiBlockBase gummi)) {
            return false;
        }

        for (BlockPos other : gummi.getMultiBlockPositions(target, part)) {
            if (!other.equals(target) && (pending.contains(other) || level.getBlockState(other).is(part.getBlock()))) {
                return true;
            }
        }
        return false;
    }

    private GummiStructure fitted;
    private GummiStructure fittedSource;
    private int fittedSize, fittedPlacedSize;

    public List<?> ghosts = List.of();
    public long ghostsAt = Long.MIN_VALUE;
    public GummiStructure ghostsSource;
    public int ghostsSize;
    public Direction ghostsFacing;

    // Cache the structure so it doesn't have to rebuild it for every block
    public GummiStructure fitted(GummiStructure blueprint, int size) {
        int placedSize = blueprintSize == 0 ? size : blueprintSize;
        if (fittedSource != blueprint || fittedSize != size || fittedPlacedSize != placedSize) {
            fittedSource = blueprint;
            fittedSize = size;
            fittedPlacedSize = placedSize;
            fitted = Utils.resizeStructure(blueprint, size, placedSize);
        }

        return fitted;
    }

    public int hologramCost = -1;
    public long hologramTime = Long.MIN_VALUE;
    @Nullable
    public GummiShipEntity hologramShip;
    public int hologramShipCount;
    public int hologramArmour;

    public int getCostLimitLevel() {
        return GummiCostLevel.fromChips(inventory.get().getStackInSlot(COST_SLOT).getCount(), getBlockState().getValue(GummiHangarBlock.LEVEL));
    }

    private void buildFromBlueprint(Level level, BlockPos pos, BlockState state) {
        if (--buildCooldown > 0) {
            return;
        }

        buildCooldown = Math.max(1, ModConfigs.SERVER.gummiHangarBuildDelay.get() / (state.getValue(GummiHangarBlock.LEVEL) + 1));

        ItemStack blueprintStack = inventory.get().getStackInSlot(0);

        if (!GummiShipBlueprintItem.isBlueprint(blueprintStack)) {
            return;
        }

        GummiStructure blueprint = blueprintStack.get(ModComponents.GUMMI_STRUCTURE);
        int size = getAreaSize();

        if (blueprint == null) {
            return;
        }

        if (GummiCostLevel.overLimit(Utils.getShipStats(blueprint), getCostLimitLevel()) != null) {
            return;
        }

        Direction facing = state.getValue(GummiHangarBlock.FACING);
        int[] offsets = Utils.getShipOffset(facing, size);

        if (offsets == null) {
            return;
        }

        List<IItemHandler> containers = new ArrayList<>();

        for (Direction side : Direction.values()) {
            IItemHandler container = level.getCapability(Capabilities.ItemHandler.BLOCK, pos.relative(side), side.getOpposite());

            if (container != null) {
                containers.add(container);
            }
        }

        if (containers.isEmpty()) {
            return;
        }

        // The same mapping the finished ship is built with, so what is laid out here lands exactly where importing the blueprint in one go would have put it
        GummiStructure struct = fitted(blueprint, size);

        // Null means the blueprint's blocks do not fit this plate, whatever size it says it is
        if (struct == null) {
            return;
        }

        Rotation rotation = switch (facing) {
            case NORTH -> Rotation.CLOCKWISE_180;
            case WEST -> Rotation.CLOCKWISE_90;
            case EAST -> Rotation.COUNTERCLOCKWISE_90;
            default -> Rotation.NONE;
        };

        int cost = ModConfigs.SERVER.gummiHangarBuildCost.get();
        int max = size - 1;

        // Pieces traveling
        Set<BlockPos> pending = new HashSet<>();

        for (GummiPieceEntity piece : level.getEntitiesOfClass(GummiPieceEntity.class, new AABB(pos).inflate(size + 2))) {
            pending.add(piece.getTarget());
        }

        // from bottom to top
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                for (int z = 0; z < size; z++) {
                    BlockState wanted = struct.getBlocks()[x][y][z];

                    if (wanted == null || wanted.isAir()) {
                        continue;
                    }

                    wanted = Utils.rotateBlock(wanted, rotation);

                    int rx = x, rz = z;
                    switch (facing) {
                        case NORTH -> { rx = max - x; rz = max - z; }
                        case EAST -> { rx = z; rz = max - x; }
                        case WEST -> { rx = max - z; rz = x; }
                    }

                    BlockPos target = pos.offset(offsets[0] + rx, y, offsets[1] + rz);
                    BlockState current = level.getBlockState(target);

                    if (GummiBlockBase.sameAppearance(current, wanted) || !current.canBeReplaced() || pending.contains(target)) {
                        continue;
                    }

                    if (energyStorage.getEnergyStored() < cost) {
                        return;
                    }

                    // A multiblock costs one item, taken for its origin; the other parts follow for free once the origin is down or on its way
                    if (Utils.isGummiOrigin(wanted)) {
                        if (!takePiece(containers, wanted)) {
                            continue;
                        }
                    } else if (!originLaid(level, target, wanted, pending)) {
                        continue;
                    }

                    energyStorage.extractEnergy(cost, false);
                    setChanged();
                    // The piece flies out and puts itself down when it gets there
                    level.addFreshEntity(GummiPieceEntity.create(level, pos.getCenter(), target, wanted));
					level.playSound(null, getBlockPos(), ModSounds.gummiPlace.get(), SoundSource.MASTER, 1F, 1F);
                    return;
                }
            }
        }
    }

    private static boolean takePiece(List<IItemHandler> containers, BlockState wanted) {
        Item piece = wanted.getBlock().asItem();

        if (piece == Items.AIR) {
            return false;
        }

        for (IItemHandler container : containers) {
            for (int slot = 0; slot < container.getSlots(); slot++) {
                if (container.getStackInSlot(slot).is(piece) && !container.extractItem(slot, 1, false).isEmpty()) {
                    return true;
                }
            }
        }

        return false;
    }

    public static class HangarEnergyStorage extends EnergyStorage {
        public HangarEnergyStorage(int capacity, int maxReceive, int maxExtract) {
            super(capacity, maxReceive, maxExtract);
        }

        public void setEnergy(int energy) {
            this.energy = Math.min(energy, capacity);
        }

        public int setCapacity(int capacity) {
            this.capacity = capacity;
            return capacity;
        }

        @Override
        public Tag serializeNBT(HolderLookup.Provider provider) {
            CompoundTag tag = new CompoundTag();
            tag.putInt("Energy", this.energy);
            tag.putInt("Capacity", this.capacity);
            tag.putInt("MaxReceive", this.maxReceive);
            tag.putInt("MaxExtract", this.maxExtract);
            return tag;
        }

        @Override
        public void deserializeNBT(HolderLookup.Provider provider, Tag nbt) {
            if (!(nbt instanceof CompoundTag tag))
                throw new IllegalArgumentException("Expected CompoundTag for HangarEnergyStorage");

            this.energy = tag.getInt("Energy");
            this.capacity = tag.getInt("Capacity");
            this.maxReceive = tag.getInt("MaxReceive");
            this.maxExtract = tag.getInt("MaxExtract");
            if (energy > capacity)
                energy = capacity;
        }
    }

}