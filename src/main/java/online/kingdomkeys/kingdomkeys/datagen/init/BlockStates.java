package online.kingdomkeys.kingdomkeys.datagen.init;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.properties.Half;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.block.*;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiBlockBase;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiCockpitBlock;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiPlacementType;
import online.kingdomkeys.kingdomkeys.lib.Corner;
import online.kingdomkeys.kingdomkeys.lib.Quarter;
import online.kingdomkeys.kingdomkeys.util.Utils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class BlockStates extends BlockStateProvider {

	public BlockStates(DataGenerator gen, ExistingFileHelper exFileHelper) {
		super(gen.getPackOutput(), KingdomKeys.MODID, exFileHelper);
	}

	@Override
	protected void registerStatesAndModels() {
		for (DeferredHolder<Block, ? extends Block> itemRegistryObject : ModBlocks.BLOCKS.getEntries()) {
			final Block block = itemRegistryObject.get();
			String name = Objects.requireNonNull(BuiltInRegistries.BLOCK.getKey(block)).getPath();

			String blockName = Utils.getBlockRegistryName(block).getPath();
			List<String> colours = Arrays.stream(DyeColor.values()).map(DyeColor::toString).sorted(Comparator.comparingInt(String::length).reversed()).toList();
			for (String colour : colours) {
				String suffix = "_" + colour;
				if (blockName.endsWith(suffix)) {
					blockName = blockName.substring(0, blockName.length() - suffix.length());
				}
			}
			String finalBlockName = blockName;
			String tier;
			if(blockName.contains("shell")){
				tier = "shell_";
			} else if (blockName.contains("dispel")) {
				tier = "dispel_";
			} else {
                tier = "";
            }
			String path = "block/gummi/" + finalBlockName;
			if (block instanceof GummiCockpitBlock cockpit) {
				getVariantBuilder(block).forAllStates(blockState -> {
					ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
					builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));
					if (cockpit.getPlacementType() == GummiPlacementType.MULTIBLOCK2x2x2) {
						Direction facing = blockState.getValue(GummiCockpitBlock.HORIZONTAL_FACING);
						int y = switch (facing) {
							case DOWN, UP, SOUTH -> 270;
							case NORTH -> 90;
							case EAST -> 180;
							case WEST -> 0;
						};
						builder.rotationY(y);
					}
					return builder.build();
				});
			} else if (block instanceof GummiBlockBase gummiBlockBase) {
				if (gummiBlockBase.getPlacementType() == GummiPlacementType.STANDARD) {
					simpleBlock(block, new ModelFile.UncheckedModelFile(KingdomKeys.rl("block/" + name)));
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.EDGE || gummiBlockBase.getPlacementType() == GummiPlacementType.MULTIBLOCK2x1x2) {
					getVariantBuilder(block).forAllStates(blockState -> {
						ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
						Quarter quarter = blockState.getValue(GummiBlockBase.QUARTER);
						Direction facing = blockState.getValue(GummiBlockBase.HORIZONTAL_FACING);
						String modelPath = GummiBlockBase.isLying(blockState) ? path + "_lying" : path;

						builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(modelPath), models().existingFileHelper));

						int x = switch (quarter) {
							case TOP -> 180;
							case BOTTOM -> 0;
							case RIGHT -> 90;
							case LEFT -> 270;
						};
						int y = switch (facing) {
							case DOWN, UP, SOUTH -> 270;
							case NORTH -> 90;
							case EAST -> 180;
							case WEST -> 0;
						};
						builder.rotationX(x);
						builder.rotationY(y);

						return builder.build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.MULTIBLOCK2x2x2) {
					getVariantBuilder(block).forAllStates(blockState -> {
						Direction facing = blockState.getValue(GummiBlockBase.HORIZONTAL_FACING);

						int x = switch (facing) {
							case EAST, NORTH, SOUTH, WEST -> 90;
							default -> 0;
						};

						int y = switch (facing) {
							case EAST -> 270;
							case NORTH -> 180;
							case WEST -> 90;
							default -> 0;
						};

						return ConfiguredModel.builder().modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper)).rotationX(x).rotationY(y).build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.MULTIBLOCK1x1x3) {
					// Modelled standing up with the exhaust on top, turned the way an end rod is so the exhaust points along FACING
					getVariantBuilder(block).forAllStates(blockState -> {
						Direction facing = blockState.getValue(GummiBlockBase.FACING);

						int x = switch (facing) {
							case UP -> 0;
							case DOWN -> 180;
							default -> 90;
						};

						int y = switch (facing) {
							case SOUTH -> 180;
							case EAST -> 90;
							case WEST -> 270;
							default -> 0;
						};

						return ConfiguredModel.builder().modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper)).rotationX(x).rotationY(y).build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.MULTIBLOCK1x1x2) {
					getVariantBuilder(block).forAllStates(blockState -> {
						ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
						Direction facing = blockState.getValue(GummiBlockBase.FACING);

						builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));

						int x = switch (facing) {
							case UP -> 180;
							case DOWN -> 0;
							case SOUTH, EAST, WEST -> 90;
							case NORTH -> 270;
						};

						int y = switch (facing) {
							case EAST -> 270;
							case WEST -> 90;
							default -> 0;
						};

						builder.rotationX(x);
						builder.rotationY(y);

						return builder.build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.CORNER) {
					getVariantBuilder(block).forAllStates(blockState -> {
						ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
						Half half = blockState.getValue(GummiBlockBase.HALF);
						Corner corner = blockState.getValue(GummiBlockBase.CORNER);
						int x = half == Half.TOP ? 180 : 0;
						int y = 0;
						if (finalBlockName.equals(tier + "gummi_pyramid")) {
							builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));
							y = half == Half.TOP ?
									switch (corner) {
										case CORNER1 -> 0;
										case CORNER2 -> 90;
										case CORNER3 -> 180;
										case CORNER4 -> 270;
									} :
									switch (corner) {
										case CORNER1 -> 90;
										case CORNER2 -> 180;
										case CORNER3 -> 270;
										case CORNER4 -> 0;
									};
						} else if (finalBlockName.equals(tier + "gummi_round_corner") || finalBlockName.equals(tier + "gummi_inner_corner")) {
							builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));
							y = half == Half.TOP ?
									switch (corner) {
										case CORNER1 -> 180;
										case CORNER2 -> 270;
										case CORNER3 -> 0;
										case CORNER4 -> 90;
									} :
									switch (corner) {
										case CORNER1 -> 270;
										case CORNER2 -> 0;
										case CORNER3 -> 90;
										case CORNER4 -> 180;
									};
						}
						builder.rotationX(x);
						builder.rotationY(y);

						return builder.build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.PILLAR) {
					getVariantBuilder(block).forAllStates(blockState -> {
						ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
						Direction.Axis facing = blockState.getValue(GummiBlockBase.AXIS);

						builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));

						int x = switch (facing) {
							case X -> 90;
							case Y -> 0;
							case Z -> 90;
						};
						int y = switch (facing) {
							case X -> 90;
							case Y -> 0;
							case Z -> 0;
						};
						builder.rotationX(x);
						builder.rotationY(y);

						return builder.build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.END && block.defaultBlockState().hasProperty(GummiBlockBase.QUARTER)) {
					// Modelled pointing up with the flat side to the south, and to the east in the side model
					getVariantBuilder(block).forAllStates(blockState -> {
						Direction facing = blockState.getValue(GummiBlockBase.FACING);
						Direction flatSide = GummiBlockBase.flatSide(facing, blockState.getValue(GummiBlockBase.QUARTER));
						String modelPath = path;
						int x;
						Direction towards;

						if (facing.getAxis().isVertical()) {
							x = facing == Direction.UP ? 0 : 180;
							towards = facing == Direction.UP ? flatSide : flatSide.getOpposite();
						} else {
							boolean forward = flatSide == Direction.UP || flatSide == facing.getClockWise();
							x = forward ? 90 : 270;
							towards = forward ? facing.getOpposite() : facing;
							if (flatSide.getAxis().isHorizontal()) {
								modelPath += "_side";
							}
						}

						return ConfiguredModel.builder().modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(modelPath), models().existingFileHelper)).rotationX(x).rotationY((int) towards.toYRot()).build();
					});
				} else if (gummiBlockBase.getPlacementType() == GummiPlacementType.END) {
					getVariantBuilder(block).forAllStates(blockState -> {
						ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();
						Direction facing = blockState.getValue(GummiBlockBase.FACING);

						builder.modelFile(new ModelFile.ExistingModelFile(KingdomKeys.rl(path), models().existingFileHelper));
						int x = switch (facing) {
							case DOWN -> 180;
							case UP -> 0;
							case NORTH -> 90;
							case SOUTH -> 90;
							case WEST -> 90;
							case EAST -> 90;
						};
						int y = switch (facing) {
							case DOWN -> 0;
							case UP -> 0;
							case NORTH -> 0;
							case SOUTH -> 180;
							case WEST -> 270;
							case EAST -> 90;
						};
						builder.rotationX(x);
						builder.rotationY(y);

						return builder.build();
					});
				}
			} else if (block instanceof GhostBloxBlock) {
				getVariantBuilder(block).forAllStates(state -> {
					boolean active = state.getValue(GhostBloxBlock.VISIBLE);
					String modelName = active ? name + "_visible" : name + "_invisible";
					ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();

					ModelFile blockModel = models().withExistingParent(modelName, ResourceLocation.withDefaultNamespace("block/cube_all")).texture("all", KingdomKeys.rl("block/" + modelName));

					builder.modelFile(blockModel);

					if (active) {
						this.simpleBlockItem(block, blockModel);
					}

					return builder.build();
				});
			} else if (block instanceof PairBloxBlock) {
				getVariantBuilder(block).forAllStates(state -> {
					int pairState = state.getValue(PairBloxBlock.PAIR);
					String modelName = name + "_" + pairState;
					ConfiguredModel.Builder<?> builder = ConfiguredModel.builder();

					ModelFile blockModel = models().withExistingParent(modelName, ResourceLocation.withDefaultNamespace("block/cube_all")).texture("all", KingdomKeys.rl("block/" + modelName));

					builder.modelFile(blockModel);

					if (pairState == 0) {
						this.simpleBlockItem(block, blockModel);
					}

					return builder.build();
				});
			} else if (block instanceof LiquidBlock) {
				getVariantBuilder(block).partialState().setModels(new ConfiguredModel(models().getExistingFile(mcLoc("block/water"))));
			} else if (block instanceof StruggleBoardBlock board) {
				struggleBoard(board, name);
			} else if (block instanceof FlowmotionRailBlock rail) {
				flowmotionRail(rail, name);
			} else if (block instanceof INoDataGen) {
				// Skip
				System.out.println("Skipping: "+block.getName());
			} else if (block instanceof KKOreBlock && name.endsWith("_n")) {
				simpleNetherOre(itemRegistryObject);
			} else if (block instanceof GummiBlockBase || name.contains("gummi_meteor")) {
				simpleBlock(block, new ModelFile.UncheckedModelFile(KingdomKeys.rl("block/" + name)));
			} else {
				simpleBlock(itemRegistryObject);
			}
		}

	}

	/** A panel two pixels thick hung on a wall, turned to whichever way it was put up */
	private void struggleBoard(StruggleBoardBlock board, String name) {
		ResourceLocation texture = KingdomKeys.rl(ModelProvider.BLOCK_FOLDER + "/" + name);
		BlockModelBuilder model = models().withExistingParent(name, mcLoc("block/block"))
				.texture("board", texture)
				.texture("particle", texture)
				.element()
					.from(0, 0, 14).to(16, 16, 16)
					.face(Direction.NORTH).texture("#board").uvs(0, 0, 16, 16).end()
					.face(Direction.SOUTH).texture("#board").uvs(0, 0, 16, 16).end()
					.face(Direction.UP).texture("#board").uvs(0, 0, 16, 2).end()
					.face(Direction.DOWN).texture("#board").uvs(0, 14, 16, 16).end()
					.face(Direction.WEST).texture("#board").uvs(0, 0, 2, 16).end()
					.face(Direction.EAST).texture("#board").uvs(14, 0, 16, 16).end()
				.end();

		getVariantBuilder(board).forAllStates(state -> ConfiguredModel.builder()
				.modelFile(model)
				.rotationY((int) state.getValue(StruggleBoardBlock.FACING).getOpposite().toYRot())
				.build());

		simpleBlockItem(board, model);
	}

	private void flowmotionRail(FlowmotionRailBlock rail, String name) {
		// One grayscale pair of textures for the lot; the colour comes from the tint on the model
		ResourceLocation flat = KingdomKeys.rl(ModelProvider.BLOCK_FOLDER + "/flowmotion_rail");
		ResourceLocation turned = KingdomKeys.rl(ModelProvider.BLOCK_FOLDER + "/flowmotion_rail_turned");

		ModelFile straight = models().withExistingParent(name, KingdomKeys.rl("block/tinted_rail_flat")).texture("rail", flat).renderType("minecraft:cutout");
		ModelFile curved = models().withExistingParent(name + "_curved", KingdomKeys.rl("block/tinted_rail_curved")).texture("rail", turned).renderType("minecraft:cutout");
		ModelFile raised = models().withExistingParent(name + "_raised_ne", KingdomKeys.rl("block/tinted_rail_raised_ne")).texture("rail", flat).renderType("minecraft:cutout");
		ModelFile raisedSw = models().withExistingParent(name + "_raised_sw", KingdomKeys.rl("block/tinted_rail_raised_sw")).texture("rail", flat).renderType("minecraft:cutout");

		getVariantBuilder(rail).forAllStates(state -> switch (state.getValue(rail.getShapeProperty())) {
			case NORTH_SOUTH -> ConfiguredModel.builder().modelFile(straight).build();
			case EAST_WEST -> ConfiguredModel.builder().modelFile(straight).rotationY(90).build();
			case ASCENDING_EAST -> ConfiguredModel.builder().modelFile(raised).rotationY(90).build();
			case ASCENDING_WEST -> ConfiguredModel.builder().modelFile(raisedSw).rotationY(90).build();
			case ASCENDING_NORTH -> ConfiguredModel.builder().modelFile(raised).build();
			case ASCENDING_SOUTH -> ConfiguredModel.builder().modelFile(raisedSw).build();
			case SOUTH_EAST -> ConfiguredModel.builder().modelFile(curved).build();
			case SOUTH_WEST -> ConfiguredModel.builder().modelFile(curved).rotationY(90).build();
			case NORTH_WEST -> ConfiguredModel.builder().modelFile(curved).rotationY(180).build();
			case NORTH_EAST -> ConfiguredModel.builder().modelFile(curved).rotationY(270).build();
		});

		itemModels().withExistingParent(name, mcLoc("item/generated")).texture("layer0", flat);
	}

	public void simpleBlock(Supplier<? extends Block> blockSupplier) {
		simpleBlock(blockSupplier.get());
	}

	@Override
	public void simpleBlock(Block block, ModelFile model) {
		super.simpleBlock(block, model);
		// create item model for block
		this.simpleBlockItem(block, model);
	}

	public ModelFile netherCubeAll(Block block) {
		ResourceLocation name = BuiltInRegistries.BLOCK.getKey(block);
		return models().cubeAll(name.getPath(), KingdomKeys.rl(name.getNamespace(), ModelProvider.BLOCK_FOLDER + "/" + name.getPath() + "ether"));
	}

	public void simpleNetherOre(Supplier<? extends Block> blockSupplier) {
		simpleBlock(blockSupplier.get(), netherCubeAll(blockSupplier.get()));
	}
}
