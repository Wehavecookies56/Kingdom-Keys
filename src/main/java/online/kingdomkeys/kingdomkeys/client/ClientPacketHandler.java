package online.kingdomkeys.kingdomkeys.client;

import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.serialization.JsonOps;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.ability.Ability;
import online.kingdomkeys.kingdomkeys.ability.AbilityData;
import online.kingdomkeys.kingdomkeys.ability.ModAbilities;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiStats;
import online.kingdomkeys.kingdomkeys.block.gummi.GummiStatsLoader;
import online.kingdomkeys.kingdomkeys.client.gui.container.GummiPhoneScreen;
import online.kingdomkeys.kingdomkeys.client.gui.*;
import online.kingdomkeys.kingdomkeys.client.gui.castle_oblivion.CardPackScreen;
import online.kingdomkeys.kingdomkeys.client.gui.castle_oblivion.MapCardRouletteScreen;
import online.kingdomkeys.kingdomkeys.client.gui.castle_oblivion.RoomSynthesisScreen;
import online.kingdomkeys.kingdomkeys.client.gui.elements.MenuBackground;
import online.kingdomkeys.kingdomkeys.client.gui.elements.PopupWarningScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.MenuScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.NoChoiceMenuPopup;
import online.kingdomkeys.kingdomkeys.client.gui.menu.check.CheckStatusScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.customize.MenuCustomizeShortcutsScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.items.MeldingScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.items.equipment.MenuEquipmentScreen;
import online.kingdomkeys.kingdomkeys.client.gui.menu.struggle.MenuStruggle;
import online.kingdomkeys.kingdomkeys.client.gui.organization.AlignmentSelectionScreen;
import online.kingdomkeys.kingdomkeys.client.gui.overlay.InformationGui;
import online.kingdomkeys.kingdomkeys.client.gui.overlay.ItemGetGui;
import online.kingdomkeys.kingdomkeys.client.gui.overlay.SoAMessages;
import online.kingdomkeys.kingdomkeys.client.gui.synthesis.SellScreen;
import online.kingdomkeys.kingdomkeys.client.gui.synthesis.ShopScreen;
import online.kingdomkeys.kingdomkeys.client.gui.synthesis.SynthesisMaterialScreen;
import online.kingdomkeys.kingdomkeys.client.gui.synthesis.SynthesisScreen;
import online.kingdomkeys.kingdomkeys.client.render.HeartlessFormRenderer;
import online.kingdomkeys.kingdomkeys.client.render.magic.MagicEffectRenderer;
import online.kingdomkeys.kingdomkeys.client.shotlock.ShotlockMinigameClient;
import online.kingdomkeys.kingdomkeys.client.sound.ModSounds;
import online.kingdomkeys.kingdomkeys.data.CastleOblivionData;
import online.kingdomkeys.kingdomkeys.data.GlobalData;
import online.kingdomkeys.kingdomkeys.data.PlayerData;
import online.kingdomkeys.kingdomkeys.data.WorldData;
import online.kingdomkeys.kingdomkeys.driveform.DriveForm;
import online.kingdomkeys.kingdomkeys.driveform.DriveFormData;
import online.kingdomkeys.kingdomkeys.driveform.ModDriveForms;
import online.kingdomkeys.kingdomkeys.entity.block.CardDoorTileEntity;
import online.kingdomkeys.kingdomkeys.entity.block.SavepointTileEntity;
import online.kingdomkeys.kingdomkeys.item.KeybladeItem;
import online.kingdomkeys.kingdomkeys.item.organization.IOrgWeapon;
import online.kingdomkeys.kingdomkeys.item.organization.OrganizationData;
import online.kingdomkeys.kingdomkeys.leveling.LevelingData;
import online.kingdomkeys.kingdomkeys.leveling.ModLevels;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.limit.Limit;
import online.kingdomkeys.kingdomkeys.limit.LimitData;
import online.kingdomkeys.kingdomkeys.limit.ModLimits;
import online.kingdomkeys.kingdomkeys.magic.Magic;
import online.kingdomkeys.kingdomkeys.magic.MagicData;
import online.kingdomkeys.kingdomkeys.magic.ModMagic;
import online.kingdomkeys.kingdomkeys.network.stc.*;
import online.kingdomkeys.kingdomkeys.savepoint.ModSavePoints;
import online.kingdomkeys.kingdomkeys.savepoint.SavePoint;
import online.kingdomkeys.kingdomkeys.savepoint.SavePointData;
import online.kingdomkeys.kingdomkeys.shotlock.ModShotlocks;
import online.kingdomkeys.kingdomkeys.shotlock.ShotlockData;
import online.kingdomkeys.kingdomkeys.sound.AeroSoundInstance;
import online.kingdomkeys.kingdomkeys.synthesis.keybladeforge.KeybladeData;
import online.kingdomkeys.kingdomkeys.synthesis.melding.MeldingRegistry;
import online.kingdomkeys.kingdomkeys.synthesis.recipe.RecipeRegistry;
import online.kingdomkeys.kingdomkeys.synthesis.shop.ForetellerShop;
import online.kingdomkeys.kingdomkeys.synthesis.shop.ShopListRegistry;
import online.kingdomkeys.kingdomkeys.synthesis.shop.names.NamesListRegistry;
import online.kingdomkeys.kingdomkeys.synthesis.shop.sell.SellListRegistry;
import online.kingdomkeys.kingdomkeys.util.Utils;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiWorld;
import online.kingdomkeys.kingdomkeys.world.worldmap.GummiWorldLoader;
import org.apache.commons.io.IOUtils;

import java.awt.*;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ClientPacketHandler {

    public static void showRareMeld(SCShowRareMeld message) {
        Minecraft mc = Minecraft.getInstance();

        if(mc.screen instanceof MenuBackground screen){
            screen.showReward(message.stack(), message.title());
        }
    }

    public static void openShortcutsCustomize() {
        Minecraft.getInstance().setScreen(new MenuCustomizeShortcutsScreen());
    }

    public static void openGummiPhone(SCOpenGummiPhone message) {
        Minecraft.getInstance().setScreen(new GummiPhoneScreen(message));
    }

    public static void openAlignment(boolean byMemory) {
        Minecraft.getInstance().setScreen(new AlignmentSelectionScreen(byMemory));
    }

    public static void openChoice(SCOpenChoiceScreen message) {
        Minecraft.getInstance().setScreen(new ConfirmChoiceMenuPopup(message.state(), message.choice(), message.pos()));
        SoAMessages.INSTANCE.clearMessage();
    }

    public static void openForeteller(SCOpenForetellerScreen message) {
        PlayerData data = PlayerData.get(Minecraft.getInstance().player);
        data.deserializeNBT(Minecraft.getInstance().level.registryAccess(), message.playerData());
        Minecraft.getInstance().setScreen(new ShopScreen(data, ForetellerShop.shopFor(message.union()), null));
    }

    public static void openDialogue(SCOpenDialogue message) {
        Minecraft.getInstance().setScreen(new DialogueScreen(message.speaker(), message.lines(), message.answers()));
    }

    public static void showInformation(SCShowInformation message) {
        InformationGui.show(message.key());
    }

    public static void openUnion(SCOpenUnionScreen message) {
        Minecraft.getInstance().setScreen(new ConfirmUnionMenuPopup(message.union()));
        SoAMessages.INSTANCE.clearMessage();
    }

    public static void showOrgPortalGUI(SCShowOrgPortalGUI message) {
        Minecraft.getInstance().setScreen(new OrgPortalGui(message.pos()));
    }

    public static void openSynthesisGui(CompoundTag playerData, String inv, String name, int moogle) {
        PlayerData data = PlayerData.get(Minecraft.getInstance().player);
        data.deserializeNBT(Minecraft.getInstance().level.registryAccess(), playerData);
        if(inv != null && !inv.equals(""))
            Minecraft.getInstance().setScreen(new SynthesisScreen(data, inv, name, moogle));
        else
            Minecraft.getInstance().setScreen(new SynthesisScreen(data, name));
        Minecraft.getInstance().level.playSound(Minecraft.getInstance().player, Minecraft.getInstance().player.blockPosition(), ModSounds.kupo.get(), SoundSource.MASTER, 1, 1);
    }

    public static void recalcEyeHeight() {
        Player player = Minecraft.getInstance().player;
        player.refreshDimensions();

        if (player.getForcedPose() != null && !PlayerData.get(player).getIsGliding()) {
            player.setForcedPose(null);
        }
    }

    public static void aeroSoundInstance(int entID) {
        Player player = Minecraft.getInstance().player;
        Entity ent = player.level().getEntity(entID);
        if(ent != null && ent instanceof LivingEntity entity)
            Minecraft.getInstance().getSoundManager().queueTickingSound(new AeroSoundInstance(entity));
    }

    public static void addMagicEffect(SCMagicEffectPacket message) {
        MagicEffectRenderer.add(message);
    }

    public static void syncCapability(SCSyncPlayerData message) {
        Entity ent = Minecraft.getInstance().level.getEntity(message.player());
        if(ent != null && ent instanceof Player player) {
            PlayerData.get(message.data(), player);
        }
    }

    public static void syncDriveFormData(SCSyncDriveFormData message) {
        for (int i = 0; i < message.names().size(); i++) {
            DriveForm driveform = ModDriveForms.registry.get(KingdomKeys.rl(message.names().get(i)));
            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            DriveFormData result;
            try {
                result = SCSyncDriveFormData.GSON_BUILDER.fromJson(br, DriveFormData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing json file {}: {}", message.names().get(i), e);
                continue;
            }
            driveform.setDriveFormData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void syncMeldingData(SCSyncMeldingData message) {
        MeldingRegistry.getInstance().clearRegistry();
        message.recipes().forEach(recipe -> {
            MeldingRegistry.getInstance().register(recipe);
        });
    }

    public static void syncSynthesisData(SCSyncSynthesisData message) {
        RecipeRegistry.getInstance().clearRegistry();
        message.recipes().forEach(recipe -> {
            RecipeRegistry.getInstance().register(recipe);
        });
    }

    public static void syncShopData(SCSyncShopData message) {
        ShopListRegistry.getInstance().clearRegistry();
        message.list().forEach(shopItem -> {
            ShopListRegistry.getInstance().register(shopItem);
        });
    }

    public static void syncSellData(SCSyncSellData message) {
        SellListRegistry.getInstance().clearRegistry();
        message.list().forEach(shopItem -> {
            SellListRegistry.getInstance().register(shopItem);
        });
    }

    public static void syncKeybladeData(SCSyncKeybladeData message) {
        for (int i = 0; i < message.names().size(); i++) {
            KeybladeItem keyblade = (KeybladeItem) BuiltInRegistries.ITEM.get(KingdomKeys.rl(message.names().get(i)));
            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            KeybladeData result;
            try {
                result = SCSyncKeybladeData.GSON_BUILDER.fromJson(br, KeybladeData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing json file {}: {}", message.names().get(i), e);
                continue;
            }
            keyblade.setKeybladeData(result);
            if (result.keychain != null)
                result.keychain.setKeyblade(keyblade);
            IOUtils.closeQuietly(br);
        }
    }

    public static void syncMagicData(SCSyncMagicData message) {
        ModMagic.registry.forEach(magic -> magic.setMagicData(null));

        for (int i = 0; i < message.names().size(); i++) {
            Magic magic = ModMagic.registry.get(KingdomKeys.rl(message.names().get(i)));

            // The server has a magic this client doesn't - a mod mismatch, not something to crash over
            if (magic == null) {
                continue;
            }

            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            MagicData result;
            try {
                result = SCSyncMagicData.GSON_BUILDER.fromJson(br, MagicData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing magic json file {}: {}", message.names().get(i), e);
                continue;
            }
            magic.setMagicData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void showWarning(SCShowWarning message) {
        Minecraft mc = Minecraft.getInstance();
        mc.setScreen(new PopupWarningScreen(mc.screen, Component.translatable(Strings.WarningInformation), message.body(), new Color(112, 31, 35)));
        mc.player.playSound(message.soundEvent());
    }

    public static void syncAbilityData(SCSyncAbilityData message) {
        // Anything the server didn't send has to go back to its registered values, same as on the server
        ModAbilities.registry.forEach(ability -> ability.setAbilityData(null));

        for (int i = 0; i < message.names().size(); i++) {
            Ability ability = ModAbilities.registry.get(KingdomKeys.rl(message.names().get(i)));

            if (ability == null) {
                continue;
            }

            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            AbilityData result;
            try {
                result = SCSyncAbilityData.GSON_BUILDER.fromJson(br, AbilityData.class);
            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing ability json file {}: {}", message.names().get(i), e);
                continue;
            }
            ability.setAbilityData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void syncLevelingData(SCSyncLevelingData message) {
        for (int i = 0; i < message.names().size(); i++) {
            online.kingdomkeys.kingdomkeys.leveling.Level level = ModLevels.registry.get(KingdomKeys.rl(message.names().get(i)));
            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            LevelingData result;
            try {
                result = SCSyncLevelingData.GSON_BUILDER.fromJson(br, LevelingData.class);
            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing leveling json file {}: {}", message.names().get(i), e);
                continue;
            }
            level.setLevelingData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void syncLimitData(SCSyncLimitData message) {
        for (int i = 0; i < message.names().size(); i++) {
            Limit limit = ModLimits.registry.get(KingdomKeys.rl(message.names().get(i)));
            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            LimitData result;
            try {
                result = SCSyncLimitData.GSON_BUILDER.fromJson(br, LimitData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing limit json file {}: {}", message.names().get(i), e);
                continue;
            }
            limit.setLimitData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void syncShotlockData(online.kingdomkeys.kingdomkeys.network.stc.SCSyncShotlockData message) {
        ModShotlocks.registry.forEach(shotlock -> shotlock.setShotlockData(null));

        for (int i = 0; i < message.names().size(); i++) {
            online.kingdomkeys.kingdomkeys.shotlock.Shotlock shotlock = online.kingdomkeys.kingdomkeys.shotlock.ModShotlocks.registry.get(KingdomKeys.rl(message.names().get(i)));

            // The server has a shotlock this client doesn't - a mod mismatch, not something to crash over
            if (shotlock == null) {
                continue;
            }

            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            ShotlockData result;
            try {
                result = SCSyncShotlockData.GSON_BUILDER.fromJson(br, online.kingdomkeys.kingdomkeys.shotlock.ShotlockData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing shotlock json file {}: {}", message.names().get(i), e);
                continue;
            }
            shotlock.setShotlockData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void startReversal(SCStartReversal message) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.level != null) {
            Reversal.begin(mc.level.getEntity(message.duskId()));
        }
    }

    public static void syncGummiWorlds(SCSyncGummiWorlds message) {
        Map<ResourceLocation, GummiWorld> worlds = new LinkedHashMap<>();

        for (int i = 0; i < message.names().size(); i++) {
            try {
                worlds.put(ResourceLocation.parse(message.names().get(i)), GummiWorldLoader.GSON.fromJson(message.data().get(i), GummiWorld.class));
            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing gummi world json file {}: {}", message.names().get(i), e);
            }
        }

        GummiWorldLoader.replaceAll(worlds);
    }

    public static void syncGummiStats(SCSyncGummiStats message) {
        Map<ResourceLocation, GummiStats> stats = new LinkedHashMap<>();

        for (int i = 0; i < message.names().size(); i++) {
            ResourceLocation name = ResourceLocation.parse(message.names().get(i));
            GummiStats.CODEC.parse(JsonOps.INSTANCE, JsonParser.parseString(message.data().get(i)))
                    .resultOrPartial(error -> KingdomKeys.LOGGER.error("Error parsing gummi stats json file {}: {}", name, error))
                    .ifPresent(read -> stats.put(name, read));
        }

        GummiStatsLoader.replaceAll(stats);
    }

    public static void syncSavePointData(SCSyncSavePointData message) {
        for (int i = 0; i < message.names().size(); i++) {
            SavePoint savepoint = ModSavePoints.registry.get(KingdomKeys.rl(message.names().get(i)));
            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            SavePointData result;
            try {
                result = SCSyncSavePointData.GSON_BUILDER.fromJson(br, SavePointData.class);
                result.setName(message.names().get(i));
            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing savepoint json file {}: {}", message.names().get(i), e);
                continue;
            }
            savepoint.setData(result);

            IOUtils.closeQuietly(br);
        }
    }

    public static void syncOrgData(SCSyncOrganizationData message) {
        for (int i = 0; i < message.names().size(); i++) {
            IOrgWeapon weapon = (IOrgWeapon) BuiltInRegistries.ITEM.get(KingdomKeys.rl(message.names().get(i)));

            String d = message.data().get(i);
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(d.getBytes())));

            OrganizationData result;
            try {
                result = SCSyncOrganizationData.GSON_BUILDER.fromJson(br, OrganizationData.class);

            } catch (JsonParseException e) {
                KingdomKeys.LOGGER.error("Error parsing json file {}: {}", message.names().get(i), e);
                continue;
            }
            weapon.setOrganizationData(result);
            IOUtils.closeQuietly(br);
        }
    }

    public static void openCODoorGui(SCOpenCODoorGui message) {
        Minecraft.getInstance().setScreen(new RoomSynthesisScreen((CardDoorTileEntity)Minecraft.getInstance().level.getBlockEntity(message.pos())));
    }

    // The same darkness effect as falling into the Realm of Darkness
    public static void heartlessTransition(int id) {
        Minecraft mc = Minecraft.getInstance();
        if (!(mc.level.getEntity(id) instanceof Player player)) {
            return;
        }
        HeartlessFormRenderer.fall(player);
        if (player != mc.player) {
            return;
        }
        if (mc.options.getCameraType().isFirstPerson()) {
            mc.setScreen(new RODTransitionScreen(() -> true, ReceivingLevelScreen.Reason.OTHER));
        } else {
            RODTransitionScreen.playSwallow();
        }
    }

    public static void openStruggleMenu(SCOpenStruggleMenu message) {
        Minecraft.getInstance().setScreen(new MenuStruggle(message.pos()));
    }

    public static void closeScreen() {
        Minecraft.getInstance().setScreen(null);
    }

    public static void syncCastleOblivionInterior(SCSyncCastleOblivionInteriorData message) {
        ClientLevel world = Minecraft.getInstance().level;
        if (world == null) {
            return;
        }
        ResourceKey<Level> dimension = ResourceKey.create(Registries.DIMENSION, message.dimension());
        CastleOblivionData.InteriorData.setClientCache(dimension, CastleOblivionData.InteriorData.load(message.data(), world.registryAccess()));
    }

    public static void syncWorldData(SCSyncWorldData message) {
        ClientLevel world = Minecraft.getInstance().level;
        WorldData.setClientCache(WorldData.load(message.data(), world.registryAccess()));
    }

    public static void syncMoogleNames(SCSyncMoogleNames message) {
        NamesListRegistry.getInstance().clearRegistry();
        NamesListRegistry.getInstance().setRegistry(message.names());
    }

    public static void openSavePointScreen(SCOpenSavePointScreen message) {
        Minecraft.getInstance().setScreen(new SavePointScreen((SavepointTileEntity) Minecraft.getInstance().level.getBlockEntity(message.tileEntity()), message.savePoints(), message.create()));
    }

    public static void updateSavePoints(SCUpdateSavePoints message) {
        if (Minecraft.getInstance().screen instanceof SavePointScreen savePointScreen) {
            savePointScreen.updateSavePointsFromServer(message.savePoints());
        }
    }

    public static void deleteScreenshot(SCDeleteSavePointScreenshot message) {
        File screenshotFile = ScreenshotManager.getScreenshotFile(message.name(), message.uuid());
        if (screenshotFile != null) {
            String path = screenshotFile.getPath();
            if (!screenshotFile.delete()) {
                KingdomKeys.LOGGER.warn("Failed to delete screenshot file {}", path);
            } else {
                KingdomKeys.LOGGER.info("Deleted save point screenshot: {}", screenshotFile.getName());
            }
        }
    }

    public static void updateCORooms(SCUpdateCORooms message) {
        MenuScreen.rooms = message.rooms();
    }


    public static void showTitles(SCShowMessagesPacket message) {
        SoAMessages.INSTANCE.clearMessage();
        for(Utils.Title t : message.titles()) {
            SoAMessages.INSTANCE.queueMessage(t);
        }
        //SoAMessages.INSTANCE.queueMessages((Title[]) message.titles.toArray());
    }

    public static void sendPlayerDataToClient(SCSendPlayerDataToClient message) {
        if (Minecraft.getInstance().screen instanceof IPlayerDataRequester gui) {
            PlayerData data = PlayerData.get(message.playerData(), Minecraft.getInstance().player);
            gui.updatePlayerData(data);
        }
    }

    public static void openMenu(SCOpenMenu message) {
        if (message.open()) {
            Minecraft.getInstance().setScreen(new MenuScreen(PlayerData.get(message.playerData(), Minecraft.getInstance().player)));
        } else {
            Minecraft.getInstance().setScreen(new NoChoiceMenuPopup());
        }
    }

    public static void openMeldingScreen() {
        Minecraft.getInstance().setScreen(new MeldingScreen());
    }

    public static void openEquipmentScreen() {
        Minecraft.getInstance().setScreen(new MenuEquipmentScreen());
    }

    public static void openMaterialsScreen(SCOpenMaterialsScreen message) {
        PlayerData data = PlayerData.get(message.playerData(), Minecraft.getInstance().player);
        Minecraft.getInstance().setScreen(new SynthesisMaterialScreen(data, message.inv(), message.name(), message.moogle()));
    }

    public static void openCheckScreen(SCOpenCheckScreen message) {
        Minecraft mc = Minecraft.getInstance();
        KingdomKeys.LOGGER.warn("[DEBUG check] received NBT has {} keys: {}", message.playerData().size(), message.playerData().getAllKeys());
        GameProfile profile = new GameProfile(message.uuid(), message.name());
        Player target = new RemotePlayer(Minecraft.getInstance().level, profile);

        //Player target = mc.level.getPlayerByUUID(message.uuid());
        RegistryAccess registryAccess = target != null ? target.level().registryAccess() : mc.level.registryAccess();
        PlayerData data = PlayerData.fromNBT(registryAccess, message.playerData());
        mc.setScreen(new CheckStatusScreen(data, target));
    }

    public static void openSellScreen(SCOpenSellScreen message) {
        PlayerData data = PlayerData.get(message.playerData(), Minecraft.getInstance().player);
        Minecraft.getInstance().setScreen(new SellScreen(data, message.inv(), message.name(), message.moogle()));
    }

    public static void syncGlobalData(SCSyncGlobalData message) {
        if(Minecraft.getInstance().level.getEntity(message.entity()) == null)
            return;
        GlobalData globalData = GlobalData.get((LivingEntity) Minecraft.getInstance().level.getEntity(message.entity()));
        globalData.deserializeNBT(Minecraft.getInstance().level.registryAccess(), message.data());

        GlobalData.setClientCache((LivingEntity) Minecraft.getInstance().level.getEntity(message.entity()), globalData);
    }

    public static void syncDimensionLists(SCSyncDimensionLists message) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            final Set<ResourceKey<Level>> levels = player.connection.levels();
            levels.addAll(message.addedDims());
            message.removedDims().forEach(levels::remove);
        }
    }

    public static void zeroGravity(SCZeroGravityPacket message) {
        LocalPlayer player = Minecraft.getInstance().player;
        player.setNoGravity(message.value());

        if(message.value()) {
            player.addDeltaMovement(new Vec3(0, 1, 0));
        }
    }

    public static void shotlockMinigameState(SCShotlockMinigameState message) {
        ShotlockMinigameClient.apply(message);
    }

    public static void openCardPack(SCOpenCardPack message) {
        Minecraft.getInstance().setScreen(new CardPackScreen(message.cards()));
    }

    public static void displayItems(SCDisplayGivenItems message) {
        ItemGetGui.INSTANCE.addItemsToDisplay(message.items(), !message.showBig());
    }

    public static void openCardRoulette(List<ItemStack> cards) {
        Minecraft.getInstance().setScreen(new MapCardRouletteScreen(cards));
    }

}