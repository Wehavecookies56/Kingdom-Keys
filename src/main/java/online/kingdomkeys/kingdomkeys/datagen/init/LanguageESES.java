package online.kingdomkeys.kingdomkeys.datagen.init;

import net.minecraft.data.DataGenerator;
import online.kingdomkeys.kingdomkeys.KingdomKeys;
import online.kingdomkeys.kingdomkeys.ability.ModAbilities;
import online.kingdomkeys.kingdomkeys.block.ModBlocks;
import online.kingdomkeys.kingdomkeys.config.ModConfigs;
import online.kingdomkeys.kingdomkeys.datagen.provider.KKLanguageProvider;
import online.kingdomkeys.kingdomkeys.driveform.ModDriveForms;
import online.kingdomkeys.kingdomkeys.effects.ModMobEffects;
import online.kingdomkeys.kingdomkeys.entity.ModEntities;
import online.kingdomkeys.kingdomkeys.handler.InputHandler;
import online.kingdomkeys.kingdomkeys.item.ModItems;
import online.kingdomkeys.kingdomkeys.lib.Strings;
import online.kingdomkeys.kingdomkeys.limit.ModLimits;
import online.kingdomkeys.kingdomkeys.magic.ModMagic;
import online.kingdomkeys.kingdomkeys.reactioncommands.ModReactionCommands;
import online.kingdomkeys.kingdomkeys.shotlock.ModShotlocks;

import static online.kingdomkeys.kingdomkeys.KingdomKeys.MODID;
import static online.kingdomkeys.kingdomkeys.lib.Strings.*;

public class LanguageESES extends KKLanguageProvider {

    public static final String[] LOCALES = { "es_es", "es_ar", "es_cl", "es_ec", "es_mx", "es_uy", "es_ve" };

    public LanguageESES(DataGenerator gen, String locale) {
        super(gen, locale);
    }

    @SuppressWarnings("all")
    @Override
    protected void addTranslations() {
        //Config category keys
        //CLIENT
        add(KingdomKeys.MODID + ".configuration.gui", "Ajustes de interfaz");
        add(KingdomKeys.MODID + ".configuration.hud_data", "Ajustes de HUD, NO los edites desde aquí");
        add(KingdomKeys.MODID + ".configuration.command_menu", "Ajustes de Menú de Comandos");
        add(KingdomKeys.MODID + ".configuration.hp_bar", "Ajustes de Indicador de Vida");
        add(KingdomKeys.MODID + ".configuration.lock_on", "Ajustes de Fijar Enemigo");
        add(KingdomKeys.MODID + ".configuration.party", "Ajustes de Grupo");

        //COMMON
        add(KingdomKeys.MODID + ".configuration.general", "Ajustes generales");
        add(KingdomKeys.MODID + ".configuration.gummi", "Ajustes de la Nave Gummi");
        add(KingdomKeys.MODID + ".configuration.spawning", "Ajustes de spawneo");
        add(KingdomKeys.MODID + ".configuration.drops", "Ajustes de drops");
        add(KingdomKeys.MODID + ".configuration.shotlock", "Ajustes de Tiro Certero");
        add(KingdomKeys.MODID + ".configuration.synthesis", "Ajustes de síntesis");

        //SERVER
        add(KingdomKeys.MODID + ".configuration.leveling", "Ajustes de niveles");


        //CLIENT
        addConfigKey(ModConfigs.getClientConfig().summonTogether, "Invoca simultáneamente arma y armadura");
        addConfigKey(ModConfigs.getClientConfig().seasonalEvents, "Activar eventos de temporada");
        addConfigKey(ModConfigs.getClientConfig().shoulderSurfingDecoupled, "Shoulder Surfing: cámara desacoplada sin objetivo fijado");
        addConfigKey(ModConfigs.getClientConfig().auto3rdPersonShip, "3a persona automática en Nave Gummi");
        addConfigKey(ModConfigs.getClientConfig().gummiPlacementPreview, "Vista previa al colocar bloques Gummi");
        addConfigKey(ModConfigs.getClientConfig().hideSkinLayerUnderArmor, "Ocultar capa de la skin bajo la armadura");
        addConfigKey(ModConfigs.getClientConfig().showGuiToggle, "Cambiar visibilidad del HUD");
        addConfigKey(ModConfigs.getClientConfig().hiddenMagic, "Magias ocultas en el Menú de Comandos");
        addConfigKey(ModConfigs.getClientConfig().cmTextXOffset, "Menú de Comandos offset del texto X");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderTextVisible, "Mostrar cabecera del Menú de Comandos");
        addConfigKey(ModConfigs.getClientConfig().customFont, "Muestra la fuente personalizada");
        addConfigKey(ModConfigs.getClientConfig().bakeDisplayedModels, "Guardar en la GPU los modelos grandes expuestos");
        addConfigKey(ModConfigs.getClientConfig().bakeHeldModels, "Guardar en la GPU los modelos grandes en la mano");
        addConfigKey(ModConfigs.getClientConfig().cmClassicColors, "Colores del Menú de Comandos clasicos");
        addConfigKey(ModConfigs.getClientConfig().cmSelectedXOffset, "Menú de Comandos offset X seleccionado");
        addConfigKey(ModConfigs.getClientConfig().cmSubXOffset, "Menú de Comandos submenú X offset (%)");
        addConfigKey(ModConfigs.getClientConfig().cmEndLWidth, "Menú de Comandos anchura segmento izquierda");
        addConfigKey(ModConfigs.getClientConfig().cmEndRWidth, "Menú de Comandos anchura segmento derecha");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderEndLWidth, "Menú de Comandos anchura cabecera izquierda");
        addConfigKey(ModConfigs.getClientConfig().cmHeaderEndRWidth, "Menú de Comandos anchura cabecera derecha");
        addConfigKey(ModConfigs.getClientConfig().cmReactionEndLWidth, "Comando de Reacción anchura izquierda");
        addConfigKey(ModConfigs.getClientConfig().cmReactionEndRWidth, "Comando de Reacción anchura derecha");
        addConfigKey(ModConfigs.getClientConfig().hpShowHearts, "Mostrar corazones de vida");
        addConfigKey(ModConfigs.getClientConfig().hpAlarm, "Volumen de alarma de vida baja");
        addConfigKey(ModConfigs.getClientConfig().lockOnIconScale, "Ícono de fijación escala (%)");
        addConfigKey(ModConfigs.getClientConfig().lockOnIconRotation, "Ícono de fijación vel. rot.");
        addConfigKey(ModConfigs.getClientConfig().lockOnHpPerBar, "Vida de objetivo hp por barra");
        addConfigKey(ModConfigs.getClientConfig().lockOnKH1Bar, "Barra de vida del objetivo estilo KH1");
        addConfigKey(ModConfigs.getClientConfig().lockOnHideLabels, "Ocultar nombre y etiqueta HP del objetivo");
        addConfigKey(ModConfigs.getClientConfig().hideMobNameplates, "Ocultar nombre y nivel de los mobs");
        addConfigKey(ModConfigs.getClientConfig().partyYDistance, "HUD Grupo Y offset");

        //COMMON
        addConfigKey(ModConfigs.getCommonConfig().recipeDropChance, "Probabilidad de soltar recetas");
        addConfigKey(ModConfigs.getCommonConfig().gummiBlueprintDropChance, "Probabilidad de que las naves enemigas suelten su plano");
        addConfigKey(ModConfigs.getCommonConfig().bombExplodeWithFire, "Sincorazón bomba explotan con fuego");
        addConfigKey(ModConfigs.getCommonConfig().keybladeOpenDoors, "Llave espada abre puertas de hierro");
        addConfigKey(ModConfigs.getCommonConfig().driveHeal, "Cura de Fusión");
        addConfigKey(ModConfigs.getCommonConfig().drivePointsMultiplier, "Multiplicador de puntos de Fusión");
        addConfigKey(ModConfigs.getCommonConfig().focusPointsMultiplier, "Multiplicador de puntos de Tino");
        addConfigKey(ModConfigs.getCommonConfig().critMult, "Multiplicador de golpe crítico");
        addConfigKey(ModConfigs.getCommonConfig().needKeybladeForHeartless, "Llave espada necessaria para dañar Sincorazón");
        addConfigKey(ModConfigs.getCommonConfig().allowBlocksInHangarArea, "Permitir bloques en la zona del hangar");
        addConfigKey(ModConfigs.getCommonConfig().gummiBlocksDropPercent, "Bloques Gummi soltados");
        addConfigKey(ModConfigs.getCommonConfig().heartlessSpawningMode, "Modo de aparición de Sincorazón");
        addConfigKey(ModConfigs.getCommonConfig().mobSpawnRate, "Probabilidad de aparición por tipo");
        addConfigKey(ModConfigs.getCommonConfig().playerSpawnHeartless, "Spawnear Sincorazón e Incorpóreo de jugador");
        addConfigKey(ModConfigs.getCommonConfig().mobLevelingUp, "Enemigos suben de nivel");
        addConfigKey(ModConfigs.getCommonConfig().rodHeartlessLevelScale, "Escala de nivel de Sincorazón en RoD");
        addConfigKey(ModConfigs.getCommonConfig().rodHeartlessMaxLevel, "Máximo nivel de Sincorazón en RoD");
        addConfigKey(ModConfigs.getCommonConfig().nobodyHealthPercent, "Vida del Incorpóreo de jugador (%)");
        addConfigKey(ModConfigs.getCommonConfig().nobodyStrengthPercent, "Fuerza del Incorpóreo de jugador (%)");
        addConfigKey(ModConfigs.getCommonConfig().respawnROD, "Forzar respawn en RoD");
        addConfigKey(ModConfigs.getCommonConfig().mobLevelStats, "Escala de estadísticas por nivel para mobs");
        addConfigKey(ModConfigs.getCommonConfig().bossDespawnIfNoTarget, "Jefe desaparece si pierde objetivo");
        addConfigKey(ModConfigs.getCommonConfig().hpDropProbability, "Probabilidad de soltar VT");
        addConfigKey(ModConfigs.getCommonConfig().mpDropProbability, "Probabilidad de soltar MP");
        addConfigKey(ModConfigs.getCommonConfig().munnyDropProbability, "Probabilidad de soltar Platines");
        addConfigKey(ModConfigs.getCommonConfig().driveDropProbability, "Probabilidad de soltar puntos de Fusión");
        addConfigKey(ModConfigs.getCommonConfig().focusDropProbability, "Probabilidad de soltar puntos de tino");
        addConfigKey(ModConfigs.getCommonConfig().shotlockMult, "Multiplicador de daño del Tiro Certero");
        addConfigKey(ModConfigs.getCommonConfig().startingRecipes, "Recetas iniciales");
        addConfigKey(ModConfigs.getCommonConfig().starterKeyblades, "Llaves espada iniciales");

        //SERVER
        addConfigKey(ModConfigs.getServerConfig().gummiShipFuelSystem, "Sistema de combustible Gummi");
        addConfigKey(ModConfigs.getServerConfig().gummiEnemies, "Enemigos Gummi en el espacio");
        addConfigKey(ModConfigs.getServerConfig().gummiCrashDamage, "Daño por choque de la Nave Gummi");
        addConfigKey(ModConfigs.getServerConfig().gummiDirectionalEngines, "Motores direccionales");
        addConfigKey(ModConfigs.getServerConfig().gummiWeaponsFireTogether, "Disparar todas las armas a la vez");
        addConfigKey(ModConfigs.getServerConfig().gummiShipLoss, "Nave Gummi destruida");
        addConfigKey(ModConfigs.getServerConfig().gummiFuelDoublingWeight, "Peso Gummi para doble combustible");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarAutoBuild, "El hangar construye los planos");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarBuildCost, "Energía por bloque colocado");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarBuildDelay, "Ticks entre colocaciones");
        addConfigKey(ModConfigs.getServerConfig().gummiHangarUpgradePrices, "Precios de mejora del hangar");
        addConfigKey(ModConfigs.getServerConfig().partyRangeLimit, "Límite de rango de grupo");
        addConfigKey(ModConfigs.getServerConfig().partyMembersLimit, "Límite de miembros de grupo");
        addConfigKey(ModConfigs.getServerConfig().requireSynthTier, "Requerir nivel de síntesis");
        addConfigKey(ModConfigs.getServerConfig().projectorHasShop, "Proyector Moguri contiene tienda");
        addConfigKey(ModConfigs.getServerConfig().getExpFromShop, "Obtener exp. de la tienda");
        addConfigKey(ModConfigs.getServerConfig().orgJoinByRobes, "Unirse a la Organización XIII con su ropa");
        addConfigKey(ModConfigs.getServerConfig().storyProgress, "Progreso de la historia");
        addConfigKey(ModConfigs.getServerConfig().heartlessLightDistance, "Distancia de la luz del Sincorazón");
        addConfigKey(ModConfigs.getServerConfig().heartlessStatLoss, "Stats perdidos como Sincorazón (%)");
        addConfigKey(ModConfigs.getServerConfig().nobodyLostMinutes, "Minutos antes de reemplazar un Incorpóreo perdido");
        addConfigKey(ModConfigs.getServerConfig().lockOnReach, "Alcance de fijar enemigo");
        addConfigKey(ModConfigs.getServerConfig().allowBoosts, "Impulsos de estadísticas");
        addConfigKey(ModConfigs.getServerConfig().allowPartyKO, "Sistema de KO en grupo");
        addConfigKey(ModConfigs.getServerConfig().wayfinderParty, "Restringir Siemprejuntos a grupo");
        addConfigKey(ModConfigs.getServerConfig().dragonLevel, "Permite que el Dragón del End suba de nivel");
        addConfigKey(ModConfigs.getServerConfig().hostileMobsLevel, "Mobs hostiles suben de nivel (no enemigos de KK)");
        addConfigKey(ModConfigs.getServerConfig().shotlockMaxDist, "Distancia máxima de Tiro Certero");
        addConfigKey(ModConfigs.getServerConfig().xpMultiplier, "Multiplicador de XP");
        addConfigKey(ModConfigs.getServerConfig().xpCurveFactor, "Factor de la curva de XP");
        addConfigKey(ModConfigs.getServerConfig().heartMultiplier, "Multiplicador de Corazones");
        addConfigKey(ModConfigs.getServerConfig().partyXPShare, "Compartir XP en grupo");
        addConfigKey(ModConfigs.getServerConfig().statsMultiplier, "Multiplicador de Estadísticas");

        //Advancements
        addAdvancement("root", "¡Bienvenido a Kingdom Keys!", "Instala Kingdom Keys");
        addAdvancement("press_m_hint", "Pulsa M para empezar", "Es hora de elegir");
        addAdvancement("to_soa", "Es esto... ¿mi corazón?!", "Descende a tu corazón");
        addAdvancement("choice", "¿Una espada, bastón y escudo?", "Haz una elección");
        addAdvancement("visit_moogle", "Un moguri puede ayudarte", "Visita un moguri");
        addAdvancement("obtain_recipe", "Mejor se lo llevo a un Moguri", "Obtén una receta");
        addAdvancement("obtain_projector", "El sacrificio era inevitable", "Obtén un proyector");
        addAdvancement("summon_keyblade", "¿Soy el elegido?", "Invoca la llave espada");
        addAdvancement("upgrade_keyblade", "Todavía puede ser más fuerte", "Mejora tu llave espada usando la Forja");
        addAdvancement("levelup1", "¡Wow!", "Sube de nivel");
        addAdvancement("levelup50", "A medio camino", "Alcanza el nivel 50");
        addAdvancement("levelup100", "¡En la cima!", "Alcanza el nivel 100");
        addAdvancement("obtain_drive", "1, 2, 3 ¡Fusión!", "Obtén tu primera forma de fusión");
        addAdvancement("obtain_keychain", "Estos moguris saben como trabajar", "Obtén tu primer llavero");
        addAdvancement("obtain_kiblade", "¡Una llave para gobernarlos a todos!", "Obtén la legendaria Llave Espada \u03c7");
        addAdvancement("obtain_magic", "¡Como un hechicero!", "Obtén tu primera magia");
        addAdvancement("obtain_org", "Nadie vistió esto", "Obtén la ropa de la Organización");
        addAdvancement("to_rod", "La oscuridad te consumirá", "Sé absorbido al Reino de la Oscuridad");
        addAdvancement("obtain_winner_stick","Supongo que mis vacaciones de verano...", "Obtén un palito de ganador");
        addAdvancement("munny_hoarder","Acaparador", "Acumula 100.000 platines");
        addAdvancement("munny_millionaire","¡Platinario!", "Acumula 1.000.000 platines");
        addAdvancement("all_advancements","El Rey de Corazones", "Consigue todos los logros de Kingdom Keys");
        addAdvancement("dual_wield_oblivion_oathkeeper","Lazos de luz y oscuridad", "Blande Oblivion y Oathkeeper al mismo tiempo");
        addAdvancement("get_stick","Eso es un palo", "Fabrica un palo de madera");
        addAdvancement("get_struggle_weapon","Empezando con dificultades", "Fabrica un bate de Struggle");
        addAdvancement("get_pauldron","Armadura a voluntad", "Obtén una hombrera");
        addAdvancement("play_music_disc","Sonando ahora", "Obtén uno de los discos de música del mod");
        addAdvancement("open_menu","Descubriendo el menú", "Abre el menú principal");
        addAdvancement("obtain_all_drive_forms","Maestro de las Formas", "Obtén todas las Formas de Fusión");
        addAdvancement("max_keyblade_level","Forjada a fuego", "Sube una llave espada hasta su nivel máximo");
        addAdvancement("reach_castle_oblivion","Solo quedan recuerdos", "Pon un pie en el Castillo del Olvido");
        addAdvancement("craft_estelleste_skull","La mente maestra", "Fabrica una calavera tributo a Estelleste");
        addAdvancement("craft_abelatox_skull","El culpado", "Fabrica una calavera tributo a Abelatox");
        addAdvancement("craft_wyndftw_skull","El olvidado", "Fabrica una calavera tributo a wyndftw");
        addAdvancement("craft_stel1034_skull","El escultor", "Fabrica una calavera tributo a stel312");
        addAdvancement("craft_xephirovt_skull","La mano amiga", "Fabrica una calavera tributo a XephiroVT");
        addAdvancement("all_dev_skulls","Salón de los creadores", "Fabrica las calaveras tributo de todos los creadores");

        //Onboarding hints (texto persistente en pantalla, ver HintGui - no son toasts de logros)

        //Keybinds
        add("soundCategory.kingdomkeys", "Kingdom Keys 2");
        add("key.categories.kingdomkeys", "§6§l§nKingdom§f §7§l§nKeys§f §7§l§n2");
        add(InputHandler.Keybinds.ACTION, "Tecla de Acción");
        add(InputHandler.Keybinds.BACK, "Menú de Comandos: Atrás");
        add(InputHandler.Keybinds.ENTER, "Menú de Comandos: Acceder");
        add(InputHandler.Keybinds.SCROLL_ACTIVATOR, "Controlar Menú de Comandos con Ratón");
        add(InputHandler.Keybinds.SCROLL_UP, "Menú de Comandos: Subir");
        add(InputHandler.Keybinds.SCROLL_DOWN, "Menú de Comandos: Bajar");
        add(InputHandler.Keybinds.SUMMON_KEYBLADE, "Invocar Llave Espada");
        add(InputHandler.Keybinds.SUMMON_ARMOR, "Invocar Armadura");
        add(InputHandler.Keybinds.REACTION_COMMAND, "Comando de Reacción");
        add(InputHandler.Keybinds.SHOTLOCK, "Tiro Certero");
        add(InputHandler.Keybinds.LOCK_ON, "Fijar");
        add(InputHandler.Keybinds.OPENMENU, "Abrir Menú");
        add(InputHandler.Keybinds.SHOW_GUI, "Mostrar HUD");
        add(InputHandler.Keybinds.LOCK_ON_SWAP, "Cambiar objetivo fijado");


        //Tabs
        add("itemGroup.kingdomkeys", "Kingdom Keys");
        add("itemGroup.kingdomkeys_keyblades", "Kingdom Keys: Llaves Espada");
        add("itemGroup.kingdomkeys_keychains", "Kingdom Keys: Llaveros");
        add("itemGroup.kingdomkeys_organization", "Kingdom Keys: Organización");
        add("itemGroup.kingdomkeys_armors", "Kingdom Keys: Armaduras");
        add("itemGroup.kingdomkeys_equipables", "Kingdom Keys: Equipables");
        add("itemGroup.kingdomkeys_gummi", "Kingdom Keys: Bloques Gummi");
        add("itemGroup.kingdomkeys_mats", "Kingdom Keys: Materiales de Síntesis");
        add("itemGroup.kingdomkeys_cards", "Kingdom Keys: Cartas");
        add("itemGroup.kingdomkeys_misc", "Kingdom Keys: Misc");

        //Death messages
        add("keybladedamage.death", "%s fue asesinado por %s");
        add("death.attack.air", "%1$s fue aireado por %2$s");
        add("death.attack.air.item", "%1$s fue aireado por %2$s usando %3$s");
        add("death.attack.darkness", "%2$s llevó a %1$s a la oscuridad");
        add("death.attack.darkness.item", "%2$s llevó a %1$s a la oscuridad usando %3$s");
        add("death.attack.fire", "%1$s sintió el calor de %2$s");
        add("death.attack.fire.item", "%1$s sintió el calor de %2$s usando %3$s");
        add("death.attack.ice", "%1$s fue congelado por %2$s");
        add("death.attack.ice.item", "%1$s fue congelado por %2$s usando %3$s");
        add("death.attack.light", "%2$s le enseño a %1$s que Kingdom Hearts es luz");
        add("death.attack.light.item", "%2$s le enseño a %1$s que Kingdom Hearts es luz usando %3$s");
        add("death.attack.lightning", "%2$s pegó calambrazo a %1$s, ¡electrizante!");
        add("death.attack.lightning.item", "%2$s pegó calambrazo a %1$s usando %3$s, ¡electrizante!");
        add("death.attack.offhand", "%1$s fue asesinado por %2$s");
        add("death.attack.offhand.item", "%1$s fue asesinado por %2$s usando %3$s");
        add("death.attack.stop", "%2$s detuvo la vida de %1$s");
        add("death.attack.stop.item", "%2$s detuvo la vida de %1$s usando %3$s");
        add("death.attack.water", "%1$s intentó bailar con el agua de %2$s");
        add("death.attack.water.item", "%1$s intentó bailar con el agua de %2$s usando %3$s");

        //Containers(Menus)
        add("container.magical_chest", "Cofre Mágico");
        add("container.pedestal", "Pedestal");
        add(Container_GummiHangar, "Hangar Gummi");

        add(Container_GummiHangar + ".gummifound","Ya hay una Nave Gummi en la zona");
        add(Container_GummiHangar + ".gummitoobig","Hay una Nave Gummi demasiado grande para el hangar en la zona");
        add(Container_GummiHangar + ".noname","Necesitas nombrar tu Nave Gummi");
        add(Container_GummiHangar + ".save_file", "Guardar en archivo");
        add(Container_GummiHangar + ".load_file", "Cargar archivo");
        add(Container_GummiHangar + ".file_saved", "Guardada en kingdomkeys/gummi_ships/%s.nbt");
        add(Container_GummiHangar + ".file_loaded", "%s cargada en el plano");
        add(Container_GummiHangar + ".no_saved_ships", "Todavía no hay nada guardado en kingdomkeys/gummi_ships");
        add(Container_GummiHangar + ".file_unwritable", "No se ha podido escribir el archivo, mira el log");
        add(Container_GummiHangar + ".nothing_to_save", "Pon primero en la ranura un plano con una nave");
        add(Container_GummiHangar + ".moveshipfw","Mover nave hacia delante");
        add(Container_GummiHangar + ".moveshipbw","Mover nave hacia atrás");
        add(Container_GummiHangar + ".moveshipleft","Mover nave hacia la izquierda");
        add(Container_GummiHangar + ".moveshipright","Mover nave hacia la derecha");
        add(Container_GummiHangar + ".moveshiphigher","Mover nave hacia arriba");
        add(Container_GummiHangar + ".moveshiplower","Mover nave hacia abajo");
        add(Container_GummiHangar + ".rotateshipcw","Girar nave 90º en sentido horario");
        add(Container_GummiHangar + ".rotateshipccw","Girar nave 90º en sentido antihorario");
        add(Container_GummiHangar + ".centership","Centrar nave en el área");
        add(Container_GummiHangar + ".page.ship", "Nave");
        add(Container_GummiHangar + ".page.blueprint", "Plano");
        add(Container_GummiHangar + ".page.settings", "Ajustes de la zona");
        add(Container_GummiHangar + ".panel.show", "Mostrar datos");
        add(Container_GummiHangar + ".panel.hide", "Ocultar datos");
        add(Container_GummiHangar + ".empty", "Nada que mostrar");
        add(Container_GummiHangar + ".noblueprint", "Pon un plano en la ranura");
        add(Container_GummiHangar + ".noblocks", "No hay bloques en la zona");
        add(Container_GummiHangar + ".save", "Guardar");
        add(Container_GummiHangar + ".save.tooltip", "Guarda en el plano la nave de la zona");
        add(Container_GummiHangar + ".load", "Cargar");
        add(Container_GummiHangar + ".load.tooltip", "Muestra un holograma de la nave para construirla");
        add(Container_GummiHangar + ".build.tooltip", "Construye al momento la nave del plano creativo");
        add(Container_GummiHangar + ".hide", "Ocultar");
        add(Container_GummiHangar + ".hide.tooltip", "Oculta el holograma");
        add(Container_GummiHangar + ".area_size", "Zona");
        add(Container_GummiHangar + ".area_smaller", "Zona más pequeña");
        add(Container_GummiHangar + ".area_smaller.cut", "Parte de la nave quedaría fuera de la zona");
        add(Container_GummiHangar + ".area_bigger", "Zona más grande, hasta el nivel del hangar");
        add(Container_GummiHangar + ".area_detect", "Auto");
        add(Container_GummiHangar + ".area_detect.tooltip", "Ajusta los bordes según la nave");
        add(Container_GummiHangar + ".upgrade", "Mejorar");
        add(Container_GummiHangar + ".upgrade.max", "El hangar está al nivel máximo");
        add(Container_GummiHangar + ".position", "Nave");
        add(Container_GummiHangar + ".fuel", "Combustible");

        add(Container_GummiHangar + ".noblueprintname","Debes especificar un nombre para los planos");

        add(Container_GummiHangar + ".build","Ensamblar");
        add(Container_GummiHangar + ".autobuild","Autoensamblar");
        add(Container_GummiHangar + ".autobuild.tooltip","Coloca el plano bloque a bloque, gastando energía almacenada y sacando las piezas de cualquier contenedor pegado al hangar");
        add(Container_GummiHangar + ".autobuild.disabled","Desactivado en la config del servidor");
        add(Container_GummiHangar + ".autobuild.nochest","No hay ningún contenedor al lado del hangar");
        add(Container_GummiHangar + ".edit","Modificar");

        add(Container_GummiHangar + ".power","Pot. motora");
        add(Container_GummiHangar + ".firepower","Pot. ofensiva");
        add(Container_GummiHangar + ".weight","Peso");
        add(Container_GummiHangar + ".fuel_use","Consumo");
        add(Container_GummiHangar + ".armor","Coraza");
        add(Container_GummiHangar + ".effectivespeed","Velocidad");
        add(Container_GummiHangar + ".seats","Asientos");
        add(Container_GummiHangar + ".cost","Coste");
        add(Container_GummiHangar + ".com.over_cost","El coste de esta nave es de %1$s, ahora mismo solo puedes construir una nave cuyo coste no supere %2$s");
        add(Container_GummiHangar + ".mobility","Movilidad");
        add(Container_GummiHangar + ".chart.hp","VT");
        add(Container_GummiHangar + ".chart.offense","Ataque");
        add(Container_GummiHangar + ".chart.speed","Velocidad");
        add(Container_GummiHangar + ".chart.power","Potencia");
        add(Container_GummiHangar + ".chart.mobility","Movilidad");
        add(Container_GummiHangar + ".chart.seats","Asientos");
        add(Container_GummiHangar + ".chart.hp.tooltip","Daño que aguanta la nave antes de romperse. Cada bloque suma mínimo 1 de armadura.");
        add(Container_GummiHangar + ".chart.offense.tooltip","Ataque de todas sus armas sumado. Cada ráfaga hace una décima parte del ataque de su arma.");
        add(Container_GummiHangar + ".chart.power.tooltip","Potencia de todos sus motores. Para llevar este peso a velocidad máxima necesita %s.");
        add(Container_GummiHangar + ".chart.mobility.tooltip","Viene de los gummis Aero. Cuanta más tenga para su peso, más rápido gira (%s%% de manejo). Los barrel rolls necesitan al menos uno y son más rápidos hasta %s.");
        add(Container_GummiHangar + ".chart.seats.tooltip","Asientos de sus cabinas. Cada pasajero ocupa uno.");
        add(Container_GummiHangar + ".chart.speed.tooltip","El mejor motor marca su rango. Cuanta más potencia para su peso, más se acerca a su velocidad máxima.");

        add("kingdomkeys.gummi.block.shape_size_2x1x2", "Tamaño de forma: 2x1x2");
        add("kingdomkeys.gummi.block.shape_size_2x2x2", "Tamaño de forma: 2x2x2");
        add("kingdomkeys.gummi.block.shape_size_1x1x2", "Tamaño de forma: 1x1x2");
        add("kingdomkeys.gummi.block.shape_size_1x1x3", "Tamaño de forma: 1x1x3");
        add("kingdomkeys.gummi.block.stat.cost", "Coste: %s");
        add("kingdomkeys.gummi.block.stat.armor", "Protección: %s");
        add("kingdomkeys.gummi.block.stat.top_speed", "Velocidad máxima: %s");
        add("kingdomkeys.gummi.block.stat.low_speed", "Velocidad mínima: %s");
        add("kingdomkeys.gummi.block.stat.horsepower", "Potencia: %s");
        add("kingdomkeys.gummi.block.stat.firepower", "Potencia de fuego: %s");
        add("kingdomkeys.gummi.block.stat.fuel_per_shot", "Combustible por disparo: %s");
        add("kingdomkeys.gummi.block.stat.mobility", "Movilidad: %s");
        add("kingdomkeys.gummi.block.stat.seats", "Asientos: %s");
        add("kingdomkeys.gummi.block.place_corner", "Colócalo en la esquina inferior izquierda del área para orientarlo correctamente");
        add("kingdomkeys.gummi.block.sneak_lying", "Agáchate al colocarlo para ponerlo tumbado");
        add("kingdomkeys.gummi.block.haste", "Cada uno da a la nave un turbo, hasta %s");
        add("kingdomkeys.gummi.blueprint.blank", "(en blanco)");
        add("kingdomkeys.gummi.hangar.cant_place", "No puedes colocar el Hangar Gummi aquí");
        add("kingdomkeys.gummi.hangar.stored_fuel", "Combustible almacenado: ");
        add("kingdomkeys.gummi.phone.call_ship", "Llamar nave Gummi: ");
        add("kingdomkeys.gummi.phone.health", "Salud: ");
        add("kingdomkeys.gummi.phone.fuel", "Combustible: ");
        add("kingdomkeys.gummi.phone.no_ship", "No tienes ninguna nave Gummi");
        add("kingdomkeys.gummi.phone.store_hint", "Agáchate + clic izquierdo en tu nave Gummi para guardarla");
        add("kingdomkeys.gummi.phone.stored", "Nave Gummi guardada");
        add("kingdomkeys.gummi.phone.title", "Naves Gummi");
        add("kingdomkeys.gummi.phone.open_hint", "Clic derecho para elegir una de tus naves");
        add("kingdomkeys.gummi.phone.state.away", "Fuera");
        add("kingdomkeys.gummi.phone.state.stored", "Guardada");
        add("kingdomkeys.gummi.phone.state.wrecked", "Averiada");
        add("kingdomkeys.gummi.phone.not_yours", "La nave Gummi de este teléfono es de otro jugador");
        add("kingdomkeys.gummi.phone.called", "Tu nave Gummi ha llegado");
        add("kingdomkeys.gummi.phone.wreck_recovered", "Has recuperado tu nave Gummi averiada. Repárala en un hangar");
        add("kingdomkeys.gummi.phone.wrecked", "Tu nave Gummi %s ha sido destruida. Llámala con tu Gumífono para recuperarla");
        add("kingdomkeys.gummi.phone.nothing_to_call", "Esa nave Gummi ya no está disponible");
        add("kingdomkeys.gummi.phone.occupied", "Hay alguien a bordo de tu nave Gummi");
        add("kingdomkeys.gummi.phone.no_room", "No hay sitio para tu nave Gummi aquí");
        add("kingdomkeys.gummi.phone.in_combat", "No puedes llamar a una nave Gummi mientras recibes daño");


        //Gummi Ship HUD
        add("container.gummi_ship.movement", "Movimiento");
        add("container.gummi_ship.up", "Subir");
        add("container.gummi_ship.down", "Bajar");
        add("container.gummi_ship.boost", "Turbo");
        add("container.gummi_ship.3d_flight", "Vuelo 3D");

        add("container.gummi_ship.facing", "Orientación");

        add("container.gummi_ship.fuel", "Combustible");
        add("container.gummi_ship.speed", "Velocidad");
        add("container.gummi_ship.eng_power", "Potencia motora");
        add("container.gummi_ship.armor", "Coraza");
        add("container.gummi_ship.numofweapons", "Núm. de armas");

        add("container.gummi_ship.ready", "Listo");
        add("container.gummi_ship.not_ready", "No listo");

        // Organization portals
        add("kingdomkeys.org_portal.now_yours", "Este portal ahora es tuyo");
        add("kingdomkeys.org_portal.no_slots", "No tienes huecos libres para portales");
        add("kingdomkeys.org_portal.destination_gone", "El destino del portal ha desaparecido");
        add("kingdomkeys.org_portal.no_destinations", "No tienes ningún destino de portal");
        add("kingdomkeys.org_portal.gui.title", "Portal de la Organización");
        add("kingdomkeys.org_portal.gui.set_name", "Poner nombre");

        // Save points
        add("kingdomkeys.save_point.data_not_loaded", "Los datos del punto de guardado no se han cargado");
        add("kingdomkeys.save_point.cannot_upgrade", "Este objeto no sirve para mejorar nada");
        add("kingdomkeys.save_point.old_savepoint", "ERROR: probablemente sea un punto de guardado antiguo; rómpelo y vuelve a colocarlo para corregirlo");

        //GUI
        //Main Menu
        add(Gui_Menu_Back, "Atrás");
        add(Gui_Menu_Back + ".desc", "Vuelve al menú anterior.");
        add(Gui_Menu_Search, "Buscar...");
        add(Gui_Menu_Accept, "Aceptar");
        add(Gui_Menu_Cancel, "Cancelar");
        add(Gui_Menu_Main_Title, "Menú");

        //Main Menu Buttons
        add(Gui_Menu_Main_Button_Items, "Objetos");
        add(Gui_Menu_Main_Button_Items + ".desc", "Accede a los equipables (arma, pociones...) y a tu inventario.");
        add(Gui_Menu_Main_Button_Abilities, "Habilidades");
        add(Gui_Menu_Main_Button_Abilities + ".desc", "Equipa o desequipa tus habilidades.");
        add(Gui_Menu_Main_Button_Customize, "Configuración");
        add(Gui_Menu_Main_Button_Customize + ".desc", "Configura los atajos de magia.");
        add(Gui_Menu_Main_Button_Party, "Grupo");
        add(Gui_Menu_Main_Button_Party + ".desc", "Crea y gestiona tu grupo.");
        add(Gui_Menu_Main_Button_Status, "Condición");
        add(Gui_Menu_Main_Button_Status + ".desc", "Revisa tus estadísticas.");
        add(Gui_Menu_Main_Button_Journal, "Diario");
        add(Gui_Menu_Main_Button_Journal + ".desc", "");
        add(Gui_Menu_Main_Button_Config, "Preferencias");
        add(Gui_Menu_Main_Button_Config + ".desc", "Configura varios aspectos gráficos de los elementos en pantalla.");
        add(Gui_Menu_Main_Button_Style, "Estilo de combate");
        add(Gui_Menu_Main_Button_Style + ".desc", "Establece tu estilo de combate con Epic Fight");

        //Main Menu Status Bar
        add(Gui_Menu_Main_Synthesis_Tier, "Síntesis");
        add(Gui_Menu_Main_Munny, "Platines");
        add(Gui_Menu_Main_Lux, "Lux");
        add(Duel_Begin, "¡Ya!");
        add(Duel_Lost, "Basta");
        add(Duel_Lost_Sub, "Descansa y vuelve cuando estés listo");
        add("kingdomkeys.encounter.easy", "Fácil");
        add("kingdomkeys.encounter.medium", "Medio");
        add("kingdomkeys.encounter.hard", "Difícil");
        add("kingdomkeys.encounter.dynamic", "Dinámico");

        add("kingdomkeys.dialogue.first_meeting.greeting.1", "Así que eras tú. He sentido despertar una llave espada nueva, y abrirse con ella el mundo al que pertenece.");
        add("kingdomkeys.dialogue.first_meeting.greeting.2", "He viajado mucho siguiendo esa sensación. Concédeme un momento de tu mañana.");
        add("kingdomkeys.dialogue.first_meeting.who.1", "Soy {speaker}, uno de los cinco líderes de las uniones. A cada uno nos entregaron un libro que cuenta lo que está por venir, y una unión a la que guiar a través de ello.");
        add("kingdomkeys.dialogue.first_meeting.who.2", "La nuestra es {union}. Seremos la voz que oirás cuando haya algo que debas saber.");
        add("kingdomkeys.dialogue.first_meeting.why.1", "Una llave espada no es una herramienta. Es una puerta, y las puertas se abren en ambos sentidos. La oscuridad seguramente se ha fijado en ti tanto como yo.");
        add("kingdomkeys.dialogue.first_meeting.why.2", "Sin enseñanza te encontrará mucho antes de que estés listo. Prefiero que te encuentre enseñado.");
        add("kingdomkeys.dialogue.first_meeting.answer.who", "¿Quién eres?");
        add("kingdomkeys.dialogue.first_meeting.answer.why", "¿Por qué yo?");
        add("kingdomkeys.dialogue.first_meeting.offer.1", "Entonces déjame enseñarte. Aquí no, donde cada sombra escucha, sino donde las uniones mantienen el orden.");
        add("kingdomkeys.dialogue.first_meeting.offer.2", "Abriré el camino desde donde estamos, y lo dejaré activo. Ve y ven según lo necesites, y lleva contigo lo que haga falta, esto no es cosa de una tarde.");
        add("kingdomkeys.dialogue.first_meeting.offer.3", "Pídemelo cuando quieras regresar y yo te mandaré. Y cuando hayas aprendido lo bastante como para merecer el viaje, el camino se cerrará, y a partir de entonces vendrás a mí en Nave Gummi como todo el mundo.");
        add("kingdomkeys.dialogue.first_meeting.answer.come", "¿Adónde quieres llevarme?");
        add("kingdomkeys.dialogue.first_meeting.answer.open", "Ábrelo.");
        add("kingdomkeys.dialogue.first_meeting.answer.leave", "Necesito pensarlo.");

        add("kingdomkeys.dialogue.foreteller.greeting", "Hola, ¿qué quieres?");
        add("kingdomkeys.dialogue.foreteller.lessons", "¿Los orbes? Elige la dificultad.");
        add("kingdomkeys.dialogue.foreteller.duels", "¿Contra mí? ¿Cuanto quieres que me esfuerce?");
        add("kingdomkeys.dialogue.foreteller.answer.train", "¡Quiero entrenar!");
        add("kingdomkeys.dialogue.foreteller.answer.spar", "Quiero enfrentarme a usted.");
        add("kingdomkeys.dialogue.foreteller.answer.shop", "Tengo Lux que gastar.");
        add("kingdomkeys.dialogue.foreteller.answer.leave", "Nada. Disculpe las molestias.");
        add("kingdomkeys.dialogue.foreteller.darkness.1", "Ya que vas a enfrentarte a la oscuridad, más te vale saber cómo pelea.");
        add("kingdomkeys.dialogue.foreteller.darkness.2", "Así que voy a imbuir los orbes con un poco de ella. Mejor que te enfrentes a ella aquí que ahí fuera.");
        add("kingdomkeys.dialogue.foreteller.answer.ready", "Hazlo.");
        add("kingdomkeys.dialogue.foreteller.answer.notyet", "Todavía no.");
        add("kingdomkeys.dialogue.foreteller.answer.back", "Déjame pensarlo...");
        add("kingdomkeys.dialogue.foreteller.home", "¿Ya te vas? Ve y coge lo que necesites y vuelve, tu formación aún no ha terminado.");
        add("kingdomkeys.dialogue.foreteller.answer.home", "Quiero volver.");
        add("kingdomkeys.dialogue.foreteller.answer.send", "¡Volveré!");
        add("kingdomkeys.dialogue.foreteller.graduation.1", "Eso es lo último que puedo enseñarte ahora mismo. Lo demás está ahí fuera, y lo afrontarás solo.");
        add("kingdomkeys.dialogue.foreteller.graduation.2", "Voy a cerrar el camino que abrí. No es un castigo, una puerta en el mundo es una puerta que otro ser puede encontrar.");
        add("kingdomkeys.dialogue.foreteller.graduation.3", "Constrúyete una Nave Gummi. Vuelve a mí por tus propios medios y te enseñaré cómo son las lecciones duras, y además cruzaré llaves contigo.");
        add("kingdomkeys.dialogue.foreteller.graduation.4", "Y sigue recogiendo Lux ahí fuera. Cuando regreses tendré género que merezca la pena a cambio, tráeme una buena cantidad y te legaré mi llave espada.");
        add("kingdomkeys.dialogue.foreteller.answer.graduate", "Esa última ha sido más complicada...");

        add("kingdomkeys.dialogue.foreteller.theory", "Pregunta, pues. Mejor que lo aprendas de mí que de algo que habite en la oscuridad.");
        add("kingdomkeys.dialogue.foreteller.answer.ask", "Hay cosas que no entiendo.");
        add("kingdomkeys.dialogue.foreteller.answer.theory.keyblade", "¿Qué es en realidad una llave espada?");
        add("kingdomkeys.dialogue.foreteller.answer.theory.lux", "¿Y para qué sirve el Lux?");

        add("kingdomkeys.dialogue.foreteller.theory_keyblade.1", "Un arma es algo que uno recoge. Una llave espada es algo que te escoge a ti: responde al corazón que la sostiene, y a ningún otro.");
        add("kingdomkeys.dialogue.foreteller.theory_keyblade.2", "Por eso abre lo que está cerrado y cierra lo que debería estarlo. Una puerta, un cofre, el camino entre dos enlaces... para ella todo son cerraduras.");
        add("kingdomkeys.dialogue.foreteller.theory_keyblade.3", "Y por eso la oscuridad quiere a quienes las portan. Toma al portador y habrás tomado la llave.");

        add("kingdomkeys.dialogue.foreteller.theory_lux.1", "El Lux es la manifestación física de la luz. Todo corazón desprende algo; un corazón alegre brilla más.");
        add("kingdomkeys.dialogue.foreteller.theory_lux.2", "Cuando abates a un sincorazón no destruyes luz, sueltas la que se había tragado. El objetivo es destruir la oscuridad que amenaza con corromper los mundos.");
        add("kingdomkeys.dialogue.foreteller.theory_lux.3", "Tu unión cuenta lo que traes. Las otras cuatro también, por lo que tómalo como una competición amistosa.");


        add("kingdomkeys.information.title", "INFORMACIÓN");
        add("kingdomkeys.information.training", "Acaba con todos los orbes");
        add("kingdomkeys.information.duel", "Derrota a tu maestro");
        add("kingdomkeys.information.spar", "Gana el combate");

        add("kingdomkeys.dialogue.apprentice.greeting.1", "Cuidado con eso, casi me sacas un ojo.");
        add("kingdomkeys.dialogue.apprentice.greeting.2", "Dicen que los Augures nos vigilan a todos. ¿Tú te lo crees?");
        add("kingdomkeys.dialogue.apprentice.greeting.3", "Llevo aquí desde el amanecer y apenas he recogido Lux.");
        add("kingdomkeys.dialogue.apprentice.greeting.4", "Mi unión me repite que entrene. Mis piernas me dicen otra cosa.");
        add("kingdomkeys.dialogue.apprentice.greeting.5", "Tú eres de quien habla todo el mundo, ¿no?");
        add("kingdomkeys.dialogue.apprentice.greeting.6", "La torre del reloj es el mejor sitio del pueblo. No le digas a nadie que te lo he dicho.");
        add("kingdomkeys.dialogue.apprentice.greeting.7", "Algún día llevaré una llave espada poderosa como la de los maestros. Algún día.");
        add("kingdomkeys.dialogue.apprentice.greeting.8", "Otra vez hay sincorazón en las afueras. Alguien debería hacer algo.");
        add("kingdomkeys.dialogue.apprentice.greeting.9", "¿Nunca dudas de la unión que elegiste? Yo algunas veces sí...");
        add("kingdomkeys.dialogue.apprentice.greeting.10", "Cambié tres días de Lux por esta túnica. Creo que mereció la pena.");
        add("kingdomkeys.dialogue.apprentice.greeting.11", "Mi amiga jura que vio un sincorazón del tamaño de una casa. Yo no me lo creo.");
        add("kingdomkeys.dialogue.apprentice.greeting.12", "Los maestros no duermen. ¿Te has fijado? Jamás he visto a ninguno sentarse.");
        add("kingdomkeys.dialogue.apprentice.greeting.13", "Si encuentras un buen sitio para recoger Lux, no se lo digas a nadie. Es mi consejo.");
        add("kingdomkeys.dialogue.apprentice.greeting.14", "Ayer alguien se dejó una llave espada en la fuente. Nadie ha ido a reclamarla.");
        add("kingdomkeys.dialogue.apprentice.greeting.15", "No me da miedo la oscuridad. Simplemente prefiero el día, nada más.");
        add("kingdomkeys.dialogue.apprentice.greeting.16", "No paran de decirnos que la luz se está acabando. A mí me parece que está bien.");
        add("kingdomkeys.dialogue.apprentice.greeting.17", "Que quede entre nosotros: todavía no me sale invocarla a la primera.");
        add("kingdomkeys.dialogue.apprentice.greeting.18", "Cuidado pasadas las murallas. Ahí es donde están los que arañan.");
        add("kingdomkeys.dialogue.apprentice.greeting.19", "Dicen que las otras uniones nos llevan ventaja esta semana. Otra vez.");
        add("kingdomkeys.dialogue.apprentice.greeting.20", "¿Tú crees que esto acaba alguna vez? Lo de recoger Lux digo.");
        add("kingdomkeys.dialogue.apprentice.greeting.21", "Me duelen las manos. Nadie me avisó de que una llave espada pesara tanto.");
        add("kingdomkeys.dialogue.apprentice.greeting.22", "Algunos están aquí porque los mandaron sus familias. Yo no. Yo lo elegí.");
        add("kingdomkeys.dialogue.apprentice.greeting.23", "Si ves a mi hermano, dile que sigo esperando el Lux que me debe.");
        add("kingdomkeys.dialogue.apprentice.greeting.24", "Buena caza ahí fuera. Intenta volver de una pieza.");
        add("kingdomkeys.dialogue.apprentice.answer.spar", "¿Un combate?");
        add("kingdomkeys.dialogue.apprentice.answer.leave", "Nos vemos.");
        add(Training_Won, "Bien hecho");
        add(Training_Won_Sub, "Por hoy es suficiente");
        add(Training_Lost, "Basta");
        add(Training_Left, "Entrenamiento terminado");
        add(Gui_Menu_Main_Hearts, "Corazones");
        add(Gui_Menu_Main_Time, "Hora del Mundo");
        add(Gui_Menu_Main_Time_Spent, "Tiempo total");

        //Items Sub-menu
        add(Gui_Menu_Items, "Objetos");
        add(Gui_Menu_Items_Equipment, "Equipamiento");
        add(Gui_Menu_Items_Equipment + ".desc", "Equipa tu arma y varios equipables.");
        add(Gui_Menu_Items_Melding, "Síntesis");
        add(Gui_Menu_Items_Melding + ".desc", "Combine distintos hechizos para crear de nuevos.");
        add(Gui_Menu_Items_Melding_Meld, "Sintetizar");
        add(Gui_Menu_Items_Melding_Meldables, "Filtrar");
        add(Gui_Menu_Items_Melding_ItemAcquired, "¡Item Obtenido!");
        add(Gui_Menu_Items_Melding_RareItemAcquired, "¡Item Especial Obtenido!");
        add(Gui_Menu_Items_Stock, "Inventario");
        add(Gui_Menu_Items_Stock + ".desc", "Revisa tu inventario.");
        add(Gui_Menu_Items_Stock_Take, "Coger objeto");
        add(Gui_Menu_Items_Equipment_Weapon, "Arma");
        add(Gui_Menu_Items_Equipment_Weapon_Keyblades, "Llaves Espada");
        add(Gui_Menu_Items_Equipment_Shotlock, "Tiro Certero");
        add(Gui_Menu_Items_Equipment_Accessories, "Accesorios");
        add(Gui_Menu_Items_Equipment_Armor, "Armadura");
        add(Gui_Menu_Items_Equipment_Magic, "Magias");
        add(Gui_Menu_Items_Equipment_Pauldron, "Hombrera");
        add(Gui_Menu_Items_Equipment_Items, "Objetos");

        //Customize Sub-menu
        add(Gui_Menu_Customize, "Configuración");
        add(Gui_Menu_Customize + ".shortcuts", "Atajos");
        add(Gui_Menu_Customize + ".shortcut", "Atajo");
        add(Gui_Menu_Customize + ".magic", "Visibilidad de Magias");
        add(Gui_Menu_Customize + ".unequip", "Desequipar");

        //Party Sub-menu
        add(Gui_Menu_Party, "Grupo");
        add(Gui_Menu_Party_Create, "Crear Grupo");
        add(Gui_Menu_Party_Create + ".desc", "Crea un nuevo grupo.");
        add(Gui_Menu_Party_Create_Name, "Nombre");
        add(Gui_Menu_Party_Create_Accessibility, "Accessibilidad y límite");
        add(Gui_Menu_Party_Create_Accessibility_Public, "Pública");
        add(Gui_Menu_Party_Create_Accessibility_Private, "Privada");
        add(Gui_Menu_Party_Join, "Unirte a Grupo");
        add(Gui_Menu_Party_Join + ".desc", "únete a un grupo ya creado.");
        add(Gui_Menu_Party_Leader_Invite, "Invitar");
        add(Gui_Menu_Party_Leader_Settings, "Opciones");
        add(Gui_Menu_Party_Leader_Promote, "Promover");
        add(Gui_Menu_Party_Leader_Kick, "Echar");
        add(Gui_Menu_Party_Leader_Disband, "Disolver");
        add(Gui_Menu_Party_Member_Leave, "Abandonar");

        //Status Sub-menu
        add(Gui_Menu_Status, "Condición");
        add(Gui_Menu_Status_Choice, "Elección");
        add(Gui_Menu_Status_Level, "Nivel");
        add(Gui_Menu_Status_TotalExp, "Experiencia");
        add(Gui_Menu_Status_NextLevel, "Siguiente Niv.");
        add(Gui_Menu_Status_HP, "VT");
        add(Gui_Menu_Status_MP, "PM");
        add(Gui_Menu_Status_AP, "PH");
        add(Gui_Menu_Status_DriveGauge, "Indicador de Fusión");
        add(Gui_Menu_Status_Strength, "Fuerza");
        add(Gui_Menu_Status_Magic, "Magia");
        add(Gui_Menu_Status_Defense, "Defensa");
        add(Gui_Menu_Status_FireRes, "Resistencia Piro");
        add(Gui_Menu_Status_BlizzardRes, "Resistencia Hielo");
        add(Gui_Menu_Status_ThunderRes, "Resistencia Electro");
        add(Gui_Menu_Status_LightRes, "Resistencia Luz");
        add(Gui_Menu_Status_AirRes, "Resistencia Aero");
        add(Gui_Menu_Status_WaterRes, "Resistencia Aqua");
        add(Gui_Menu_Status_DarkRes, "Resistencia Oscuridad");
        add(Gui_Menu_Status_FireResShort, "Res. Piro");
        add(Gui_Menu_Status_BlizzardResShort, "Res. Hielo");
        add(Gui_Menu_Status_ThunderResShort, "Res. Elec.");
        add(Gui_Menu_Status_LightResShort, "Res. Luz");
        add(Gui_Menu_Status_AirResShort, "Res. Aero");
        add(Gui_Menu_Status_WaterResShort, "Res. Aqua");
        add(Gui_Menu_Status_DarkResShort, "Res. Osc.");
        add(Gui_Menu_Status_FormLevel, "Niv. de Forma");
        add(Gui_Menu_Status_FormGauge, "Indicador de Forma");
        add(Gui_Menu_Status_Abilities, "Habilidades");

        //Config Sub-menu
        add(Gui_Menu_Config, "Preferencias");
        add(Gui_Menu_Config + ".bg", "Fondo");
        add(Gui_Menu_Config + ".hud", "Ajustar HUD");
        add(Gui_Menu_Config + ".reset_defaults", "Reset por defecto");
        add(Gui_Menu_Config + ".reset_rp", "Reset de resource pack");
        add(Gui_Menu_Config + ".hud.help0", "Mantén %s para ver ayuda");
        add(Gui_Menu_Config + ".hud.help1", "Primero selecciona el punto de anclaje seleccionando el elemento y ESPACIO");
        add(Gui_Menu_Config + ".hud.help2", "CLICK IZQUIERDO y arrastra un elemento para moverlo");
        add(Gui_Menu_Config + ".hud.help3", "Usa las FLECHAS para moverlo en incrementos grandes");
        add(Gui_Menu_Config + ".hud.help4", "Mantén CTRL + FLECHAS para moverlo en incrementos pequeños");
        add(Gui_Menu_Config + ".hud.help5", "Usa RUEDA DE SCROLL para escalarlo");
        add(Gui_Menu_Config + ".hud.help6", "Mantén X + RUEDA DE SCROLL para escalarlo horizontalmente");
        add(Gui_Menu_Config + ".hud.help7", "Mantén Y + RUEDA DE SCROLL para escalarlo verticalmente");
        add(Gui_Menu_Config + ".hud.help8", "Usa SHIFT + RUEDA DE SCROLL para rotarlo");
        add(Gui_Menu_Config + ".hud.help9", "Pulsa ALT IZQUIERDO para mostrar u ocultar recuadros");
        add(Gui_Menu_Config + ".hud.help10", "CLICK DERECHO en un elemento seleccionado para resetearlo a valores de Resourcepack");
        add(Gui_Menu_Config + ".hud.help11", "SHIFT + CLICK DERECHO en un elemento seleccionado para resetearlo a valores por defecto");
        add(Gui_Menu_Config + ".hud.help12", "Pulsa V para mostrar u ocultar un elemento");
        add(Gui_Menu_Config + ".hud.help13", "CLICK IZQUIERDO sin arrastrar para pasar al siguiente elemento bajo el cursor");
        add(Gui_Menu_Config + ".hud.help14", "Datos del elemento seleccionado:");
        add(Gui_Menu_Config + ".font", "Fuente");
        add(Gui_Menu_Config + ".command_menu", "Menú Comandos");
        add(Gui_Menu_Config + ".hp", "Barra VT");
        add(Gui_Menu_Config + ".player_skin", "Jugador");
        add(Gui_Menu_Config + ".lock_on_hp", "Fijar mob");
        add(Gui_Menu_Config + ".party", "Grupo");
        add(Gui_Menu_Config + ".custom_font", "Fuente personalizada");
        add(Gui_Menu_Config + ".classic_colors", "Colores clásicos");
        add(Gui_Menu_Config + ".selected_x_pos", "Margen X Seleccionado");
        add(Gui_Menu_Config + ".y_dist", "Distancia Y");
        add(Gui_Menu_Config + ".sub_x_offset", "Pos. X extra Submenu");
        add(Gui_Menu_Config + ".header_title", "Título de Cabecera");
        add(Gui_Menu_Config + ".text_x_offset", "Pos. X del Texto extra");
        add(Gui_Menu_Config + ".snap_chat", "Chat sobre el menú");
        add(Gui_Menu_Config + ".icon_scale", "Escala del ícono fijación");
        add(Gui_Menu_Config + ".icon_rotation", "Velocidad de Rotación del ícono fijación");
        add(Gui_Menu_Config + ".hp_per_bar", "VT por barra");
        add(Gui_Menu_Config + ".kh1_hp_bar", "Barra de VT estilo KH1");
        add(Gui_Menu_Config + ".hide_labels", "Ocultar nombre y etiqueta HP");
        add(Gui_Menu_Config + ".hide_mob_nameplates", "Ocultar nombre y nivel de los mobs");
        add(Gui_Menu_Config + ".show_hearts", "Mostrar corazones");
        add(Gui_Menu_Config + ".hp_alarm", "Volumen de Alarma de VT Baja");
        add(Gui_Menu_Config + ".import_export", "Importar/Exportar");
        add(Gui_Menu_Config + ".notif", "Notificación");
        add(Gui_Menu_Config + ".armor.glint.short", "Brillo");
        add(Gui_Menu_Config + ".armor", "Armadura");
        add(Gui_Menu_Config + ".nobody", "Nombre de Incorpóreo");
        add(Gui_Menu_Config + ".nobody.save", "Guardar");
        add(Gui_Menu_Config + ".nobody.rule", "Debe ser un anagrama de:");
        add(Gui_Menu_Config + ".nobody.valid", "Nombre válido");
        add(Gui_Menu_Config + ".nobody.invalid", "No es un anagrama de tu nombre + X");

        //Journal
        add(Gui_Menu_Journal, "Diario");

        //Combat Style
        add(Gui_Menu_Style, "Estilo de combate");
        add(Gui_Menu_Style + ".single", "Una mano");
        add(Gui_Menu_Style + ".dual", "Dos manos");
        add(Gui_Menu_Style + ".sora", "Sora");
        add(Gui_Menu_Style + ".roxas", "Roxas");
        add(Gui_Menu_Style + ".riku", "Riku");
        add(Gui_Menu_Style + ".terra", "Terra");
        add(Gui_Menu_Style + ".aqua", "Aqua");
        add(Gui_Menu_Style + ".ventus", "Ventus");
        add(Gui_Menu_Style + ".kh2roxasdual", "Roxas (KH2)");
        add(Gui_Menu_Style + ".daysroxasdual", "Roxas (358/2 Days)");

        //Synthesis
        add(Gui_Synthesis, "Sintetizador");
        add(Gui_Synthesis_Exp, "Exp");
        add(Gui_Synthesis_Exp_MoogleLevel, "Nivel de Moguri");
        add(Gui_Synthesis_Exp_NextLevel, "Sig. nivel");
        add(Gui_Synthesis_Synthesise, "Fabricar");
        add(Gui_Synthesis_Synthesise_Title, "Fabricar");
        add(Gui_Synthesis_Synthesise_Create, "Crear");
        add(Gui_Synthesis_Synthesise_Track, "Seguir");
        add(Gui_Synthesis_Synthesise_Untrack, "Dejar");
        add(Gui_Synthesis_Forge_Upgrade, "Mejorar");
        add(Gui_Synthesis_Forge, "Forja");
        add(Gui_Synthesis_Forge_Title, "Forja");
        add(Gui_Synthesis_Materials, "Materiales");
        add(Gui_Synthesis_Materials_Deposit, "Depositar");
        add(Gui_Synthesis_Materials_Take, "Sacar");

        //Shop
        add(Gui_Shop, "Tienda");
        add(Gui_Shop_Buy, "Comprar");
        add(Gui_Shop_Sell, "Vender");
        add(Gui_Shop_Buy_Price, "Precio:");
        add(Gui_Shop_NoSpace, "No tienes espacio");
        add(Gui_Shop_Tier, "Clase");
        add(Gui_Shop_Main_Title, "Tienda");
        add(Gui_Shop_Buy_Cost, "Coste");
        add(Gui_Shop_Buy_Quantity, "Cantidad");
        add(Gui_Synthesis_Moogle_Name, "Tienda Moguri de %s");

        //Command Menu
        add(Gui_CommandMenu_Command, "COMANDO");
        add(Gui_CommandMenu_Attack, "Atacar");
        add(Gui_CommandMenu_Portal, "Portal");
        add(Gui_CommandMenu_Magic, "Magia");
        add(Gui_CommandMenu_Items, "Objetos");
        add(Gui_CommandMenu_Drive, "Fusión");
        add(Gui_CommandMenu_Drive_Revert, "Revertir");
        add(Gui_CommandMenu_Limit, "Límite");
        add(Gui_CommandMenu_Target,"Objetivo");
        add(Gui_CommandMenu_Portals_Title, "PORTAL");
        add(Gui_CommandMenu_Magic_Title, "MAGIA");
        add(Gui_CommandMenu_Items_Title, "OBJETOS");
        add(Gui_CommandMenu_Drive_Title, "FORMAS");
        add(Gui_CommandMenu_Limit_Title, "LÍMITES");

        add("kingdomkeys.helmet", "Casco");
        add("kingdomkeys.chestplate", "Pechera");
        add("kingdomkeys.leggings", "Grebas");
        add("kingdomkeys.boots", "Botas");

        //Synthesis Bag
        add("gui.synthesisbag.upgrade", "Mejorar tamaño");
        add("gui.synthesisbag.munny", "Platines");
        add("gui.synthesisbag.notenoughmunny", "No tienes suf. platines");

        add("gui.statboost.increased","%s aumentada, ahora es %s");
        add("gui.statboost.tooltip", "aumenta %s en 1");

        add("gui.magicspell.equip","Equípalo en el menú para usarlo");
        add("gui.magicspell.exp","Experiencia: %s/%s");
        add("gui.magicspell.exp_short","Exp: %s/%s");
        add("gui.magicspell.lvl_short","Nv. %s");
        add("gui.shotlockitem.equip","Equípalo en el menú para usarlo");
        add("gui.shotlockitem.max_locks","Máx. Bloqueos: %s");

        add("kingdomkeys.chests.moogle_house","Casa Moguri");

        add("gui.shotlock.minigame.mash","¡PULSA!");
        add("gui.shotlock.minigame.hits","%s golpes");
        add("gui.shotlock.minigame.perfect","¡PERFECTO!");
        add("gui.shotlock.minigame.good","BIEN");
        add("gui.shotlock.minigame.bad","MAL");
        add("gui.shotlock.minigame.miss","FALLO");


        add("gui.driveformorb.tooltip", "Mejora Forma %s");
        add("gui.driveformorb.upgrade", "Forma %s ha obtenido %s exp");

        //Spells bag
        add("gui.spells_bag.complain","Solo puedes tener una sola bolsa de hechizos en el inventario");
        add("gui.cards_bag.complain","Solo puedes tener una sola bolsa de cartas en el inventario");
        add("gui.shotlocks_bag.complain","Solo puedes tener una sola bolsa de tiros certeros en el inventario");
        add("gui.keychains_bag.complain","Solo puedes tener una sola bolsa de llaveros en el inventario");
        add("gui.consumables_bag.complain","Solo puedes tener una sola bolsa de consumibles en el inventario");

        //Proof of Heart
        add("gui.proofofheart.desc", "Úsalo para salir de la Organización XIII");
        add("gui.proofofheart.desc2", "No podrás usarlo si llevas la ropa de la Organización XIII");
        add("gui.proofofheart.notinorg", "No estás en la Organización XIII");
        add("gui.proofofheart.leftorg", "Has salido de la Organización XIII");
        add("gui.proofofheart.unequip", "Primero desequípate la ropa de la Organización XIII");

        //Organization XIII
        add("gui.org.line1", "Al llevar el Ropaje Oscuro te vuelves un miembro de la Organización XIII.");
        add("gui.org.line1.nobody", "Ahora que eres uno con tu Incorpóreo, puedes ser miembro de la Organización XIII.");
        add("gui.org.line2", "Elige un miembro de la Organización XIII para alinearte con él.");
        add("gui.org.line3", "Tu elección determinará tu arma inicial.");
        add("gui.org.line4", "Deseas alinearte con %1$s?");
        add("gui.org.line5", "Costará de cambiar dicha decisión.");
        add("gui.org.ok", "Ok");
        add("gui.org.select", "Seleccionar");
        add("gui.org.cancel", "Cancelar");
        add("gui.org.confirm", "Confirmar");

        //Save point
        add(Gui_Save_Creation_Title, "Nombre punto de guardado");
        add(Gui_Save_Creation_Prompt, "Introduce un nombre para este punto de guardado");
        add(Gui_Save_Creation_Global, "Establecer visibilidad global");
        add(Gui_Save_Creation_Global_Desc, "Convierte este punto en accesible para todos los jugadores");
        add(Gui_Save_Creation_Accept, "Guardar");

        add(Gui_Save_Main_CurrentPosition, "Estás aquí");
        add(Gui_Save_Main_Sort, "Ordenar:");
        add(Gui_Save_Main_Rename, "Nombre");
        add(Gui_Save_Main_Retake, "Foto");

        add(Gui_Save_Sorting_ByRecent, "Reciente");
        add(Gui_Save_Sorting_ByName, "Nombre");
        add(Gui_Save_Sorting_ByDimension, "Dimensión");
        add(Gui_Save_Sorting_ByOwner, "Dueño");
        add(Gui_Save_Sorting_Ascending, "Ascendiente");
        add(Gui_Save_Sorting_Descending, "Descendiente");


        //K.O. Screen
        add(Gui_KO_Die, "Rendirse");
        add(Gui_KO_Quit, "Salir");

        //Item Get screen
        add(Gui_ItemGet_Obtained, "OBTENIDO");

        //Level up messages
        add(Stats_LevelUp_Str, "¡Fuerza aumentada!");
        add(Stats_LevelUp_Def, "¡Defensa aumentada!");
        add(Stats_LevelUp_Magic, "¡Magia aumentada!");
        add(Stats_LevelUp_HP, "¡VT Máxima aumentada!");
        add(Stats_LevelUp_MP, "¡PM Máximos aumentados!");
        add(Stats_LevelUp_AP, "¡PH Máximos aumentados!");
        add(Stats_LevelUp_FormGauge, "¡Aumenta el indic. de Forma!");
        add(Stats_LevelUp_MaxAccessories, "¡Espacio para accesorios +1!");
        add(Stats_LevelUp_MaxArmors, "¡Espacio para armaduras +1!");
        add(Stats_LevelUp_MaxMagics,"¡Espacio para hechizos +1!");
        add(Stats_LevelUp_MaxItems,"¡Espacio para objetos +1!");
        add(Stats_LevelNext, "Sig. nivel");
        add(Stats_MunnyGet, "¡Platines!");

        //Abilities
        addAbilityWithDesc(ModAbilities.AUTO_VALOR, "Auto-valentía", "En casos de emergencia, si la Forma valiente está disponible, el comando de reacción cambia a Valiente.");
        addAbilityWithDesc(ModAbilities.AUTO_WISDOM, "Auto-sabia", "En casos de emergencia, si la Forma sabia está disponible, el comando de reacción cambia a Sabia.");
        addAbilityWithDesc(ModAbilities.AUTO_LIMIT, "Auto-suma", "En casos de emergencia, si la Forma suma está disponible, el comando de reacción cambia a Suma.");
        addAbilityWithDesc(ModAbilities.AUTO_MASTER, "Auto-maestra", "En casos de emergencia, si la Forma maestra está disponible, el comando de reacción cambia a Maestra.");
        addAbilityWithDesc(ModAbilities.AUTO_FINAL, "Auto-final", "En casos de emergencia, si la Forma final está disponible, el comando de reacción cambia a Final.");
        addAbilityWithDesc(ModAbilities.FLOWSTEP, "Paso fluido", "Click derecho mientras fijas un tiro certero para usar el modo ágil hacia el último enemigo fijado.");

        addGrowthAbility(ModAbilities.HIGH_JUMP, "¡Ahora saltarás más alto!", "Salto de altura 1", "Salto de altura 2", "Salto de altura 3", "Salto de altura MÁX");
        addGrowthAbility(ModAbilities.QUICK_RUN, "Si pulsas la tecla de acción mientras corres harás un sprint.", "Carrera rápida 1", "Carrera rápida 2", "Carrera rápida 3", "Carrera rápida MÁX");
        addGrowthAbility(ModAbilities.DODGE_ROLL, "Si pulsas la tecla de acción mientras caminas darás una voltereta.", "Voltereta 1", "Voltereta 2", "Voltereta 3", "Voltereta MÁX");
        addGrowthAbility(ModAbilities.AERIAL_DODGE, "En el aire puedes volver a saltar para dar un doble salto.", "Regate aéreo 1", "Regate aéreo 2", "Regate aéreo 3", "Regate aéreo MÁX.");
        addGrowthAbility(ModAbilities.GLIDE, "En el aire, mantén pulsada la tecla de salto para planear.", "Planeador 1", "Planeador 2", "Planeador 3", "Superplaneador");
        addAbilityWithDesc(ModAbilities.AIR_SLIDE, "Impulso aéreo", "Si pulsas la tecla de acción mientras estás en el aire podrás impulsarte hacia delante. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.WALL_KICK,"Rebote","Usa impulso aéreo contra una pared para propulsarte con ella y entrar en el Modo acróbata. Cuantos más activas, más rebotes.");
        addAbilityWithDesc(ModAbilities.SUPERJUMP, "Supersalto", "En el Modo acróbata, pulsa el botón de salto para saltar muy, muy alto. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.AERIAL_RECOVERY, "Recuperación Aérea", "Si te derriban, pulsa saltar y recuperarás rápidamente el equilibrio.");
        addAbilityWithDesc(ModAbilities.GUARD, "Bloqueo", "Si pulsas clic derecho con una llave espada podrás eludir ataques enemigos y contraatacar. No disponible en el modo de combate de Epic Fight.");
        addAbilityWithDesc(ModAbilities.COUNTERGUARD, "Contrabloqueo", "Si atacas justo al bloquear, devolverás el ataque al enemigo.");
        addAbilityWithDesc(ModAbilities.SUPERSLIDE, "Superdeslizamiento", "En el Modo acróbata, pulsa la tecla de acción para darte mucho impulso en esa dirección. Cuantos más activas, mayor efecto.");

        addAbilityWithDesc(ModAbilities.SCAN, "Libra", "Muestra la VT actual del enemigo fijado.");
        addAbilityWithDesc(ModAbilities.ZERO_EXP, "Experiencia 0", "No ganas experiencia al derrotar enemigos.");
        addAbilityWithDesc(ModAbilities.MP_HASTE, "Prisa PM", "Si consumes todos los PM, aumenta la velocidad de recuperación de los mismos. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.MP_HASTERA, "Prisa PM+", "Si consumes todos los PM, aumenta mucho la velocidad de recuperación de los mismos. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.MP_HASTEGA, "Prisa PM++", "Si consumes todos los PM, aumenta muchísimo la velocidad de recuperación de los mismos. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.MP_RAGE,  "Aspirar Daño", "Recupera PM en proporción al daño que recibes. Si activas más, el efecto aumentará.");
        addAbilityWithDesc(ModAbilities.DAMAGE_CONTROL, "Control de Daño", "Recibes la mitad del daño cuando tu VT sea igual o inferior al 25%. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.DAMAGE_DRIVE, "Fusión por daño", "Llena el indicador de Fusión cada vez que sufres daño. La recarga es proporcional al daño recibido.");
        addAbilityWithDesc(ModAbilities.DRIVE_BOOST, "Extrafusión", "Permite una recuperación más rápida del indicador de Fusión durante la Carga PM. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.FORM_BOOST, "Extraforma", "Aumenta la duración de cada Forma de Fusión. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.FIRE_BOOST, "Extrapiro", "Aumenta el daño de los ataques Piro. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.BLIZZARD_BOOST, "Extrahielo", "Aumenta el daño de los ataques Hielo. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.WATER_BOOST, "Extraaqua", "Aumenta el daño de los ataques Aqua. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.THUNDER_BOOST, "Extraelectro", "Aumenta el daño de los ataques Electro. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.TREASURE_MAGNET, "Atracción", "Acerca y recoge objetos cercanos. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.EXPERIENCE_BOOST, "Extraexperiencia", "Si la VT cae a menos de la mitad, aumenta un 100% la experiencia ganada al vencer enemigos. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.ENCOUNTER_PLUS, "Más Encuentros", "Aumenta la cantidad de enemigos que aparecen a tu alrededor. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.SECOND_CHANCE, "Último Estertor", "Asegura un punto de vitalidad si recibes daños severos.");
        addAbilityWithDesc(ModAbilities.ONCE_MORE, "Una vez más", "Asegura un punto de vitalidad si recibes daños a causa de un combo.");
        addAbilityWithDesc(ModAbilities.LIGHT_AND_DARKNESS, "Luz y Oscuridad", "Proporciona un poder tan misterioso como poderoso.");
        addAbilityWithDesc(ModAbilities.SYNCH_BLADE, "Espada Doble", "Tendrás una arma en cada mano. Dispondrás también de las habilidades de la mano izquierda.");
        addAbilityWithDesc(ModAbilities.MP_SAFETY, "Seguridad PM", "Impide entrar en Carga PM cuando se acaben los PM usando los atajos, excepto si se usa Cura");
        addAbilityWithDesc(ModAbilities.DRIVE_CONVERTER, "Cambia Fusión", "Incrementa el valor de todos los premios de Fusión");
        addAbilityWithDesc(ModAbilities.FOCUS_CONVERTER, "Cambia Tino", "Incrementa el valor de todos los premios Tino");
        addAbilityWithDesc(ModAbilities.FULL_MP_BLAST, "Magia Extrapotente", "Cuando tengas todos tus PM, se aumenta el poder de la primera habilidad mágica que uses en un 50%. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.WIZARDS_RUSE, "Ardid de Hechicero", "Permite recuperar VT proporcional a los PM que consumes. Cuantas más activas, más posibilidades de que ocurra.");
        addAbilityWithDesc(ModAbilities.EXTRA_CAST, "Un hechizo más", "Permite usar una última magia antes de quedarte sin PM.");
        addAbilityWithDesc(ModAbilities.MP_THRIFT, "Ahorrar PM", "Reduce el coste mágico en un 20%. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.CRITICAL_BOOST, "Extracríticos", "Aumenta el daño inflingido por golpes críticos en un 10%. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.JACKPOT, "Más Premios", "Incrementa el valor de los premios de VT, PM y Platines. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.LUCKY_STRIKE, "Buena Suerte", "Trae suerte, fortuna y saqueo al portador, aumentando la cantidad de objetos recolectados. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.ITEM_BOOST, "Extraobjetos", "Aumenta el efecto de los objetos de cura en la batalla en un 50%. Cuantos más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.FIRAZA, "Piro+++", "Permite al usuario obtener el comando de reacción Piro+++.");
        addAbilityWithDesc(ModAbilities.BLIZZAZA, "Hielo+++", "Permite al usuario obtener el comando de reacción Hielo+++.");
        addAbilityWithDesc(ModAbilities.WATERZA, "Aqua+++", "Permite al usuario obtener el comando de reacción Aqua+++.");
        addAbilityWithDesc(ModAbilities.THUNDAZA, "Electro+++", "Permite al usuario obtener el comando de reacción Electro+++.");
        addAbilityWithDesc(ModAbilities.CURAZA, "Cura+++", "Permite al usuario obtener el comando de reacción Cura+++.");
        addAbilityWithDesc(ModAbilities.GRAND_MAGIC_HASTE, "Gran Prisa Mágica", "Otorga al usuario una probabilidad más alta para invocar una magia mejorada. Cuantas más activas, mayor probabilidad.");
        addAbilityWithDesc(ModAbilities.GRAND_MAGIC_EXTENDER, "Gran magia extra", "Aumenta el tiempo de disponibilidad de los comandos de Gran magia. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.BERSERK_CHARGE, "Carga de Locura", "Otorga al usuario +2 de Fuerza durante la Recarga de PM. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.LEAF_BRACER, "Hoja Sana", "Utilizar Cura continuará aún que te ataquen.");
        addAbilityWithDesc(ModAbilities.HP_GAIN, "Saqueo VT", "Recuperas VT cuando impacta un Tiro Certero. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.ENDLESS_MAGIC, "Combo ahorramagia", "Reduce el tiempo de descanso entre magia y magia. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.DARK_DOMINATION, "Dominio Oscuro", "Permite al usuario controlar la Antiforma a voluntad.");
        addAbilityWithDesc(ModAbilities.MAGIC_LOCK_ON, "Blanco Fijo Mágico", "Permite al usuario invocar magias en la posición de la entidad fijada.");
        addAbilityWithDesc(ModAbilities.COMBO_PLUS, "Combo+", "Aumenta en 1 el combo máximo en tierra. Cuantas más activas, más largos son los combos.");
        addAbilityWithDesc(ModAbilities.NEGATIVE_COMBO, "Combo Negativo", "Reduce en 1 el combo máximo en tierra y en el aire. Cuantas más activas, mayor efecto.");
        addAbilityWithDesc(ModAbilities.FINISHING_PLUS, "Letal+", "Lanza varios ataques letales después de los combos.");
        addAbilityWithDesc(ModAbilities.PROTECT, "Coraza", "Absorbe el 10% del daño recibido.");
        addAbilityWithDesc(ModAbilities.PROTECTRA, "Coraza+", "Absorbe el 20% del daño recibido.");
        addAbilityWithDesc(ModAbilities.PROTECTGA, "Coraza++", "Absorbe el 40% del daño recibido.");

        //Magic
        add(ModMagic.FIRE.get(), "Piro");
        add(ModMagic.FIRA.get(), "Piro+");
        add(ModMagic.FIRAGA.get(), "Piro++");
        add(ModMagic.FIRAZA.get(), "Piro+++");

        add(ModMagic.BLIZZARD.get(), "Hielo");
        add(ModMagic.BLIZZARA.get(), "Hielo+");
        add(ModMagic.BLIZZAGA.get(), "Hielo++");
        add(ModMagic.BLIZZAZA.get(), "Hielo+++");

        add(ModMagic.WATER.get(), "Aqua");
        add(ModMagic.WATERA.get(), "Aqua+");
        add(ModMagic.WATERGA.get(), "Aqua++");
        add(ModMagic.WATERZA.get(), "Aqua+++");

        add(ModMagic.THUNDER.get(), "Electro");
        add(ModMagic.THUNDARA.get(), "Electro+");
        add(ModMagic.THUNDAGA.get(), "Electro++");
        add(ModMagic.THUNDAZA.get(), "Electro+++");

        add(ModMagic.CURE.get(), "Cura");
        add(ModMagic.CURA.get(), "Cura+");
        add(ModMagic.CURAGA.get(), "Cura++");
        add(ModMagic.CURAZA.get(), "Cura+++");

        add(ModMagic.AERO_SHIELD.get(), "Escudo Aero");
        add(ModMagic.AERORA_SHIELD.get(), "Escudo Aero+");
        add(ModMagic.AEROGA_SHIELD.get(), "Escudo Aero++");
        add(ModMagic.AERO.get(), "Aero");
        add(ModMagic.AERORA.get(), "Aero+");
        add(ModMagic.AEROGA.get(), "Aero++");

        add(ModMagic.MAGNET.get(), "Magneto");
        add(ModMagic.MAGNERA.get(), "Magneto+");
        add(ModMagic.MAGNEGA.get(), "Magneto++");

        add(ModMagic.REFLECT.get(), "Reflejo");
        add(ModMagic.REFLERA.get(), "Reflejo+");
        add(ModMagic.REFLEGA.get(), "Reflejo++");

        add(ModMagic.GRAVITY.get(), "Gravedad");
        add(ModMagic.GRAVIRA.get(), "Gravedad+");
        add(ModMagic.GRAVIGA.get(), "Gravedad++");

        add(ModMagic.STOP.get(), "Paro");
        add(ModMagic.STOPRA.get(), "Paro+");
        add(ModMagic.STOPGA.get(), "Paro++");

        add(ModMagic.ZERO_GRAVITY.get(), "Ingravidez");
        add(ModMagic.ZERO_GRAVIRA.get(), "Ingravidez+");
        add(ModMagic.ZERO_GRAVIGA.get(), "Ingravidez++");



        add(ModMagic.DARK_FIRAGA.get(),"Nigro Piro++");
        add(ModMagic.TRIPLE_FIRAGA.get(),"Triple Piro++");
        add(ModMagic.CRAWLING_FIRAGA.get(),"Tardo Piro++");
        add(ModMagic.FISSION_FIRAGA.get(),"Lluvia Piro++");
        add(ModMagic.FIRAGA_BURST.get(),"Descarga Ígnea");
        add(ModMagic.FIRE_BARRIER.get(),"Barrera Piro");
        add(ModMagic.FIRA_BARRIER.get(),"Barrera Piro+");
        add(ModMagic.FIRAGA_BARRIER.get(),"Barrera Piro++");
        add(ModMagic.RAGING_STORM.get(),"Pira");
        add(ModMagic.STRIKE_RAID.get(),"Tiro Mortífero");
        add(ModMagic.IGNITE.get(),"Ignición");

        add(ModMagic.TRIPLE_BLIZZAGA.get(),"Triple Hielo++");
        add(ModMagic.DEEP_FREEZE.get(),"Hipotermia");
        add(ModMagic.GLACIER.get(),"Glaciar");
        add(ModMagic.ICE_BARRAGE.get(),"Asalto Gélido");

        add(ModMagic.THUNDAGA_SHOT.get(),"Tiro Electro++");
        add(ModMagic.TRIPLE_PLASMA.get(),"Triplasma");

        add(ModMagic.BLACKOUT.get(),"Apagón");
        add(ModMagic.POISON.get(),"Toxis");

        add(ModMagic.BALLOON.get(), "Globo");
        add(ModMagic.BALLOONRA.get(), "Globo+");
        add(ModMagic.BALLOONGA.get(), "Globo++");

        add(ModMagic.SPARK.get(), "Chispa");
        add(ModMagic.SPARKRA.get(), "Chispa+");
        add(ModMagic.SPARKGA.get(), "Chispa++");

        add(ModMagic.MINE_SHIELD.get(), "Escudo de Minas");
        add(ModMagic.MINE_SQUARE.get(), "Cuadro de Minas");
        add(ModMagic.SEEKER_MINE.get(), "Mina Astuta");

        add(ModMagic.WARP.get(),"Exilio");
        add(ModMagic.FAITH.get(),"Sanctus");
        add(ModMagic.ESUNA.get(),"Esna");
        add(ModMagic.CONFUSE.get(),"Confu");
        add(ModMagic.BIND.get(),"Enlace");
        add(ModMagic.MINI.get(),"Minimalia");
        add(ModMagic.SLOW.get(),"Freno");


        //Limits
        addLimit(ModLimits.LASER_CIRCLE, "Círculo Láser");
        addLimit(ModLimits.LASER_DOME, "Cúpula Láser");
        addLimit(ModLimits.ARROW_RAIN, "Lluvia Flechada");
        addLimit(ModLimits.SLOW_THUNDER_TRAIL, "Estela Relámpago Lenta");
        addLimit(ModLimits.FAST_THUNDER_TRAIL, "Estela Relámpago Veloz");
        addLimit(ModLimits.FLAME_WHEEL, "Anillo de Llamas");
        addLimit(ModLimits.FIRE_WALL, "Jaula de Fuego");
        addLimit(ModLimits.LANCE_STORM, "Tormenta de Lanzas");
        addLimit(ModLimits.FALLING_SPEAR, "Lanza Caída");
        addLimit(ModLimits.BERSERK_CLAYMORE, "Claymore Salvaje");
        addLimit(ModLimits.POWERUP, "Potenciación");
        addLimit(ModLimits.ROCKY_PILLARS, "Pilares Rocosos");
        addLimit(ModLimits.ICE_PILLARS, "Pilares Gélidos");
        addLimit(ModLimits.WATER_TRAIL, "Estela de Agua");
        addLimit(ModLimits.WATER_WALL, "Jaula de Agua");
        addLimit(ModLimits.CARD_RING, "Jaula de Cartas");
        addLimit(ModLimits.SCYTHE_DASH, "Esprint de Guadaña");
        addLimit(ModLimits.PETAL_VOID, "Vacío de Pétalos");
        addLimit(ModLimits.LIGHT_BARRAGE, "Ráfaga de Luz");
        addLimit(ModLimits.ILLUSORY_METEOR, "Meteoro Ilusorio");

        //Shotlocks
        addShotlock(ModShotlocks.RAGNAROK, "Ragnarok");
        addShotlock(ModShotlocks.DARK_VOLLEY, "Volea Umbría");
        addShotlock(ModShotlocks.PRISM_RAIN, "Chorro Irisado");
        addShotlock(ModShotlocks.SONIC_SHADOW, "Sombra Sónica");
        addShotlock(ModShotlocks.ULTIMA_CANNON, "Cañón Artema");
        addShotlock(ModShotlocks.METEOR_SHOWER, "Lluvia Meteórica");
        addShotlock(ModShotlocks.MULTIVORTEX, "Multivórtice");
        addShotlock(ModShotlocks.LIGHTBLOOM, "Fogonazo");
        addShotlock(ModShotlocks.FLAME_SALVO, "Salva Ígnea");
        addShotlock(ModShotlocks.ABSOLUTE_ZERO, "Cero Absoluto");
        addShotlock(ModShotlocks.THUNDERSTORM, "Tronada");
        addShotlock(ModShotlocks.CHAOS_SNAKE, "Súbito Caos");
        addShotlock(ModShotlocks.BUBBLE_BLASTER, "Tiro Burbuja");
        addShotlock(ModShotlocks.BIO_BARRAGE, "Biodescarga");
        addShotlock(ModShotlocks.PULSE_BOMB, "Bomba de Pulso");
        addShotlock(ModShotlocks.PHOTON_CHARGE, "Carga Fotónica");
        addShotlock(ModShotlocks.LIGHTNING_RAY, "Rayo Célere");

        //Blox
        addBlock(ModBlocks.normalBlox, "Bloque Normal");
        addBlock(ModBlocks.hardBlox, "Bloque Duro");
        addBlock(ModBlocks.metalBlox, "Bloque Metálico");
        addBlock(ModBlocks.dangerBlox, "Bloque Peligroso");
        addBlock(ModBlocks.bounceBlox, "Bloque de Rebote");
        addBlock(ModBlocks.blastBlox, "Bloque Explosivo");
        addBlock(ModBlocks.ghostBlox, "Bloque Fantasma");
        addBlock(ModBlocks.prizeBlox, "Bloque de Premio");
        addBlock(ModBlocks.rarePrizeBlox, "Bloque de Premio Raro");
        addBlock(ModBlocks.magnetBlox, "Bloque Magnético");
        addTintedBlock(ModBlocks.flowmotionRails, "Raíl de Flowmotion (%s)");
        addBlock(ModBlocks.pairBlox, "Bloque Emparejado");
        addBlock(ModBlocks.infestedNormalBlox, "Bloque Normal Infestado");
        addBlock(ModBlocks.gummiMeteor, "Meteorito Gummi");
        addBlock(ModBlocks.magicTarget, "Diana Mágica");

        //Ores
        addBlock(ModBlocks.blazingOre, "Mena ígnea");
        addBlock(ModBlocks.blazingOreN, "Mena ígnea del Nether");
        addBlock(ModBlocks.blazingOreD, "Mena ígnea de pizarra profunda");
        addBlock(ModBlocks.soothingOre, "Mena Vital");
        addBlock(ModBlocks.soothingOreD, "Mena Vital de pizarra profunda");
        addBlock(ModBlocks.writhingOre, "Mena Tortuosa");
        addBlock(ModBlocks.writhingOreN, "Mena Tortuosa del Nether");
        addBlock(ModBlocks.writhingOreE, "Mena Tortuosa del End");
        addBlock(ModBlocks.writhingOreD, "Mena Tortuosa de pizarra profunda");
        addBlock(ModBlocks.betwixtOre, "Mena Neutra");
        addBlock(ModBlocks.betwixtOreD, "Mena Neutra de pizarra profunda");
        addBlock(ModBlocks.betwixtOreE, "Mena Neutra del End");
        addBlock(ModBlocks.wellspringOre, "Mena de Poder");
        addBlock(ModBlocks.wellspringOreN, "Mena de Poder del Nether");
        addBlock(ModBlocks.frostOre, "Mena Fría");
        addBlock(ModBlocks.frostOreD, "Mena Fría de pizarra profunda");
        addBlock(ModBlocks.lucidOre, "Mena Clara");
        addBlock(ModBlocks.lightningOre, "Mena Luminosa");
        addBlock(ModBlocks.pulsingOre, "Mena de Fuerza");
        addBlock(ModBlocks.pulsingOreD, "Mena de Fuerza de pizarra profunda");
        addBlock(ModBlocks.pulsingOreE, "Mena de Fuerza del End");
        addBlock(ModBlocks.remembranceOre, "Mena Evocadora");
        addBlock(ModBlocks.hungryOre, "Mena Voraz");
        addBlock(ModBlocks.sinisterOre, "Mena Siniestra");
        addBlock(ModBlocks.sinisterOreD, "Mena Siniestra de pizarra profunda");
        addBlock(ModBlocks.stormyOre, "Mena Recia");
        addBlock(ModBlocks.stormyOreD, "Mena Recia de pizarra profunda");
        addBlock(ModBlocks.tranquilityOre, "Mena Sosegada");
        addBlock(ModBlocks.twilightOre, "Mena Crepuscular");
        addBlock(ModBlocks.twilightOreD, "Mena Crepuscular de pizarra profunda");
        addBlock(ModBlocks.twilightOreN, "Mena Crepuscular del Nether");

        //Other
        addBlock(ModBlocks.mosaic_stained_glass, "Mosaico de Cristal Tintado");
        addBlock(ModBlocks.orgPortal, "Portal de la Organización");
        addBlock(ModBlocks.moogleProjector, "Proyector de Moguri");
        addBlock(ModBlocks.struggleBoard, "Tablón de Combate");
        addBlock(ModBlocks.station_of_awakening_core, "Núcleo de Estación del Despertar");
        addBlock(ModBlocks.magicalChest, "Cofre Mágico");
        addBlock(ModBlocks.pedestal, "Pedestal");
        addBlock(ModBlocks.treasureChest, "Cofre del Tesoro");
        addBlock(ModBlocks.savepoint, "Punto de Guardado");
        add("block." + MODID + ".linked_savepoint", "Punto de Guardado Enlazado");
        add("block." + MODID + ".warp_point", "Punto de Guardado Interdimensional");
        addBlock(ModBlocks.soADoor, "Puerta Misteriosa");
        addBlock(ModBlocks.gummiHangar, "Hangar Gummi");
        addBlock(ModBlocks.sorCore, "Núcleo de Estación del Pesar");
        add("enchantment." + MODID + ".vanquish", "Purga");
        add("enchantment." + MODID + ".vanquish.desc", "Permite al arma golpear a Sincorazón e Incorpóreos, algo que si no solo pueden las llaves espada y las armas de la Organización.");
        addBlock(ModBlocks.dataPortal, "Portal de Datos");
        addBlock(ModBlocks.airstepTarget, "Punto de modo ágil");
        addItem(ModItems.struggle_poster, "Póster de Struggle");
        add("kingdomkeys.poster.saved", "¡Ubicación del tablero de Struggle guardada!");
        add("kingdomkeys.poster.no_target", "Este póster todavía no está sintonizado con nada.");
        add("kingdomkeys.poster.retuned", "¡Brújula resintonizada con la ubicación del Struggle!");
        add("kingdomkeys.poster.dimension", "Dimensión: ");
        add("kingdomkeys.poster.coords", "Coordenadas: ");
        add("kingdomkeys.poster.save_hint", "¡Agáchate + clic derecho en un tablero de Struggle para guardar su ubicación!");
        add("kingdomkeys.poster.use_compass","¡Usa clic derecho con una brújula en mano para sintonizarla!");


        add("savepoint.drive", "recuperación de fusión");
        add("savepoint.feed", "alimentación");
        add("savepoint.focus", "recuperación de tino");
        add("savepoint.healing", "curación");
        add("savepoint.magic", "recuperación de magia");
        add("savepoint.max_upgrade", "último nivel alcanzado");
        add("savepoint.maxed", "Velocidad de %s está al máximo");
        add("savepoint.upgrade", "La velocidad de %s está al %s%%");
        add("savepoint.upgrade_type", "Punto de guardado mejorado a %s");
        add("savepoint.unavailable","Este punto de guardado no ofrece %s");
        add("savepoint.tooltip.dimension","Dimensión");
        add("savepoint.tooltip.owner","Dueño");
        add("savepoint.stat.hp","VT");
        add("savepoint.stat.mp","PM");
        add("savepoint.stat.hunger","Comida");
        add("savepoint.stat.focus","Tino");
        add("savepoint.stat.drive","Fusión");


        //Castle Oblivion
        addBlock(ModBlocks.cardDoor, "Puerta de Carta");
        addBlock(ModBlocks.structureWall, "Pared de Estructura");
        addBlock(ModBlocks.risingWater, "Agua Ascendente");
        addItem(ModItems.risingWaterBucket, "Cubo de Agua Ascendente");
        addBlock(ModBlocks.castleOblivionWall, "Bloque del Olvido");
        addBlock(ModBlocks.castleOblivionWallChiseled, "Bloque del Olvido chiselado");
        addBlock(ModBlocks.castleOblivionWall2, "Bloque del Olvido oscuro");
        addBlock(ModBlocks.castleOblivionWall3, "Bloque del Olvido sombrío");
        addBlock(ModBlocks.castleOblivionPillar, "Pilar del Olvido");
        addBlock(ModBlocks.castleOblivionStairs, "Escaleras del Olvido");
        addBlock(ModBlocks.castleOblivionSlab, "Losa del Olvido");

        //Realm of Darkness
        addBlock(ModBlocks.rodCrackedStone, "Piedra Oscura Agrietada");
        addBlock(ModBlocks.rodSand, "Arena Oscura");
        addBlock(ModBlocks.rodStone, "Piedra Oscura");

        //Gummi
        //Angular
        addTintedBlock(ModBlocks.gummiCubes, "Gummi Angular (Cubo %s)");
        addTintedBlock(ModBlocks.gummiShellCubes, "Gummi Escudo (Cubo %s)");
        addTintedBlock(ModBlocks.gummiDispelCubes, "Gummi Antimagia (Cubo %s)");
        addTintedBlock(ModBlocks.gummiWedges, "Gummi Angular (Cuña %s)");
        addTintedBlock(ModBlocks.gummiShellWedges, "Gummi Escudo (Cuña %s)");
        addTintedBlock(ModBlocks.gummiDispelWedges, "Gummi Antimagia (Cuña %s)");
        addTintedBlock(ModBlocks.gummiPyramids, "Gummi Angular (Pirámide %s)");
        addTintedBlock(ModBlocks.gummiShellPyramids, "Gummi Escudo (Pirámide %s)");
        addTintedBlock(ModBlocks.gummiDispelPyramids, "Gummi Antimagia (Pirámide %s)");
        addTintedBlock(ModBlocks.gummiInnerCorners, "Gummi Angular (Esquina interior %s)");
        addTintedBlock(ModBlocks.gummiShellInnerCorners, "Gummi Escudo (Esquina interior %s)");
        addTintedBlock(ModBlocks.gummiDispelInnerCorners, "Gummi Antimagia (Esquina interior %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramids, "Gummi Angular (Pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramids, "Gummi Escudo (Pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramids, "Gummi Antimagia (Pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramidBases, "Gummi Angular (Base de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramidBases, "Gummi Escudo (Base de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramidBases, "Gummi Antimagia (Base de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiSquarePyramidTips, "Gummi Angular (Punta de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiShellSquarePyramidTips, "Gummi Escudo (Punta de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiDispelSquarePyramidTips, "Gummi Antimagia (Punta de pirámide cuadrada %s)");
        addTintedBlock(ModBlocks.gummiSteepWedgeBases, "Gummi Angular (Base de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiShellSteepWedgeBases, "Gummi Escudo (Base de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiDispelSteepWedgeBases, "Gummi Antimagia (Base de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiSteepWedgeTips, "Gummi Angular (Punta de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiShellSteepWedgeTips, "Gummi Escudo (Punta de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiDispelSteepWedgeTips, "Gummi Antimagia (Punta de cuña empinada %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramids, "Gummi Angular (Pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramids, "Gummi Escudo (Pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramids, "Gummi Antimagia (Pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramidBases, "Gummi Angular (Base de pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramidBases, "Gummi Escudo (Base de pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramidBases, "Gummi Antimagia (Base de pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiTriangularPyramidTips, "Gummi Angular (Punta de pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiShellTriangularPyramidTips, "Gummi Escudo (Punta de pirámide triangular %s)");
        addTintedBlock(ModBlocks.gummiDispelTriangularPyramidTips, "Gummi Antimagia (Punta de pirámide triangular %s)");
        //Tubulares
        addTintedBlock(ModBlocks.gummiCylinders, "Gummi Tubular (Cilindro %s)");
        addTintedBlock(ModBlocks.gummiShellCylinders, "Gummi Escudo (Cilindro %s)");
        addTintedBlock(ModBlocks.gummiDispelCylinders, "Gummi Antimagia (Cilindro %s)");
        addTintedBlock(ModBlocks.gummiDomes, "Gummi Tubular (Domo %s)");
        addTintedBlock(ModBlocks.gummiShellDomes, "Gummi Escudo (Domo %s)");
        addTintedBlock(ModBlocks.gummiDispelDomes, "Gummi Antimagia (Domo %s)");
        addTintedBlock(ModBlocks.gummiCones, "Gummi Tubular (Cono %s)");
        addTintedBlock(ModBlocks.gummiShellCones, "Gummi Escudo (Cono %s)");
        addTintedBlock(ModBlocks.gummiDispelCones, "Gummi Antimagia (Cono %s)");
        //Curvos
        addTintedBlock(ModBlocks.gummiPies, "Gummi Curvo (Tarta %s)");
        addTintedBlock(ModBlocks.gummiShellPies, "Gummi Escudo (Tarta %s)");
        addTintedBlock(ModBlocks.gummiDispelPies, "Gummi Antimagia (Tarta %s)");
        addTintedBlock(ModBlocks.gummiRoundCorners, "Gummi Curvo (Corner %s)");
        addTintedBlock(ModBlocks.gummiShellRoundCorners, "Gummi Escudo (Corner %s)");
        addTintedBlock(ModBlocks.gummiDispelRoundCorners, "Gummi Antimagia (Corner %s)");
        //Cockpits
        addTintedBlock(ModBlocks.gummiBubbleHelms, "Gummi Casco curvo (%s)");
        addTintedBlock(ModBlocks.gummiMiniHelms, "Gummi Mini Casco (%s)");
        //Weapons
        addBlock(ModBlocks.gummiFire, "Gummi Piro");
        addBlock(ModBlocks.gummiFira, "Gummi Piro+");
        addBlock(ModBlocks.gummiFiraga, "Gummi Piro++");
        addBlock(ModBlocks.gummiFiraga2, "Gummi Piro++ 02");
        addBlock(ModBlocks.gummiBlizzard, "Gummi Hielo");
        addBlock(ModBlocks.gummiBlizzara, "Gummi Hielo+");
        addBlock(ModBlocks.gummiBlizzaga, "Gummi Hielo++");
        addBlock(ModBlocks.gummiBlizzaga2, "Gummi Hielo++ 02");
        addBlock(ModBlocks.gummiGravity, "Gummi Gravedad");
        addBlock(ModBlocks.gummiGravira, "Gummi Gravedad+");
        addBlock(ModBlocks.gummiGraviga, "Gummi Gravedad++");
        addBlock(ModBlocks.gummiGraviga2, "Gummi Gravedad++ 02");
        addBlock(ModBlocks.gummiWater, "Gummi Aqua");
        addBlock(ModBlocks.gummiWatera, "Gummi Aqua+");
        addBlock(ModBlocks.gummiWaterga, "Gummi Aqua++");
        addBlock(ModBlocks.gummiWaterga2, "Gummi Aqua++ 02");

        addBlock(ModBlocks.gummiCore, "Núcleo Gummi");

        //Aeros
        addTintedBlock(ModBlocks.gummiAeroTriangles, "Gummi Aero (Triángulo %s)");
        addTintedBlock(ModBlocks.gummiAeroSquares, "Gummi Aero (Cuadrado %s)");

        //Engines
        addBlock(ModBlocks.gummiVernier, "Gummi Envión");
        addBlock(ModBlocks.gummiThruster, "Gummi Cohete");
        addTintedBlock(ModBlocks.gummiBoosters, "Gummi Impulso %s");
        addTintedBlock(ModBlocks.gummiHolys, "Gummi Sanctus %s");
        addTintedBlock(ModBlocks.gummiFlares, "Gummi Fulgor %s");
        addTintedBlock(ModBlocks.gummiHastes, "Gummi Prisa %s");


        //Thrusters: Envión, Cohete, Impulso
        //Canons: Gummi Electro, Gummi Electro+, Gummi Electro++,
        //Lasers: Cometa, Meteo, Artema
        //Cockpits: Gummi Cura, Gummi Cura+?, Gummi Cura++, Gummi Lázaro (revive)

        // Drive Forms
        addDriveForm(ModDriveForms.VALOR, "Valiente");
        addDriveForm(ModDriveForms.WISDOM, "Sabia");
        addDriveForm(ModDriveForms.LIMIT, "Suma");
        addDriveForm(ModDriveForms.MASTER, "Maestra");
        addDriveForm(ModDriveForms.FINAL, "Final");
        addDriveForm(ModDriveForms.ANTI, "Antiforma");

        // Reaction Commands
        addReactionCommand(ModReactionCommands.AUTO_VALOR, "Auto-valiente");
        addReactionCommand(ModReactionCommands.AUTO_WISDOM, "Auto-sabia");
        addReactionCommand(ModReactionCommands.AUTO_LIMIT, "Auto-suma");
        addReactionCommand(ModReactionCommands.AUTO_MASTER, "Auto-maestra");
        addReactionCommand(ModReactionCommands.AUTO_FINAL, "Auto-final");
        addReactionCommand(ModReactionCommands.RAID, "Raid");
        addReactionCommand(ModReactionCommands.JUDGMENT, "Juicio");
        addReactionCommand(ModReactionCommands.SAVE, "Guardar");
        addReactionCommand(ModReactionCommands.LAUNCH, "Despegar");
        addReactionCommand(ModReactionCommands.LAND, "Aterrizar");
        addReactionCommand(ModReactionCommands.REVERSAL, "Finta");

        //Items
        //Cards
        //Rings
        addItem(ModItems.abilityRing, "Anillo Diestro");
        addItem(ModItems.aquamarineRing, "Anillo de Aguamarina");
        addItem(ModItems.cosmicArts, "Arte Cósmica");
        addItem(ModItems.fullBloom, "Plenaflor");
        addItem(ModItems.fullBloomPlus, "Plenaflor+");
        addItem(ModItems.shadowArchive, "Códice Tenebroso");
        addItem(ModItems.shadowArchivePlus, "Códice Tenebroso+");
        addItem(ModItems.drawRing, "Anillo Magnético");
        addItem(ModItems.executiveRing, "Anillo Supremo");
        addItem(ModItems.starCharm, "Talismán Estelar");
        addItem(ModItems.luckyRing, "Anillo Afortunado");

        addItem(ModItems.fireBangle, "Brazal Piro");
        addItem(ModItems.blizzardArmlet, "Pulsera Hielo");
        addItem(ModItems.thunderTrinket, "Colgante Electro");
        addItem(ModItems.petiteRibbon, "Pequeña Insignia");
        addItem(ModItems.ribbon, "Insignia");
        addItem(ModItems.grandRibbon, "Insignia Ilustre");

        addItem(ModItems.abasChain, "Cadena de Abas");
        addItem(ModItems.acrisius, "Acrisius");
        addItem(ModItems.acrisiusPlus, "Acrisius+");
        addItem(ModItems.aegisChain, "Cadena de Aegis");
        addItem(ModItems.blizzaraArmlet, "Pulsera Hielo+");
        addItem(ModItems.blizzagaArmlet, "Pulsera Hielo++");
        addItem(ModItems.blizzagunArmlet, "Pulsera Hielo+++");
        addItem(ModItems.powerBand, "Banda de Poder");
        addItem(ModItems.busterBand, "Banda Inmune");
        addItem(ModItems.championBelt, "Cinto de Campeón");
        addItem(ModItems.chaosAnklet, "Cadena del Caos");
        addItem(ModItems.cosmicBelt, "Cinto Cósmico");
        addItem(ModItems.cosmicChain, "Cadena Cósmica");
        addItem(ModItems.darkAnklet, "Cadena Oscura");
        addItem(ModItems.divineBandanna, "Pañuelo Divino");
        addItem(ModItems.elvenBandanna, "Pañuelo de Duende");
        addItem(ModItems.firaBangle, "Brazal Piro+");
        addItem(ModItems.firagaBangle, "Brazal Piro++");
        addItem(ModItems.firagunBangle, "Brazal Piro+++");
        addItem(ModItems.protectBelt, "Cinto Protector");
        addItem(ModItems.gaiaBelt, "Cinto de Gaia");
        addItem(ModItems.midnightAnklet, "Cadena Nocturna");
        addItem(ModItems.shadowAnklet, "Cadena de Sombra");
        addItem(ModItems.shockCharm, "Dije Galvánico");
        addItem(ModItems.shockCharmPlus, "Dije Galvánico+");
        addItem(ModItems.thundaraTrinket, "Colgante Electro+");
        addItem(ModItems.thundagaTrinket, "Colgante Electro++");
        addItem(ModItems.thundagunTrinket, "Colgante Electro+++");

        addItem(ModItems.engineersRing, "Anillo Inventor");
        addItem(ModItems.techniciansRing , "Anillo Técnico");
        addItem(ModItems.skillRing , "Anillo Hábil");
        addItem(ModItems.skillfulRing , "Anillo Talentoso");
        addItem(ModItems.expertsRing , "Anillo de Experto");
        addItem(ModItems.mastersRing , "Anillo Maestro");
        addItem(ModItems.cosmicRing , "Anillo Cósmico");
        addItem(ModItems.sardonyxRing , "Anillo de ónice");
        addItem(ModItems.goldRing , "Anillo de Oro");
        addItem(ModItems.garnetRing , "Anillo Granate");
        addItem(ModItems.diamondRing , "Anillo de Diamante");
        addItem(ModItems.silverRing , "Anillo de Plata");
        addItem(ModItems.tourmalineRing , "Anillo de Turmalina");
        addItem(ModItems.platinumRing , "Anillo de Platino");
        addItem(ModItems.mythrilRing , "Anillo de Mitrilo");
        addItem(ModItems.orichalcumRing , "Anillo de Orichalcum");
        addItem(ModItems.medal , "Medalla");
        addItem(ModItems.soldierEarring , "Aro Guerrero");
        addItem(ModItems.mageEarring , "Aro de Mago");
        addItem(ModItems.moonAmulet , "Amuleto Lunar");
        addItem(ModItems.slayerEarring , "Aro Asesino");
        addItem(ModItems.fencerEarring , "Aro Espadachín");

        //Command menu items
        add("item.kingdomkeys.potion", "Poción");
        add("item.kingdomkeys.hi_potion", "Ultrapoción");
        add("item.kingdomkeys.mega_potion", "Omnipoción");
        add("item.kingdomkeys.ether", "Éter");
        add("item.kingdomkeys.hi_ether", "Ultraéter");
        add("item.kingdomkeys.mega_ether", "Omniéter");
        add("item.kingdomkeys.elixir", "Elixir");
        add("item.kingdomkeys.mega_lixir", "Omnielixir");
        add("item.kingdomkeys.drive_recovery", "Recarga de Fusión");
        add("item.kingdomkeys.hi_drive_recovery", "Recarga de Fusión+");
        add("item.kingdomkeys.refocuser", "Carga Tino");
        add("item.kingdomkeys.hi_refocuser", "Ultracarga Tino");
        add("item.kingdomkeys.panacea", "Panacea");
        add("item.kingdomkeys.apboost", "Impulso Hábil");
        add("item.kingdomkeys.powerboost", "Impulso de Vigor");
        add("item.kingdomkeys.magicboost", "Impulso Mágico");
        add("item.kingdomkeys.defenseboost", "Impulso Defensivo");

        add("potion.desc.panacea", "Elimina todos los efectos negativos");
        add("potion.desc.hp", "\u00A7aVT\u00A7r");
        add("potion.desc.mp", "\u00A79PM\u00A7r");
        add("potion.desc.hpmp", "\u00A7aVT\u00A7r y \u00A79PM\u00A7r");
        add("potion.desc.drive", "\u00A7eFusión\u00A7r");
        add("potion.desc.focus", "\u00A76Tino\u00A7r");
        add("potion.desc.beginning", "Restaurará %s%s de %s ");
        add("potion.desc.toall", "a todos los miembros del grupo en rango");
        add("potion.desc.toone", "al miembro del grupo elegido");
        add("potion.stat.line", "%s: +%s%s");
        add("potion.stat.panacea", "Cura todos los estados alterados");
        add("potion.stat.party", "A todo el grupo en rango");

        // Shotlocks
        addItem(ModItems.ragnarokShotlock, "Ragnarok");
        addItem(ModItems.darkVolleyShotlock, "Volea Umbría");
        addItem(ModItems.prismRainShotlock, "Chorro Irisado");
        addItem(ModItems.sonicShadowShotlock, "Sombra Sónica");
        addItem(ModItems.ultimaCannonShotlock, "Cañón Artema");
        addItem(ModItems.meteorShowerShotlock, "Lluvia Meteórica");
        addItem(ModItems.multivortexShotlock, "Multivórtice");
        addItem(ModItems.lightbloomShotlock, "Fogonazo");
        addItem(ModItems.flameSalvoShotlock, "Salva Ígnea");
        addItem(ModItems.absoluteZeroShotlock, "Cero Absoluto");
        addItem(ModItems.thunderstormShotlock, "Tronada");
        addItem(ModItems.chaosSnakeShotlock, "Súbito Caos");
        addItem(ModItems.bubbleBlasterShotlock, "Tiro Burbuja");
        addItem(ModItems.bioBarrageShotlock, "Biodescarga");
        addItem(ModItems.pulseBombShotlock, "Bomba de Pulso");
        addItem(ModItems.photonChargeShotlock, "Carga Fotónica");
        addItem(ModItems.lightningRayShotlock, "Rayo Célere");

        // Spell orbs
        addItem(ModItems.fireSpell, "Hechizo de Piro");
        addItem(ModItems.blizzardSpell, "Hechizo de Hielo");
        addItem(ModItems.waterSpell, "Hechizo de Aqua");
        addItem(ModItems.thunderSpell, "Hechizo de Electro");
        addItem(ModItems.cureSpell, "Hechizo de Cura");
        addItem(ModItems.aeroSpell, "Hechizo de Aero");
        addItem(ModItems.magnetSpell, "Hechizo de Magneto");
        addItem(ModItems.reflectSpell, "Hechizo de Reflejo");
        addItem(ModItems.gravitySpell, "Hechizo de Gravedad");
        addItem(ModItems.stopSpell, "Hechizo de Paro");

        addItem(ModItems.firaSpell, "Hechizo de Piro+");
        addItem(ModItems.blizzaraSpell, "Hechizo de Hielo+");
        addItem(ModItems.wateraSpell, "Hechizo de Aqua+");
        addItem(ModItems.thundaraSpell, "Hechizo de Electro+");
        addItem(ModItems.curaSpell, "Hechizo de Cura+");
        addItem(ModItems.aeroraSpell, "Hechizo de Aero+");
        addItem(ModItems.magneraSpell, "Hechizo de Magneto+");
        addItem(ModItems.refleraSpell, "Hechizo de Reflejo+");
        addItem(ModItems.graviraSpell, "Hechizo de Gravedad+");
        addItem(ModItems.stopraSpell, "Hechizo de Paro+");

        addItem(ModItems.firagaSpell, "Hechizo de Piro++");
        addItem(ModItems.blizzagaSpell, "Hechizo de Hielo++");
        addItem(ModItems.watergaSpell, "Hechizo de Aqua++");
        addItem(ModItems.thundagaSpell, "Hechizo de Electro++");
        addItem(ModItems.curagaSpell, "Hechizo de Cura++");
        addItem(ModItems.aerogaSpell, "Hechizo de Aero++");
        addItem(ModItems.aeroShieldSpell, "Hechizo de Escudo Aero");
        addItem(ModItems.aeroraShieldSpell, "Hechizo de Escudo Aero+");
        addItem(ModItems.aerogaShieldSpell, "Hechizo de Escudo Aero++");
        addItem(ModItems.magnegaSpell, "Hechizo de Magneto++");
        addItem(ModItems.reflegaSpell, "Hechizo de Reflejo++");
        addItem(ModItems.gravigaSpell, "Hechizo de Gravedad++");
        addItem(ModItems.stopgaSpell, "Hechizo de Paro++");

        addItem(ModItems.zeroGravitySpell, "Hechizo de Ingravidez");
        addItem(ModItems.zeroGraviraSpell, "Hechizo de Ingravidez+");
        addItem(ModItems.zeroGravigaSpell, "Hechizo de Ingravidez++");

        addItem(ModItems.darkFiragaSpell, "Hechizo de Nigro Piro++");
        addItem(ModItems.tripleFiragaSpell, "Hechizo de Triple Piro++");
        addItem(ModItems.crawlingFiragaSpell, "Hechizo de Tardo Piro++");
        addItem(ModItems.fissionFiragaSpell, "Hechizo de Lluvia Píro++");
        addItem(ModItems.firagaBurstSpell, "Hechizo de Descarga Ígnea");
        addItem(ModItems.fireBarrierSpell, "Hechizo de Barrera Piro");
        addItem(ModItems.firaBarrierSpell, "Hechizo de Barrera Piro+");
        addItem(ModItems.firagaBarrierSpell, "Hechizo de Barrera Piro++");
        addItem(ModItems.ragingStormSpell, "Hechizo de Tormenta Ígnea");
        addItem(ModItems.strikeRaidSpell, "Hechizo de Tiro Mortífero");
        addItem(ModItems.igniteSpell, "Hechizo de Ignición");

        addItem(ModItems.tripleBlizzagaSpell, "Hechizo de Triple Hielo++");
        addItem(ModItems.deepFreezeSpell, "Hechizo de Hipotermia");
        addItem(ModItems.glacierSpell, "Hechizo de Glaciar");
        addItem(ModItems.iceBarrageSpell, "Hechizo de Asalto Gélido");

        addItem(ModItems.thundagaShotSpell, "Hechizo de Tiro Electro++");
        addItem(ModItems.triplePlasmaSpell, "Hechizo de Triplasma");


        addItem(ModItems.blackoutSpell, "Hechizo de Apagón");
        addItem(ModItems.poisonSpell, "Hechizo de Toxis");


        addItem(ModItems.balloonSpell, "Hechizo de Globo");
        addItem(ModItems.balloonraSpell, "Hechizo de Globo+");
        addItem(ModItems.balloongaSpell, "Hechizo de Globo++");

        addItem(ModItems.sparkSpell, "Hechizo de Chispa");
        addItem(ModItems.sparkraSpell, "Hechizo de Chispa+");
        addItem(ModItems.sparkgaSpell, "Hechizo de Chispa++");

        addItem(ModItems.mineShieldSpell, "Hechizo de Escudo de Minas");
        addItem(ModItems.mineSquareSpell, "Hechizo de Cuadro de Minas");
        addItem(ModItems.mineSeekerSpell, "Hechizo de Mina Astuta");

        addItem(ModItems.warpSpell, "Hechizo de Exilio");
        addItem(ModItems.faithSpell, "Hechizo de Sanctus");
        addItem(ModItems.esunaSpell, "Hechizo de Esna");
        addItem(ModItems.confuseSpell, "Hechizo de Confu");
        addItem(ModItems.bindSpell, "Hechizo de Enlace");
        addItem(ModItems.miniSpell, "Hechizo de Minimalia");
        addItem(ModItems.slowSpell, "Hechizo de Freno");


        // Drive form orbs
        addItem(ModItems.valorOrb, "Orbe de Forma Valiente", "Orbe que contiene la Forma Valiente\nUna forma especializada en ataques físicos.");
        addItem(ModItems.wisdomOrb, "Orbe de Forma Sabia", "Orbe que contiene la Forma Sabia\nUna forma especializada en ataques mágicos.");
        addItem(ModItems.limitOrb, "Orbe de Forma Suma", "Orbe que contiene la Forma Suma\nUna forma especializada en ataques de Límite.");
        addItem(ModItems.masterOrb, "Orbe de Forma Maestra", "Orbe que contiene la Forma Maestra\nUna forma que domina tanto la Llave Espada como la magia.");
        addItem(ModItems.finalOrb, "Orbe de Forma Final", "Orbe que contiene la Forma Final\nUna forma que desata el verdadero poder de la Llave Espada.");

        // Other
        addItem(ModItems.recipe, "Receta");
        addItem(ModItems.recipeD, "Receta de clase D");
        addItem(ModItems.recipeC, "Receta de clase C");
        addItem(ModItems.recipeB, "Receta de clase B");
        addItem(ModItems.recipeA, "Receta de clase A");
        addItem(ModItems.recipeS, "Receta de clase S");
        addItem(ModItems.recipeSS, "Receta de clase SS");
        addItem(ModItems.recipeSSS, "Receta de clase SSS");
        addItem(ModItems.iceCream, "Helado de Sal Marina");
        addItem(ModItems.winnerStick, "Palito de ganador");
        addItem(ModItems.synthesisBag, "Bolsa de Síntesis");
        addItem(ModItems.magicsBag, "Bolsa de Hechizos");
        addItem(ModItems.shotlocksBag, "Bolsa de Tiros Certeros");
        addItem(ModItems.cardsBag, "Bolsa de Cartas");
        addItem(ModItems.keychainsBag, "Bolsa de Llaveros");
        addItem(ModItems.consumablesBag, "Bolsa de Consumibles");
        addItem(ModItems.proofOfHeart, "Prueba de Corazón");

        //Marcas de corona: un solo objeto, con el nombre de la corona que va a otorgar
        addItem(ModItems.proofOfPeace, "Marca de la Serenidad");
        addItem(ModItems.proofOfNonexistence, "Marca del Incorpóreo");
        addItem(ModItems.proofOfConnection, "Marca del Nexo");
        add("gui.crownproof.desc", "Úsalo para desbloquear tu siguiente corona");
        add("gui.crownproof.desc2", "Elige qué corona llevar en la configuración del menú");
        add("gui.crownproof.unlocked", "Has desbloqueado la corona de %s");
        add("gui.crownproof.allunlocked", "Ya tienes todas las coronas");
        add("kingdomkeys.crown.none", "Ninguna");
        add("kingdomkeys.crown.bronze", "Bronce");
        add("kingdomkeys.crown.silver", "Plata");
        add("kingdomkeys.crown.gold", "Oro");
        add("kingdomkeys.crown.red", "Rojo");
        add("kingdomkeys.crown.contributor", "Colaborador");
        add("kingdomkeys.crown.addon", "Addon");
        add("kingdomkeys.crown.green", "Verde");
        add("kingdomkeys.crown.builder", "Constructor");
        add("kingdomkeys.gui.config.crown_variant", "Corona: %s");
        addItem(ModItems.wayfinder, "Siemprejuntos");
        addItem(ModItems.trainingDummy, "Espantapájaros de entrenamiento");


        //Patchouli
        add("patchouli.kingdomkeys.journal.name", "Diario de Pepito");
        add("patchouli.kingdomkeys.journal.desc", "Dar las gracias a Naminé.");
        add("patchouli.kingdomkeys.journal.hello", "Bienvenido, portador de la Llave Espada, al mod de $(thing)Kingdom Keys$().$(p)En este libro, encontrarás toda la información que necesitas para comenzar, así como consejos útiles.");

        //Music discs
        add("disc.duration.desc", "Duración");
        add("disc.composedby", "Compuesta por");
        addMusicDisc(ModItems.disc_Birth_by_Sleep_A_Link_to_the_Future, "Birth by Sleep -A Link to the Future-", "Yoko Shimomura & Kaoru Wada");
        addMusicDisc(ModItems.disc_Dream_Drop_Distance_The_Next_Awakening, "Dream Drop Distance -The Next Awakening-", "Yoko Shimomura & Kaoru Wada");
        addMusicDisc(ModItems.disc_Hikari_KINGDOM_Instrumental_Version, "Hikari -KINGDOM Instrumental Version-", "Utada Hikaru & arreglo por Kaoru Wada");
        addMusicDisc(ModItems.disc_L_Oscurita_Dell_Ignoto, "L'Oscurita Dell'Ignoto", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Musique_pour_la_tristesse_de_Xion, "Musique pour la tristesse de Xion", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_No_More_Bugs_Bug_Version, "No More Bugs!! -Bug Version-", "Yoko Shimomura & Hirosato Noda");
        addMusicDisc(ModItems.disc_Organization_XIII, "Organization XIII", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Dearly_Beloved_UX, "Dearly Beloved -Union \u03c7 Credits Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Passion_Instrumental, "Passion -Kingdom Orchestra Instrumental Version-", "Yoko Shimomura & arreglo por Kaoru Wada");
        addMusicDisc(ModItems.disc_Rage_Awakened, "Rage Awakened", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_The_Other_Promise, "The Other Promise", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Struggle_Luxord, "13th Struggle -Luxord-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Dilemma_Saix, "13th Dilemma -Saix-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_13th_Reflection, "13th Reflection", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Another_Side_Battle_Ver, "Another Side -Battle Ver-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Cavern_Of_Remembrance_Days, "Cavern of Remembrance -Days Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Forgotten_Challenge_Recoded, "Forgotten Challenge -Re:Coded Version-", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Anger_Unchained, "Anger Unchained", "Takeharu Ishimoto");
        addMusicDisc(ModItems.disc_Hunter_Of_The_Dark, "Hunter of the Dark", "Yoko Shimomura");
        addMusicDisc(ModItems.disc_Destati, "Destati", "Yoko Shimomura");

        //Armour
        add("gui.summonarmor.notenoughspace", "No tienes suficiente espacio en el inventario");

        addItem(ModItems.apprentice_Chestplate, "Túnica de aprendiz");
        addItem(ModItems.apprentice_Leggings, "Pantalones de aprendiz");
        addItem(ModItems.apprentice_Boots, "Botas de aprendiz");
        add("block.kingdomkeys.apprentice_cloth_station", "Mesa de Ropajes");
        add("gui.kingdomkeys.apprentice.primary", "Primario");
        add("gui.kingdomkeys.apprentice.secondary", "Secundario");
        add("tooltip.kingdomkeys.apprentice.design", "Diseño %s");
        add("tooltip.kingdomkeys.apprentice.primary_color", "Primario");
        add("tooltip.kingdomkeys.apprentice.secondary_color", "Secundario");
        add("tooltip.kingdomkeys.apprentice.undyed", "Sin teñir - puedes darle color en una %s");

        addItem(ModItems.organizationRobe_Helmet, "Capucha de la Organización");
        addItem(ModItems.organizationRobe_Chestplate, "Abrigo de la Organización");
        addItem(ModItems.organizationRobe_Leggings, "Pantalones de la Organización");
        addItem(ModItems.organizationRobe_Boots, "Botas de la Organización");

        addItem(ModItems.terra_Helmet, "Casco de Terra");
        addItem(ModItems.terra_Chestplate, "Pechera de Terra");
        addItem(ModItems.terra_Leggings, "Grebas de Terra");
        addItem(ModItems.terra_Boots, "Botas de Terra");
        addItem(ModItems.terra_Shoulder, "Hombrera de Terra");

        addItem(ModItems.aqua_Helmet, "Casco de Aqua");
        addItem(ModItems.aqua_Chestplate, "Pechera de Aqua");
        addItem(ModItems.aqua_Leggings, "Grebas de Aqua");
        addItem(ModItems.aqua_Boots, "Botas de Aqua");
        addItem(ModItems.aqua_Shoulder, "Hombrera de Aqua");

        addItem(ModItems.ventus_Helmet, "Casco de Ventus");
        addItem(ModItems.ventus_Chestplate, "Pechera de Ventus");
        addItem(ModItems.ventus_Leggings, "Grebas de Ventus");
        addItem(ModItems.ventus_Boots, "Botas de Ventus");
        addItem(ModItems.ventus_Shoulder, "Hombrera de Ventus");

        addItem(ModItems.nightmareVentus_Helmet, "Casco de Nightmare Ventus");
        addItem(ModItems.nightmareVentus_Chestplate, "Pechera de Nightmare Ventus");
        addItem(ModItems.nightmareVentus_Leggings, "Grebas de Nightmare Ventus");
        addItem(ModItems.nightmareVentus_Boots, "Botas de Nightmare Ventus");
        addItem(ModItems.nightmareVentus_Shoulder, "Hombrera de Nightmare Ventus");

        addItem(ModItems.eraqus_Helmet, "Casco de Eraqus");
        addItem(ModItems.eraqus_Chestplate, "Pechera de Eraqus");
        addItem(ModItems.eraqus_Leggings, "Grebas de Eraqus");
        addItem(ModItems.eraqus_Boots, "Botas de Eraqus");
        addItem(ModItems.eraqus_Shoulder, "Hombrera de Eraqus");

        addItem(ModItems.xehanort_Helmet, "Casco de Xehanort");
        addItem(ModItems.xehanort_Chestplate, "Pechera de Xehanort");
        addItem(ModItems.xehanort_Leggings, "Grebas de Xehanort");
        addItem(ModItems.xehanort_Boots, "Botas de Xehanort");
        addItem(ModItems.xehanort_Shoulder, "Hombrera de Xehanort");

        addItem(ModItems.ux_Helmet, "Casco de Armadura UX");
        addItem(ModItems.ux_Chestplate, "Pechera de Armadura UX");
        addItem(ModItems.ux_Leggings, "Grebas de Armadura UX");
        addItem(ModItems.ux_Boots, "Botas de Armadura UX");
        addItem(ModItems.ux_Shoulder, "Hombrera de Armadura UX");

        addItem(ModItems.vanitas_Helmet, "Casco de Vanitas");
        addItem(ModItems.vanitas_Chestplate, "Pechera de Vanitas");
        addItem(ModItems.vanitas_Leggings, "Grebas de Vanitas");
        addItem(ModItems.vanitas_Boots, "Botas de Vanitas");

        addItem(ModItems.vanitas_Remnant_Helmet, "Casco de Vanitas Reminiscente");
        addItem(ModItems.vanitas_Remnant_Chestplate, "Pechera de Vanitas Reminiscente");
        addItem(ModItems.vanitas_Remnant_Leggings, "Grebas de Vanitas Reminiscente");
        addItem(ModItems.vanitas_Remnant_Boots, "Botas de Vanitas Reminiscente");

        addItem(ModItems.antiCoat_Helmet, "Capucha de AntiCoat");
        addItem(ModItems.antiCoat_Chestplate, "Abrigo de AntiCoat");
        addItem(ModItems.antiCoat_Leggings, "Pantalones de AntiCoat");
        addItem(ModItems.antiCoat_Boots, "Botas de AntiCoat");

        addItem(ModItems.xemnas_Helmet, "Capucha de Xemnas");
        addItem(ModItems.xemnas_Chestplate, "Abrigo de Xemnas");
        addItem(ModItems.xemnas_Leggings, "Pantalones de Xemnas");
        addItem(ModItems.xemnas_Boots, "Botas de Xemnas");

        addItem(ModItems.dark_Riku_Chestplate, "Pechera de Riku Oscuro");
        addItem(ModItems.dark_Riku_Leggings, "Grebas de Riku Oscuro");
        addItem(ModItems.dark_Riku_Boots, "Botas de Riku Oscuro");

        addItem(ModItems.aced_Helmet, "Capucha de Aced");
        addItem(ModItems.aced_Chestplate, "Abrigo de Aced");
        addItem(ModItems.aced_Leggings, "Pantalones de Aced");
        addItem(ModItems.aced_Boots, "Botas de Aced");

        addItem(ModItems.ava_Helmet, "Capucha de Ava");
        addItem(ModItems.ava_Chestplate, "Abrigo de Ava");
        addItem(ModItems.ava_Leggings, "Pantalones de Ava");
        addItem(ModItems.ava_Boots, "Botas de Ava");

        addItem(ModItems.gula_Helmet, "Capucha de Gula");
        addItem(ModItems.gula_Chestplate, "Abrigo de Gula");
        addItem(ModItems.gula_Leggings, "Pantalones de Gula");
        addItem(ModItems.gula_Boots, "Botas de Gula");

        addItem(ModItems.invi_Helmet, "Capucha de Invi");
        addItem(ModItems.invi_Chestplate, "Abrigo de Invi");
        addItem(ModItems.invi_Leggings, "Pantalones de Invi");
        addItem(ModItems.invi_Boots, "Botas de Invi");

        addItem(ModItems.ira_Helmet, "Capucha de Ira");
        addItem(ModItems.ira_Chestplate, "Abrigo de Ira");
        addItem(ModItems.ira_Leggings, "Pantalones de Ira");
        addItem(ModItems.ira_Boots, "Botas de Ira");

        //Cards
        add("item.mapcard.prefix", "(%s) %s");
        addItem(ModItems.tranquilDarkness, "Oscuridad Tenue", "Una sala donde solo aparecen unos pocos Sincorazón.");
        addItem(ModItems.teemingDarkness, "Oscuridad Total", "Una sala donde aparecen muchos Sincorazón. Los enemigos suelen soltar cartas de enemigo en esta sala.");
        addItem(ModItems.feebleDarkness, "Oscuridad Lánguida", "Una sala donde aparecen Sincorazón con cartas débiles.");
        addItem(ModItems.almightyDarkness, "Noche Cerrada", "Una sala donde aparecen Sincorazón con cartas poderosas. Los enemigos suelen soltar cartas de enemigo en esta sala.");
        addItem(ModItems.sleepingDarkness, "Oscuridad Latente", "Una sala donde los Sincorazón están adormilados y son fáciles de emboscar.");
        addItem(ModItems.loomingDarkness, "Tinieblas", "Una sala donde los Sincorazón atacan sin descanso. Los enemigos suelen soltar cartas de enemigo en esta sala.");
        addItem(ModItems.bottomlessDarkness, "Oscuridad Insondable", "Una sala totalmente a oscuras donde aparecen muchos Sincorazón.");
        addItem(ModItems.whiteRoom, "Sala Blanca", "Una sala donde solo aparecen Setas Blancas. ¿Qué pasará al derrotarlas?");
        addItem(ModItems.blackRoom, "Sala Negra", "Una sala donde solo aparecen Hongos Negros. ¿Qué pasará al derrotarlos?");
        addItem(ModItems.rouletteRoom, "Sala de la Ruleta", "Una sala donde la victoria suele conceder Bonificaciones de Ruleta.");

        addItem(ModItems.martialWaking, "Aula Marcial", "Una sala donde los ataques son más eficaces.");
        addItem(ModItems.sorcerousWaking, "Aula de Magia", "Una sala donde los hechizos son más eficaces.");
        addItem(ModItems.alchemicWaking, "Aula Alquímica", "Una sala donde los objetos son más eficaces.");
        addItem(ModItems.stagnantSpace, "Ralentí", "Una sala donde los Sincorazón se mueven despacio.");
        addItem(ModItems.weightlessSpace, "Espacio Liviano", "Una sala donde la gravedad es más débil.");

        addItem(ModItems.calmBounty, "Botín Fácil", "Una sala con un tesoro.");
        addItem(ModItems.guardedTrove, "Tesoro Custodiado", "Una sala donde el tesoro está custodiado por Sincorazón.");
        addItem(ModItems.falseBounty, "Falso Botín", "Una sala donde solo uno de los cofres es real. Abrir un cofre falso desata un combate contra Sincorazón.");
        addItem(ModItems.momentsReprieve, "Alivio Fugaz", "Una sala donde puedes guardar tu progreso. Sin Sincorazón.");
        addItem(ModItems.minglingWorlds, "Multiverso", "Una sala donde puede pasar cualquier cosa.");
        addItem(ModItems.moogleRoom, "Casa Moguri", "Una sala donde puedes intercambiar cartas en la tienda Moguri.");
        addItem(ModItems.prosperousRepository, "Repositorio Próspero", "Una sala con minerales.");
        addItem(ModItems.treacherousRepository, "Repositorio Traicionero", "Una sala donde los minerales están custodiados por Sincorazón.");
        addItem(ModItems.reposefulGrove, "Arboleda Serena", "Una sala donde aparecen criaturas pacíficas.");

        addItem(ModItems.keyOfBeginnings, "Llave Prístina", "Una sala donde se desarrollan historias jamás contadas.");
        addItem(ModItems.keyOfGuidance, "Llave Guía", "Una sala donde se desarrollan historias jamás contadas.");
        addItem(ModItems.keyToTruth, "Llave a la Verdad", "Una sala donde se desarrollan historias jamás contadas.");
        addItem(ModItems.keyToRewards, "Llave Recompensa", "Da acceso a una sala secreta con cartas y trucos raros.");

        addItem(ModItems.redCardPack, "Pack de cartas rojas", "Un pack de 5 cartas de mapa rojas; ábrelo para descubrirlas.");
        addItem(ModItems.greenCardPack, "Pack de cartas verdes", "Un pack de 5 cartas de mapa verdes; ábrelo para descubrirlas.");
        addItem(ModItems.blueCardPack, "Pack de cartas azules", "Un pack de 5 cartas de mapa azules; ábrelo para descubrirlas.");
        addItem(ModItems.randomCardPack, "Pack de cartas aleatorias", "Un pack de 5 cartas de mapa de cualquier color; ábrelo para descubrirlas.");
        addItem(ModItems.rouletteBonus, "Bonificación de Ruleta", "Otorga una carta de mapa aleatoria mediante una ruleta.");

        addItem(ModItems.emptyCard,"Carta Vacía");
        addItem(ModItems.plainsCard,"Carta de Llanuras");
        addItem(ModItems.theNetherCard,"Carta del Nether");
        addItem(ModItems.theEndCard,"Carta del Fín");
        addItem(ModItems.castleOblivionCard,"Carta del Castillo del Olvido");
        addItem(ModItems.oceanCard,"Carta del Océano");
        addItem(ModItems.desertCard,"Carta del Desierto");
        addItem(ModItems.snowyCard,"Carta de Nieve");
        addItem(ModItems.badlandsCard,"Carta de Tierras Baldías");
        addItem(ModItems.swampCard,"Carta de Pantano");
        addItem(ModItems.caveCard,"Carta de Cueva");
        addItem(ModItems.mushroomFieldsCard,"Carta de Campo de Champiñones");
        addItem(ModItems.forestCard,"Carta de Bosque");
        addItem(ModItems.jungleCard,"Carta de Jungla");

        addItem(ModItems.plainsMemory,"Evocación de Llanuras");
        addItem(ModItems.desertMemory,"Evocación de Desierto");


        //Synthesis materials
        addItem(ModItems.blazing_shard, "Guijarro ígneo");
        addItem(ModItems.blazing_stone, "Roca ígnea");
        addItem(ModItems.blazing_gem, "Gema ígnea");
        addItem(ModItems.blazing_crystal, "Cristal ígneo");

        addItem(ModItems.soothing_shard, "Guijarro Vital");
        addItem(ModItems.soothing_stone, "Roca Vital");
        addItem(ModItems.soothing_gem, "Gema Vital");
        addItem(ModItems.soothing_crystal, "Cristal Vital");

        addItem(ModItems.writhing_shard, "Guijarro Tortuoso");
        addItem(ModItems.writhing_stone, "Roca Tortuosa");
        addItem(ModItems.writhing_gem, "Gema Tortuosa");
        addItem(ModItems.writhing_crystal, "Cristal Tortuoso");

        addItem(ModItems.betwixt_shard, "Guijarro Neutro");
        addItem(ModItems.betwixt_stone, "Roca Neutra");
        addItem(ModItems.betwixt_gem, "Gema Neutra");
        addItem(ModItems.betwixt_crystal, "Cristal Neutro");

        addItem(ModItems.wellspring_shard, "Guijarro de Poder");
        addItem(ModItems.wellspring_stone, "Roca de Poder");
        addItem(ModItems.wellspring_gem, "Gema de Poder");
        addItem(ModItems.wellspring_crystal, "Cristal de Poder");

        addItem(ModItems.frost_shard, "Guijarro Frío");
        addItem(ModItems.frost_stone, "Roca Fría");
        addItem(ModItems.frost_gem, "Gema Fría");
        addItem(ModItems.frost_crystal, "Cristal Frío");

        addItem(ModItems.lightning_shard, "Guijarro Luminoso");
        addItem(ModItems.lightning_stone, "Roca Luminosa");
        addItem(ModItems.lightning_gem, "Gema Luminosa");
        addItem(ModItems.lightning_crystal, "Cristal Luminoso");

        addItem(ModItems.lucid_shard, "Guijarro Claro");
        addItem(ModItems.lucid_stone, "Roca Clara");
        addItem(ModItems.lucid_gem, "Gema Clara");
        addItem(ModItems.lucid_crystal, "Cristal Claro");

        addItem(ModItems.hungry_shard, "Guijarro Voraz");
        addItem(ModItems.hungry_stone, "Roca Voraz");
        addItem(ModItems.hungry_gem, "Gema Voraz");
        addItem(ModItems.hungry_crystal, "Cristal Voraz");

        addItem(ModItems.twilight_shard, "Guijarro Crepuscular");
        addItem(ModItems.twilight_stone, "Roca Crepuscular");
        addItem(ModItems.twilight_gem, "Gema Crepuscular");
        addItem(ModItems.twilight_crystal, "Cristal Crepuscular");

        addItem(ModItems.mythril_shard, "Guijarro de Mitrilo");
        addItem(ModItems.mythril_stone, "Roca de Mitrilo");
        addItem(ModItems.mythril_gem, "Gema de Mitrilo");
        addItem(ModItems.mythril_crystal, "Cristal de Mitrilo");

        addItem(ModItems.tranquility_shard, "Guijarro Sosegado");
        addItem(ModItems.tranquility_stone, "Roca Sosegada");
        addItem(ModItems.tranquility_gem, "Gema Sosegada");
        addItem(ModItems.tranquility_crystal, "Cristal Sosegado");

        addItem(ModItems.sinister_shard, "Guijarro Siniestro");
        addItem(ModItems.sinister_stone, "Roca Siniestra");
        addItem(ModItems.sinister_gem, "Gema Siniestra");
        addItem(ModItems.sinister_crystal, "Cristal Siniestro");

        addItem(ModItems.stormy_shard, "Guijarro Recio");
        addItem(ModItems.stormy_stone, "Roca Recia");
        addItem(ModItems.stormy_gem, "Gema Recia");
        addItem(ModItems.stormy_crystal, "Cristal Recio");

        addItem(ModItems.remembrance_shard, "Guijarro Evocador");
        addItem(ModItems.remembrance_stone, "Roca Evocadora");
        addItem(ModItems.remembrance_gem, "Gema Evocadora");
        addItem(ModItems.remembrance_crystal, "Cristal Evocador");

        addItem(ModItems.pulsing_shard, "Guijarro de Fuerza");
        addItem(ModItems.pulsing_stone, "Roca de Fuerza");
        addItem(ModItems.pulsing_gem, "Gema de Fuerza");
        addItem(ModItems.pulsing_crystal, "Cristal de Fuerza");

        addItem(ModItems.orichalcum, "Orichalcum");
        addItem(ModItems.orichalcumplus, "Orichalcum+");
        addItem(ModItems.lost_illusion, "Ilusión Extraviada");
        addItem(ModItems.manifest_illusion, "Ilusión Materializada");

        addItem(ModItems.fluorite, "Fluorita");
        addItem(ModItems.damascus, "Damasco");
        addItem(ModItems.adamantite, "Adamantita");
        addItem(ModItems.electrum, "Electrum");
        addItem(ModItems.evanescent_crystal, "Cristal Evanescente");
        addItem(ModItems.illusory_crystal, "Cristal Ilusorio");

        addItem(ModItems.gummiMeteorFragment, "Fragmento de Gummi");
        addItem(ModItems.memoryFromAnotherSelf, "Recuerdo de otro yo");
        addItem(ModItems.gummiShipBlueprint, "Planos de Gummi");
        addItem(ModItems.gummiShipBlueprintCreative, "Planos de Gummi (Creativo)");
        addItem(ModItems.gummiPhone, "Gumífono");
        addItem(ModItems.gummiCostLimitChip, "Chip de mejora de límite de coste");
        add("kingdomkeys.gummi.com_chip.desc","Ponlo en un Hangar Gummi para subir su límite de coste. Cada nivel de hangar admite uno más");

        //Keyblades
        addItem(ModItems.abaddonPlasma, "Plasma de Abadón");
        addItem(ModItems.abyssalTide, "Marea Abisal");
        addItem(ModItems.acedsKeyblade, "Llave Espada de Aced");
        addItem(ModItems.adventRed, "Rojo Reencuentro");
        addItem(ModItems.allForOne, "Todos para Uno");
        addItem(ModItems.astralBlast, "Explosión Astral");
        addItem(ModItems.aubade, "Alborada");
        addItem(ModItems.avasKeyblade, "Llave Espada de Ava");
        addItem(ModItems.bondOfFlame, "Lazo de Llamas");
        addItem(ModItems.bondOfTheBlaze, "Vínculo Incandescente");
        addItem(ModItems.braveheart, "Corazón Valiente");
        addItem(ModItems.brightcrest, "Fulgor Impasible");
        addItem(ModItems.chaosRipper, "Caótica");
        addItem(ModItems.circleOfLife, "Círculo de la Vida");
        addItem(ModItems.classicTone, "Tono Clásico");
        addItem(ModItems.counterpoint, "Contrapunto");
        addItem(ModItems.crabclaw, "Joya del Mar");
        addItem(ModItems.crownOfGuilt, "Corona Culpable");
        addItem(ModItems.crystalSnow, "Nieve Cristalina");
        addItem(ModItems.darkerThanDark, "Oscuridad Total");
        addItem(ModItems.darkgnaw, "Mella Sombría");
        addItem(ModItems.dawnTillDusk, "Del Alba al Ocaso");
        addItem(ModItems.deadOfNight, "Oscuridad de la noche");
        addItem(ModItems.decisivePumpkin, "Calabaza Decisiva");
        addItem(ModItems.destinysEmbrace, "Abrazo del Destino");
        addItem(ModItems.diamondDust, "Polvo de Diamante");
        addItem(ModItems.divewing, "Inmersia");
        addItem(ModItems.divineRose, "La Rosa");
        addItem(ModItems.dualDisc, "Bidiscal");
        addItem(ModItems.earthshaker, "Teluria");
        addItem(ModItems.elementalEncoder, "Codificador Elemental");
        addItem(ModItems.endOfPain, "Quitapenas");
        addItem(ModItems.endsOfTheEarth, "Postrimería");
        addItem(ModItems.everAfter, "Para Siempre");
        addItem(ModItems.fairyHarp, "Arpa de Hada");
        addItem(ModItems.fairyStars, "Lucero Feérico");
        addItem(ModItems.fatalCrest, "Emblema Fatal");
        addItem(ModItems.favoriteDeputy, "Ayudante del Sheriff");
        addItem(ModItems.fenrir, "Fenrir");
        addItem(ModItems.ferrisGear, "Noria Vivaz");
        addItem(ModItems.followTheWind, "Sigue al Viento");
        addItem(ModItems.frolicFlame, "Llama Crepitante");
        addItem(ModItems.glimpseOfDarkness, "Atsibo Oscuro");
        addItem(ModItems.grandChef, "Gran Chef");
        addItem(ModItems.guardianBell, "Tañido Guardián");
        addItem(ModItems.guardianSoul, "Guardian del Alma");
        addItem(ModItems.gulasKeyblade, "Llave espada de Gula");
        addItem(ModItems.gullWing, "Ala de Gaviota");
        addItem(ModItems.happyGear, "La Clave de la Risa");
        addItem(ModItems.herosCrest, "Emblema de Héroe");
        addItem(ModItems.herosOrigin, "El Origen del Héroe");
        addItem(ModItems.hiddenDragon, "Dragón Oculto");
        addItem(ModItems.hunnySpout, "Dulce Miel");
        addItem(ModItems.hyperdrive, "Hiperpropulsor");
        addItem(ModItems.incompleteKiblade, "Llave Espada \u03c7 Incompleta");
        addItem(ModItems.invisKeyblade, "Llave Espada de Invi");
        addItem(ModItems.irasKeyblade, "Llave Espada de Ira");
        addItem(ModItems.jungleKing, "Artesana");
        addItem(ModItems.keybladeOfPeoplesHearts, "Llave Espada del Corazón");
        addItem(ModItems.kiblade, "Llave Espada \u03c7");
        addItem(ModItems.kingdomKey, "Cadena del Reino");
        addItem(ModItems.kingdomKeyD, "Cadena del Reino D");
        addItem(ModItems.kingdomKeyN, "Cadena del Reino Pesadilla");
        addItem(ModItems.knockoutPunch, "Nocaut");
        addItem(ModItems.ladyLuck, "Último Recurso");
        addItem(ModItems.leviathan, "Leviatán");
        addItem(ModItems.lionheart, "Lionheart");
        addItem(ModItems.longNight, "Larga Noche");
        addItem(ModItems.lostMemory, "Evocación");
        addItem(ModItems.lunarEclipse, "Eclipse Lunar");
        addItem(ModItems.markOfAHero, "Galón de Héroe");
        addItem(ModItems.mastersDefender, "Salva del Maestro");
        addItem(ModItems.maverickFlare, "Destelleante");
        addItem(ModItems.metalChocobo, "Acero Chocobo");
        addItem(ModItems.midnightBlue, "Azul Medianoche");
        addItem(ModItems.midnightRoar, "Rugido Nocturno");
        addItem(ModItems.mirageSplit, "Espejismo Dividido");
        addItem(ModItems.missingAche, "Dolor Pasado");
        addItem(ModItems.monochrome, "Monocromo");
        addItem(ModItems.moogleOGlory, "Moguri de la Gloria");
        addItem(ModItems.mysteriousAbyss, "Abismo Misterioso");
        addItem(ModItems.nanoGear, "Nanoarma");
        addItem(ModItems.nightmaresEnd, "Fin de Pesadilla");
        addItem(ModItems.nightmaresEndAndMirageSplit, "Llave Espada Combinada");
        addItem(ModItems.noName, "La Atisbadora");
        addItem(ModItems.noNameBBS, "Innómita");
        addItem(ModItems.oathkeeper, "Prometida");
        addItem(ModItems.oblivion, "Recuerdos Lejanos");
        addItem(ModItems.oceansRage, "Ira Abisal");
        addItem(ModItems.olympia, "Heroica");
        addItem(ModItems.omegaWeapon, "Arma Omega");
        addItem(ModItems.ominousBlight, "Plaga Omniosa");
        addItem(ModItems.oneWingedAngel, "Ángel Unialado");
        addItem(ModItems.painOfSolitude, "Dolor de Soledad");
        addItem(ModItems.phantomGreen, "Verde Fantasma");
        addItem(ModItems.photonDebugger, "Depurador Fotónico");
        addItem(ModItems.pixiePetal, "Pétalo de Hada");
        addItem(ModItems.pumpkinhead, "Calabaza Macabra");
        addItem(ModItems.rainfell, "Aguacero");
        addItem(ModItems.rejectionOfFate, "Negar del Destino");
        addItem(ModItems.royalRadiance, "Corona Eterna");
        addItem(ModItems.rumblingRose, "Rosa del Estruendo");
        addItem(ModItems.shootingStar, "Estrella fugaz");
        addItem(ModItems.signOfInnocence, "Signo de Pureza");
        addItem(ModItems.silentDirge, "Encecha Muda");
        addItem(ModItems.skullNoise, "Retumbadora");
        addItem(ModItems.sleepingLion, "León Durmiente");
        addItem(ModItems.soulEater, "Devora Almas");
        addItem(ModItems.spellbinder, "Examinadora");
        addItem(ModItems.starCluster, "Cúmulo Estelar");
        addItem(ModItems.starSeeker, "Explorador Estelar");
        addItem(ModItems.starlight, "Luz Estelar");
        addItem(ModItems.stormfall, "Argavieso");
        addItem(ModItems.strokeOfMidnight, "Último Tañido");
        addItem(ModItems.sweetDreams, "Dulcesueños");
        addItem(ModItems.sweetMemories, "Dulces Recuerdos");
        addItem(ModItems.sweetstack, "Dulce Sorpresa");
        addItem(ModItems.threeWishes, "Tres Deseos");
        addItem(ModItems.totalEclipse, "Eclipse Total");
        addItem(ModItems.treasureTrove, "Tesoro Oculto");
        addItem(ModItems.trueLightsFlight, "Vuelo a la Luz");
        addItem(ModItems.twilightBlaze, "Llamarada Ocaso");
        addItem(ModItems.twoBecomeOne, "Dos Serán Uno");
        addItem(ModItems.ultimaWeaponBBS, "Arma Artema (BBS)");
        addItem(ModItems.ultimaWeaponDDD, "Arma Artema (DDD)");
        addItem(ModItems.ultimaWeaponKH1, "Arma Artema (KH1)");
        addItem(ModItems.ultimaWeaponKH2, "Arma Artema (KH2)");
        addItem(ModItems.ultimaWeaponKH3, "Arma Artema (KH3)");
        addItem(ModItems.umbrella, "Paraguas");
        addItem(ModItems.unbound, "Ilímite");
        addItem(ModItems.victoryLine, "Línea de Meta");
        addItem(ModItems.voidGear, "Quid Vacuo");
        addItem(ModItems.voidGearRemnant, "Quid Vacuo Reminiscente");
        addItem(ModItems.waytotheDawn, "Camino al Alba");
        addItem(ModItems.waywardWind, "Brisa Descarada");
        addItem(ModItems.wheelOfFate, "Timón del Destino");
        addItem(ModItems.winnersProof, "Prueba Triunfal");
        addItem(ModItems.wishingLamp, "Lámpara Mágica");
        addItem(ModItems.wishingStar, "Estrella Fugaz");
        addItem(ModItems.woodenKeyblade, "Llave Espada de Madera");
        addItem(ModItems.woodenStick, "Palo de Madera");
        addItem(ModItems.youngXehanortsKeyblade, "Llave Espada de Joven Xehanort");
        addItem(ModItems.zeroOne, "Cero y Uno");
        addItem(ModItems.dreamSword, "Espada de Ensueño");
        addItem(ModItems.dreamStaff, "Bastón de Ensueño");
        addItem(ModItems.dreamShield, "Escudo de Ensueño");
        addItem(ModItems.struggleSword, "Bate de Struggle");
        addItem(ModItems.struggleWand, "Varita de Struggle");
        addItem(ModItems.struggleHammer, "Martillo de Struggle");
        addItem(ModItems.k111, "K111");
        addItem(ModItems.retribution, "Retribución");

        //Keychains
        addItem(ModItems.abaddonPlasmaChain, "Llavero de Plasma de Abadón");
        addItem(ModItems.abyssalTideChain, "Llavero de Marea Abisal");
        addItem(ModItems.acedsKeybladeChain, "Llavero de Llave Espada de Aced");
        addItem(ModItems.adventRedChain, "Llavero de Rojo Reencuentro");
        addItem(ModItems.allForOneChain, "Llavero de Todos para Uno");
        addItem(ModItems.astralBlastChain, "Llavero de Explosión Astral");
        addItem(ModItems.aubadeChain, "Llavero de Alborada");
        addItem(ModItems.avasKeybladeChain, "Llavero de Llave Espada de Ava");
        addItem(ModItems.bondOfFlameChain, "Llavero de Lazo de Llamas");
        addItem(ModItems.bondOfTheBlazeChain, "Llavero de Vínculo Incandescente");
        addItem(ModItems.braveheartChain, "Llavero de Corazón Valiente");
        addItem(ModItems.brightcrestChain, "Llavero de Fulgor Impasible");
        addItem(ModItems.chaosRipperChain, "Llavero de Caótica");
        addItem(ModItems.circleOfLifeChain, "Llavero de Círculo de la Vida");
        addItem(ModItems.classicToneChain, "Llavero de Tono Clásico");
        addItem(ModItems.counterpointChain, "Llavero de Contrapunto");
        addItem(ModItems.crabclawChain, "Llavero de Joya del Mar");
        addItem(ModItems.crownOfGuiltChain, "Llavero de Corona Culpable");
        addItem(ModItems.crystalSnowChain, "Llavero de Nieve Cristalina");
        addItem(ModItems.darkerThanDarkChain, "Llavero de Oscuridad Total");
        addItem(ModItems.darkgnawChain, "Llavero de Mella Sombría");
        addItem(ModItems.dawnTillDuskChain, "Llavero de Del Alba al Ocaso");
        addItem(ModItems.deadOfNightChain, "Llavero de Oscuridad de la noche");
        addItem(ModItems.decisivePumpkinChain, "Llavero de Calabaza Decisiva");
        addItem(ModItems.destinysEmbraceChain, "Llavero de Abrazo del Destino");
        addItem(ModItems.diamondDustChain, "Llavero de Polvo de Diamante");
        addItem(ModItems.divewingChain, "Llavero de Inmersia");
        addItem(ModItems.divineRoseChain, "Llavero de La Rosa");
        addItem(ModItems.dualDiscChain, "Llavero de Bidiscal");
        addItem(ModItems.earthshakerChain, "Llavero de Teluria");
        addItem(ModItems.elementalEncoderChain, "Llavero de Codificador Elemental");
        addItem(ModItems.endOfPainChain, "Llavero de Quitapenas");
        addItem(ModItems.endsOfTheEarthChain, "Llavero de Postrimería");
        addItem(ModItems.everAfterChain, "Llavero de Para Siempre");
        addItem(ModItems.fairyHarpChain, "Llavero de Arpa de Hada");
        addItem(ModItems.fairyStarsChain, "Llavero de Lucero Feérrico");
        addItem(ModItems.fatalCrestChain, "Llavero de Emblema Fatal");
        addItem(ModItems.favoriteDeputyChain, "Llavero de Ayudante del Sheriff");
        addItem(ModItems.fenrirChain, "Llavero de Fenrir");
        addItem(ModItems.ferrisGearChain, "Llavero de Noria Vivaz");
        addItem(ModItems.followTheWindChain, "Llavero de Sigue al Viento");
        addItem(ModItems.frolicFlameChain, "Llavero de Llama Crepitante");
        addItem(ModItems.glimpseOfDarknessChain, "Llavero de Atsibo Oscuro");
        addItem(ModItems.grandChefChain, "Llavero de Gran Chef");
        addItem(ModItems.guardianBellChain, "Llavero de Tañido Guardián");
        addItem(ModItems.guardianSoulChain, "Llavero de Guardian del Alma");
        addItem(ModItems.gulasKeybladeChain, "Llavero de Llave Espada de Gula");
        addItem(ModItems.gullWingChain, "Llavero de Ala de Gaviota");
        addItem(ModItems.happyGearChain, "Llavero de La Clave de la Risa");
        addItem(ModItems.herosCrestChain, "Llavero de Emblema de Héroe");
        addItem(ModItems.herosOriginChain, "Llavero de El Origen del Héroe");
        addItem(ModItems.hiddenDragonChain, "Llavero de Dragón Oculto");
        addItem(ModItems.hunnySpoutChain, "Llavero de Dulce Miel");
        addItem(ModItems.hyperdriveChain, "Llavero de Hiperpropulsor");
        addItem(ModItems.incompleteKibladeChain, "Llavero de Llave Espada \u03c7 Incompleta");
        addItem(ModItems.invisKeybladeChain, "Llavero de Llave Espada de Invi");
        addItem(ModItems.irasKeybladeChain, "Llavero de Llave Espada de Ira");
        addItem(ModItems.jungleKingChain, "Llavero de Artesana");
        addItem(ModItems.keybladeOfPeoplesHeartsChain, "Llavero de Llave Espada del Corazón");
        addItem(ModItems.kibladeChain, "Llavero de Llave Espada \u03c7");
        addItem(ModItems.kingdomKeyChain, "Llavero de Cadena del Reino");
        addItem(ModItems.kingdomKeyDChain, "Llavero de Cadena del Reino D");
        addItem(ModItems.kingdomKeyNChain, "Llavero de Cadena del Reino Pesadilla");
        addItem(ModItems.knockoutPunchChain, "Llavero de Nocaut");
        addItem(ModItems.ladyLuckChain, "Llavero de último Recurso");
        addItem(ModItems.leviathanChain, "Llavero de Leviatán");
        addItem(ModItems.lionheartChain, "Llavero de Lionheart");
        addItem(ModItems.longNightChain, "Llavero de Noche Eterna");
        addItem(ModItems.lostMemoryChain, "Llavero de Evocación");
        addItem(ModItems.lunarEclipseChain, "Llavero de Eclipse Lunar");
        addItem(ModItems.markOfAHeroChain, "Llavero de Galón de Héroe");
        addItem(ModItems.mastersDefenderChain, "Llavero de Salva del Maestro");
        addItem(ModItems.maverickFlareChain, "Llavero de Destelleante");
        addItem(ModItems.metalChocoboChain, "Llavero de Acero Chocobo");
        addItem(ModItems.midnightBlueChain, "Llavero de Azul Medianoche");
        addItem(ModItems.midnightRoarChain, "Llavero de Rugido Nocturno");
        addItem(ModItems.mirageSplitChain, "Llavero de Espejismo Dividido");
        addItem(ModItems.missingAcheChain, "Llavero de Dolor Pasado");
        addItem(ModItems.monochromeChain, "Llavero de Monocromo");
        addItem(ModItems.moogleOGloryChain, "Llavero de Moguri de la Gloria");
        addItem(ModItems.mysteriousAbyssChain, "Llavero de Abismo Misterioso");
        addItem(ModItems.nanoGearChain, "Llavero de Nanoarma");
        addItem(ModItems.nightmaresEndChain, "Llavero de Fin de Pesadilla");
        addItem(ModItems.nightmaresEndAndMirageSplitChain, "Llavero de Llave Espada Combinada");
        addItem(ModItems.noNameChain, "Llavero de Innómita");
        addItem(ModItems.noNameBBSChain, "Llavero de Innómita (BBS)");
        addItem(ModItems.oathkeeperChain, "Llavero de Prometida");
        addItem(ModItems.oblivionChain, "Llavero de Recuerdos Lejanos");
        addItem(ModItems.oceansRageChain, "Llavero de Ira Abisal");
        addItem(ModItems.olympiaChain, "Llavero de Heroica");
        addItem(ModItems.omegaWeaponChain, "Llavero de Arma Omega");
        addItem(ModItems.ominousBlightChain, "Llavero de Plaga Omniosa");
        addItem(ModItems.oneWingedAngelChain, "Llavero de ángel Unialado");
        addItem(ModItems.painOfSolitudeChain, "Llavero de Dolor de Soledad");
        addItem(ModItems.phantomGreenChain, "Llavero de Verde Fantasma");
        addItem(ModItems.photonDebuggerChain, "Llavero de Depurador Fotónico");
        addItem(ModItems.pixiePetalChain, "Llavero de Pétalo de Hada");
        addItem(ModItems.pumpkinheadChain, "Llavero de Calabaza Macabra");
        addItem(ModItems.rainfellChain, "Llavero de Aguacero");
        addItem(ModItems.rejectionOfFateChain, "Llavero de Negar del Destino");
        addItem(ModItems.royalRadianceChain, "Llavero de Corona Eterna");
        addItem(ModItems.rumblingRoseChain, "Llavero de Rosa del Estruendo");
        addItem(ModItems.shootingStarChain, "Llavero de Estrella Fugaz");
        addItem(ModItems.signOfInnocenceChain, "Llavero de Signo de Pureza");
        addItem(ModItems.silentDirgeChain, "Llavero de Encecha Muda");
        addItem(ModItems.skullNoiseChain, "Llavero de Retumbadora");
        addItem(ModItems.sleepingLionChain, "Llavero de León Durmiente");
        addItem(ModItems.soulEaterChain, "Llavero de Devora Almas");
        addItem(ModItems.spellbinderChain, "Llavero de Examinadora");
        addItem(ModItems.starClusterChain, "Llavero de Cúmulo Estelar");
        addItem(ModItems.starSeekerChain, "Llavero de Explorador Estelar");
        addItem(ModItems.starlightChain, "Llavero de Luz Estelar");
        addItem(ModItems.stormfallChain, "Llavero de Argavieso");
        addItem(ModItems.strokeOfMidnightChain, "Llavero de último Tañido");
        addItem(ModItems.sweetDreamsChain, "Llavero de Dulcesueños");
        addItem(ModItems.sweetMemoriesChain, "Llavero de Dulces Recuerdos");
        addItem(ModItems.sweetstackChain, "Llavero de Dulce Sorpresa");
        addItem(ModItems.threeWishesChain, "Llavero de Tres Deseos");
        addItem(ModItems.totalEclipseChain, "Llavero de Eclipse Total");
        addItem(ModItems.treasureTroveChain, "Llavero de Tesoro Oculto");
        addItem(ModItems.trueLightsFlightChain, "Llavero de Vuelo a la Luz");
        addItem(ModItems.twilightBlazeChain, "Llavero de Llamarada Ocaso");
        addItem(ModItems.twoBecomeOneChain, "Llavero de Dos Serán Uno");
        addItem(ModItems.ultimaWeaponBBSChain, "Llavero de Arma Artema (BBS)");
        addItem(ModItems.ultimaWeaponDDDChain, "Llavero de Arma Artema (DDD)");
        addItem(ModItems.ultimaWeaponKH1Chain, "Llavero de Arma Artema (KH1)");
        addItem(ModItems.ultimaWeaponKH2Chain, "Llavero de Arma Artema (KH2)");
        addItem(ModItems.ultimaWeaponKH3Chain, "Llavero de Arma Artema (KH3)");
        addItem(ModItems.umbrellaChain, "Llavero de Paraguas");
        addItem(ModItems.unboundChain, "Llavero de Ilímite");
        addItem(ModItems.victoryLineChain, "Llavero de Línea de Meta");
        addItem(ModItems.voidGearChain, "Llavero de Quid Vacuo");
        addItem(ModItems.voidGearRemnantChain, "Llavero de Quid Vacuo Reminiscente");
        addItem(ModItems.waytotheDawnChain, "Llavero de Camino al Alba");
        addItem(ModItems.waywardWindChain, "Llavero de Brisa Descarada");
        addItem(ModItems.wheelOfFateChain, "Llavero de Timón del Destino");
        addItem(ModItems.winnersProofChain, "Llavero de Prueba Triunfal");
        addItem(ModItems.wishingLampChain, "Llavero de Lámpara Mágica");
        addItem(ModItems.wishingStarChain, "Llavero de Estrella Fugaz");
        addItem(ModItems.youngXehanortsKeybladeChain, "Llavero de Llave Espada de Joven Xehanort");
        addItem(ModItems.zeroOneChain, "Llavero de Cero y Uno");
        addItem(ModItems.k111c, "K111c");
        addItem(ModItems.retributionChain, "Llavero de Retribución");

        //Keyblade Descriptions
        add("item." + MODID + "." + Strings.abaddonPlasma + ".desc", "Un arma que permite encadenar combos terrestres más rápidos e increíblemente largos.");
        add("item." + MODID + "." + Strings.abyssalTide + ".desc", "Un arma que rinde muy bien en el aire. Excelente contra enemigos voladores.");
        add("item." + MODID + "." + Strings.acedsKeyblade + ".desc", "La Llave Espada del Augur de Ursus.");
        add("item." + MODID + "." + Strings.adventRed + ".desc", "Llave Espada llena de un poder misterioso.");
        add("item." + MODID + "." + Strings.allForOne + ".desc", "Una Llave Espada que provoca un menor número de Realidades Alternas, pero compensa con un aumento en la Magia y haciendo más frecuentes los golpes críticos.");
        add("item." + MODID + "." + Strings.astralBlast + ".desc", "Un arma que permite encadenar combos terrestres y aéreos más largos.");
        add("item." + MODID + "." + Strings.aubade + ".desc", "Un arma que saca a relucir la personalidad de quien la empuña.");
        add("item." + MODID + "." + Strings.avasKeyblade + ".desc", "La Llave Espada del Augur de Vulpeus.");
        add("item." + MODID + "." + Strings.bondOfFlame + ".desc", "Mejora la magia para aumentar el daño infligido por los ataques basados en fuego.");
        add("item." + MODID + "." + Strings.bondOfTheBlaze + ".desc", "La Llave Espada que empuña Lea.");
        add("item." + MODID + "." + Strings.braveheart + ".desc", "La Llave Espada de Riku tras romperse Camino al Alba.");
        add("item." + MODID + "." + Strings.brightcrest + ".desc", "Una Llave Espada de gran alcance que otorga un aumento excepcional de Magia. Además facilita los golpes críticos y aumenta su daño.");
        add("item." + MODID + "." + Strings.chaosRipper + ".desc", "De largo alcance y extraordinario poder de ataque, esta Llave Espada solo adolece en el aspecto mágico.");
        add("item." + MODID + "." + Strings.circleOfLife + ".desc", "Tiene gran fuerza y aumenta la velocidad de recuperación de PM tras agotarlos.");
        add("item." + MODID + "." + Strings.classicTone + ".desc", "Llave Espada que rezuma Magia.");
        add("item." + MODID + "." + Strings.counterpoint + ".desc", "Una Llave Espada con largo alcance que proporciona un aumento extra en la Magia y hace que sea más fácil activar Realidades Alternas.");
        add("item." + MODID + "." + Strings.crabclaw + ".desc", "Aumenta en 1 los PM máximos y sube el poder de las invocaciones y los hechizos de ataque. Buena también como arma.");
        add("item." + MODID + "." + Strings.crownOfGuilt + ".desc", "Un arma que potencia tu Magia hasta darle un poder increíble.");
        add("item." + MODID + "." + Strings.crystalSnow + ".desc", "Llave Espada que rezuma Magia.");
        add("item." + MODID + "." + Strings.darkerThanDark + ".desc", "Un arma que ofrece mucha Magia y gran alcance en los combos.");
        add("item." + MODID + "." + Strings.darkgnaw + ".desc", "De corto alcance, esta Llave Espada sacrifica la probabilidad de asestar golpes letales por una notable fuerza de impacto.");
        add("item." + MODID + "." + Strings.dawnTillDusk + ".desc", "Llave Espada llena de un poder misterioso.");
        add("item." + MODID + "." + Strings.deadOfNight + ".desc", "Llave Espada llena de un poder misterioso.");
        add("item." + MODID + "." + Strings.decisivePumpkin + ".desc", "¡Cuantos más combos ejecutas, más daño causas, y realizas un potente movimiento final!");
        add("item." + MODID + "." + Strings.destinysEmbrace + ".desc", "La probabilidad de asestar golpes letales con esta Llave Espada es muy alta.");
        add("item." + MODID + "." + Strings.diamondDust + ".desc", "Mejora mucho las invocaciones y los hechizos de ataque. Aumenta en 3 los PM máximos.");
        add("item." + MODID + "." + Strings.divewing + ".desc", "Una Llave Espada con largo alcance que proporciona un aumento extra en la Magia y hace que sea más fácil activar Realidades Alternas.");
        add("item." + MODID + "." + Strings.divineRose + ".desc", "Tiene gran poder de ataque, es difícil rechazar sus golpes y produce unos golpes letales consecutivos.");
        add("item." + MODID + "." + Strings.dualDisc + ".desc", "Llave Espada que proporciona un aumento adicional de Fuerza y hace que sea más fácil realizar golpes críticos.");
        add("item." + MODID + "." + Strings.earthshaker + ".desc", "La Llave Espada con la que empezó Terra. Lo que le falta de alcance lo compensa con un ligero aumento de Fuerza.");
        add("item." + MODID + "." + Strings.elementalEncoder + ".desc", "Llave Espada llena de un poder misterioso.");
        add("item." + MODID + "." + Strings.endOfPain + ".desc", "Una Llave Espada que provoca un menor número de Realidades Alternas, pero compensa con un aumento en la Magia y haciendo más frecuentes los golpes críticos.");
        add("item." + MODID + "." + Strings.endsOfTheEarth + ".desc", "Llave Espada con sobresalientes cualidades en todos los aspectos.");
        add("item." + MODID + "." + Strings.everAfter + ".desc", "Llave Espada que rezuma Magia.");
        add("item." + MODID + "." + Strings.fairyHarp + ".desc", "Aumenta en 1 los PM máximos y sube el poder de las invocaciones y los hechizos de ataque. Produce un fuerte golpe letal.");
        add("item." + MODID + "." + Strings.fairyStars + ".desc", "Llave Espada que proporciona un buen equilibrio entre Fuerza y Magia.");
        add("item." + MODID + "." + Strings.fatalCrest + ".desc", "Aumenta la fuerza durante la Carga PM y permite encadenar combos sin límite.");
        add("item." + MODID + "." + Strings.favoriteDeputy + ".desc", "Llave Espada que rezuma Fuerza.");
        add("item." + MODID + "." + Strings.fenrir + ".desc", "Tiene gran alcance y fuerza, pero reduce en 1 el combo máximo en tierra y en el aire.");
        add("item." + MODID + "." + Strings.ferrisGear + ".desc", "Llave Espada que proporciona un aumento adicional de Fuerza y hace que sea más fácil realizar golpes críticos.");
        add("item." + MODID + "." + Strings.followTheWind + ".desc", "Atrae las esferas cercanas.");
        add("item." + MODID + "." + Strings.frolicFlame + ".desc", "Llave Espada con sobresalientes cualidades en todos los aspectos.");
        add("item." + MODID + "." + Strings.glimpseOfDarkness + ".desc", "Un arma con muchísima Fuerza. Eficaz contra enemigos duros.");
        add("item." + MODID + "." + Strings.grandChef + ".desc", "Llave Espada que rezuma Magia.");
        add("item." + MODID + "." + Strings.guardianBell + ".desc", "Una Llave Espada de largo alcance que proporciona un impulso adicional en la Magia.");
        add("item." + MODID + "." + Strings.guardianSoul + ".desc", "Tiene gran fuerza y aumenta el daño infligido con los comandos de reacción.");
        add("item." + MODID + "." + Strings.gulasKeyblade + ".desc", "La Llave Espada del Augur de Leopardos.");
        add("item." + MODID + "." + Strings.gullWing + ".desc", "Aumenta mucho la cantidad de experiencia ganada al vencer a un enemigo en un momento crítico.");
        add("item." + MODID + "." + Strings.happyGear + ".desc", "Llave Espada que rezuma Fuerza.");
        add("item." + MODID + "." + Strings.herosCrest + ".desc", "Aumenta el daño cuando el combo termina en el aire en relación con el número de golpes en el mismo.");
        add("item." + MODID + "." + Strings.herosOrigin + ".desc", "Llave Espada que rezuma Fuerza.");
        add("item." + MODID + "." + Strings.hiddenDragon + ".desc", "Recupera PM cuando recibes daños.");
        add("item." + MODID + "." + Strings.hunnySpout + ".desc", "Llave Espada equilibrada con Fuerza y Magia.");
        add("item." + MODID + "." + Strings.hyperdrive + ".desc", "Llave Espada de gran alcance y buen equilibrio entre Fuerza y Magia.");
        add("item." + MODID + "." + Strings.incompleteKiblade + ".desc", "Una forma incompleta de la legendaria Llave Espada χ.");
        add("item." + MODID + "." + Strings.invisKeyblade + ".desc", "La Llave Espada del Augur de Anguis.");
        add("item." + MODID + "." + Strings.irasKeyblade + ".desc", "La Llave Espada del Augur de Unicornis.");
        add("item." + MODID + "." + Strings.jungleKing + ".desc", "Tiene mucho alcance, pero rara vez asesta golpes críticos.");
        add("item." + MODID + "." + Strings.keybladeOfPeoplesHearts + ".desc", "Una Llave Espada capaz de abrir el corazón de una persona y liberar la oscuridad que alberga.");
        add("item." + MODID + "." + Strings.kiblade + ".desc", "Un arma legendaria: la Llave Espada original de la que todas las demás son copias imperfectas.");
        add("item." + MODID + "." + Strings.kingdomKey + ".desc", "Llavero original de la Llave Espada. Cada llavero otorga a la Llave Espada su fuerza y sus características especiales.");
        add("item." + MODID + "." + Strings.kingdomKeyD + ".desc", "Una Llave Espada que refleja la Cadena del Reino desde el Reino de la Oscuridad.");
        add("item." + MODID + "." + Strings.kingdomKeyN + ".desc", "Una Llave Espada nacida de la negatividad del corazón.");
        add("item." + MODID + "." + Strings.knockoutPunch + ".desc", "Una Llave Espada que asesta pocos golpes críticos, pero lo compensa con un aumento de Fuerza y realizando Realidades Alternas con más frecuencia.");
        add("item." + MODID + "." + Strings.ladyLuck + ".desc", "Aumenta en 2 los PM máximos y mejora mucho las invocaciones y los hechizos de ataque. Útil también como arma.");
        add("item." + MODID + "." + Strings.leviathan + ".desc", "Un arma que rinde extraordinariamente bien en el aire. Excepcional contra enemigos voladores.");
        add("item." + MODID + "." + Strings.lionheart + ".desc", "Aumenta en 1 los PM máximos y mejora las invocaciones y los hechizos de ataque. Un arma formidable.");
        add("item." + MODID + "." + Strings.longNight + ".desc", "Cuando estás en el aire, aumenta en 1 el combo máximo.");
        add("item." + MODID + "." + Strings.lostMemory + ".desc", "Esta Llave Espada de gran alcance aumenta la posibilidad de asestar golpes letales que infligen grandes daños al enemigo.");
        add("item." + MODID + "." + Strings.lunarEclipse + ".desc", "Un arma muy versátil que aumenta enormemente tanto la Fuerza como la Magia.");
        add("item." + MODID + "." + Strings.markOfAHero + ".desc", "La gran potencia de esta Llave Espada permite infligir aún más daños al asestar golpes letales.");
        add("item." + MODID + "." + Strings.mastersDefender + ".desc", "Llave Espada del Maestro Eraqus. Sus cualidades destacan en todos los aspectos del combate.");
        add("item." + MODID + "." + Strings.maverickFlare + ".desc", "Un arma que ofrece mucha Fuerza y velocidad en los combos terrestres.");
        add("item." + MODID + "." + Strings.metalChocobo + ".desc", "Tiene extraordinario poder y gran alcance, pero reduce en 1 los PM máximos y casi no produce golpes letales.");
        add("item." + MODID + "." + Strings.midnightBlue + ".desc", "Llave Espada llena de un poder maravilloso.");
        add("item." + MODID + "." + Strings.midnightRoar + ".desc", "Un arma con mucha Fuerza. Útil contra enemigos duros.");
        add("item." + MODID + "." + Strings.mirageSplit + ".desc", "Una Llave Espada surgida de una Realidad Alterna en el Mundo Inexistente.");
        add("item." + MODID + "." + Strings.missingAche + ".desc", "Un arma que permite encadenar combos terrestres más rápidos y largos.");
        add("item." + MODID + "." + Strings.monochrome + ".desc", "Aumenta el efecto de los objetos de recuperación usados en el campo.");
        add("item." + MODID + "." + Strings.moogleOGlory + ".desc", "Kupó.");
        add("item." + MODID + "." + Strings.mysteriousAbyss + ".desc", "Mejora la magia y aumenta el daño de los ataques Hielo.");
        add("item." + MODID + "." + Strings.nanoGear + ".desc", "Llave Espada equilibrada con Fuerza y Magia.");
        add("item." + MODID + "." + Strings.nightmaresEnd + ".desc", "Una Llave Espada surgida de una Realidad Alterna en el Mundo Inexistente.");
        add("item." + MODID + "." + Strings.nightmaresEndAndMirageSplit + ".desc", "Una Llave Espada formada al combinar Espejismo Dividido y Fin de Pesadilla.");
        add("item." + MODID + "." + Strings.noName + ".desc", "La Llave Espada que Luxu recibió del Maestro de Maestros, con su propio ojo en ella.");
        add("item." + MODID + "." + Strings.noNameBBS + ".desc", "Una Llave Espada de gran alcance que otorga un aumento excepcional de Magia y facilita asestar golpes críticos.");
        add("item." + MODID + "." + Strings.oathkeeper + ".desc", "Mejora la magia y aumenta la duración de una Forma de Fusión.");
        add("item." + MODID + "." + Strings.oblivion + ".desc", "Tiene una gran fuerza y permite que el indicador de Fusión se recupere rápidamente durante la Carga PM.");
        add("item." + MODID + "." + Strings.oceansRage + ".desc", "Una Llave Espada que asesta pocos golpes críticos, pero lo compensa con un aumento de Magia y haciendo más frecuentes las Realidades Alternas.");
        add("item." + MODID + "." + Strings.olympia + ".desc", "Tiene gran poder de ataque, produce fuertes golpes letales y es difícil rechazar sus estocadas.");
        add("item." + MODID + "." + Strings.omegaWeapon + ".desc", "Un arma formidable de capacidades excepcionales.");
        add("item." + MODID + "." + Strings.ominousBlight + ".desc", "Un arma que permite encadenar combos terrestres más rápidos y mucho más largos.");
        add("item." + MODID + "." + Strings.oneWingedAngel + ".desc", "Aumenta en 1 los PM máximos y mejora las invocaciones y los hechizos de ataque. Un arma formidable.");
        add("item." + MODID + "." + Strings.painOfSolitude + ".desc", "Un arma que potencia tu Magia para darle más poder.");
        add("item." + MODID + "." + Strings.phantomGreen + ".desc", "Llave Espada llena de un poder maravilloso.");
        add("item." + MODID + "." + Strings.photonDebugger + ".desc", "Aumenta el daño de los ataques de rayo.");
        add("item." + MODID + "." + Strings.pixiePetal + ".desc", "Esta Llave Espada suple su corto alcance con magníficas características mágicas. Asesta golpes letales aún más poderosos.");
        add("item." + MODID + "." + Strings.pumpkinhead + ".desc", "Tiene gran alcance y produce unos golpes letales consecutivos.");
        add("item." + MODID + "." + Strings.rainfell + ".desc", "La Llave Espada con la que empezó Aqua. Lo que le falta de alcance lo compensa con un aumento equilibrado de Fuerza y Magia.");
        add("item." + MODID + "." + Strings.rejectionOfFate + ".desc", "Un arma que permite que tus ataques alcancen un área amplia e inflijan un daño inmenso.");
        add("item." + MODID + "." + Strings.royalRadiance + ".desc", "Esta Llave Espada de gran alcance aumenta la posibilidad de asestar golpes letales que infligen grandes daños al enemigo.");
        add("item." + MODID + "." + Strings.rumblingRose + ".desc", "Tiene gran poder y permite lanzar combos consecutivamente.");
        add("item." + MODID + "." + Strings.shootingStar + ".desc", "Llave Espada que rezuma Magia.");
        add("item." + MODID + "." + Strings.signOfInnocence + ".desc", "Un arma que potencia tu Magia para darle mucho más poder.");
        add("item." + MODID + "." + Strings.silentDirge + ".desc", "Un arma versátil que aumenta tanto la Fuerza como la Magia.");
        add("item." + MODID + "." + Strings.skullNoise + ".desc", "Llave Espada que proporciona un aumento equilibrado de Fuerza y de Magia.");
        add("item." + MODID + "." + Strings.sleepingLion + ".desc", "Bien equilibrada en fuerza y magia, aumenta en 1 el máximo de combos terrestres.");
        add("item." + MODID + "." + Strings.soulEater + ".desc", "Una espada impregnada de oscuridad. Tiene mucha Fuerza.");
        add("item." + MODID + "." + Strings.spellbinder + ".desc", "Aumenta en 2 los PM máximos e incrementa en gran medida el poder de las invocaciones y los hechizos de ataque.");
        add("item." + MODID + "." + Strings.starCluster + ".desc", "La Llave Espada de Mickey, también conocida como Cadena del Reino W.");
        add("item." + MODID + "." + Strings.starSeeker + ".desc", "Cuando estás en el aire, aumenta en 1 el combo máximo.");
        add("item." + MODID + "." + Strings.starlight + ".desc", "Una Llave Espada básica asociada a la fuerza de la Luz.");
        add("item." + MODID + "." + Strings.stormfall + ".desc", "Llave Espada con sobresalientes cualidades en todos los aspectos.");
        add("item." + MODID + "." + Strings.strokeOfMidnight + ".desc", "Si te gusta asestar golpes letales, sin duda esta es tu Llave Espada.");
        add("item." + MODID + "." + Strings.sweetDreams + ".desc", "Una Llave Espada con un largo alcance que proporciona un impulso adicional en Fuerza y aumenta la posibilidad de golpes críticos.");
        add("item." + MODID + "." + Strings.sweetMemories + ".desc", "No posee una gran fuerza, pero aumenta la cantidad de objetos que aparecen.");
        add("item." + MODID + "." + Strings.sweetstack + ".desc", "Además de poseer una increíble fuerza, este paradigma de la buena fortuna siempre asesta golpes letales.");
        add("item." + MODID + "." + Strings.threeWishes + ".desc", "Posee un gran poder de ataque y es difícil rechazar sus golpes.");
        add("item." + MODID + "." + Strings.totalEclipse + ".desc", "Un arma con una Fuerza extrema. Devasta a los enemigos duros.");
        add("item." + MODID + "." + Strings.treasureTrove + ".desc", "Aunque posee un buen equilibrio en cuanto a fuerza y magia, su alcance es limitado.");
        add("item." + MODID + "." + Strings.trueLightsFlight + ".desc", "Un arma que permite que tus ataques alcancen un área amplia e inflijan mucho daño.");
        add("item." + MODID + "." + Strings.twilightBlaze + ".desc", "Un arma con una Fuerza superior y gran velocidad en los combos terrestres.");
        add("item." + MODID + "." + Strings.twoBecomeOne + ".desc", "Un arma de gran fuerza y magia con un efecto especial.");
        add("item." + MODID + "." + Strings.ultimaWeaponBBS + ".desc", "La Llave Espada más poderosa de todas.");
        add("item." + MODID + "." + Strings.ultimaWeaponDDD + ".desc", "Una Llave Espada excepcional que aumenta todos los atributos y facilita tanto asestar golpes críticos como activar Realidades Alternas.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH1 + ".desc", "La Llave Espada en su máxima expresión. Aumenta en 2 los PM máximos y posee también un inigualable poder de ataque.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH2 + ".desc", "Máxima expresión de la Llave Espada. Si consumes todos los PM, aumenta la velocidad de recuperación de los mismos.");
        add("item." + MODID + "." + Strings.ultimaWeaponKH3 + ".desc", "La Llave Espada definitiva.");
        add("item." + MODID + "." + Strings.umbrella + ".desc", "Esto me resulta terriblemente familiar...");
        add("item." + MODID + "." + Strings.unbound + ".desc", "Llave Espada perfecta. Tiene grandes estadísticas, además es fácil asestar golpes críticos e incluso es más fácil activar Realidades Alternas.");
        add("item." + MODID + "." + Strings.victoryLine + ".desc", "Su largo alcance aumenta la posibilidad de asestar un mayor número de golpes letales.");
        add("item." + MODID + "." + Strings.voidGear + ".desc", "De largo alcance y extraordinario poder de ataque, cuando esta Llave Espada asesta golpes letales no hay quien los resista.");
        add("item." + MODID + "." + Strings.voidGearRemnant + ".desc", "De largo alcance y extraordinario poder de ataque, cuando esta Llave Espada asesta golpes letales no hay quien los resista.");
        add("item." + MODID + "." + Strings.wayToTheDawn + ".desc", "Hace varios ataques.");
        add("item." + MODID + "." + Strings.waywardWind + ".desc", "La Llave Espada con la que empezó Ventus. Lo que le falta de alcance lo compensa con un ligero aumento de Fuerza.");
        add("item." + MODID + "." + Strings.wheelOfFate + ".desc", "Llave Espada que rezuma Fuerza.");
        add("item." + MODID + "." + Strings.winnersProof + ".desc", "Aúna unas increíbles cualidades físicas y mágicas, pero impide que recibas experiencia.");
        add("item." + MODID + "." + Strings.wishingLamp + ".desc", "Los deseos se vuelven realidad: aumenta la cantidad de esferas de VT, PM y platines que aparecen.");
        add("item." + MODID + "." + Strings.wishingStar + ".desc", "Tiene poco alcance, pero siempre remata los combos con un poderoso golpe crítico.");
        add("item." + MODID + "." + Strings.youngXehanortsKeyblade + ".desc", "La Llave Espada que empuñaba el joven Xehanort.");
        add("item." + MODID + "." + Strings.zeroOne + ".desc", "Llave Espada creada en el binarama. Esconde un poder que roba la libertad de los rivales.");
        add("item." + MODID + "." + Strings.k111 + ".desc", "Una Llave Espada de una era olvidada hace mucho; parece recordar a algo familiar...");

        //Organization weapons
        //Xemnas
        addItem(ModItems.malice, "Malicia");
        addItem(ModItems.sanction, "Sanción");
        addItem(ModItems.overlord, "Caudillo");
        addItem(ModItems.veneration, "Veneración");
        addItem(ModItems.autocracy, "Autocracia");
        addItem(ModItems.conquest, "Conquista");
        addItem(ModItems.terminus, "Terminus");
        addItem(ModItems.judgement, "Veredicto");
        addItem(ModItems.discipline, "Disciplina");
        addItem(ModItems.aristocracy, "Aristocracia");
        addItem(ModItems.superiority, "Superioridad");
        addItem(ModItems.aggression, "Agresión");
        addItem(ModItems.fury, "Furia");
        addItem(ModItems.despair, "Desesperanza");
        addItem(ModItems.triumph, "Triunfo");
        addItem(ModItems.ruination, "Ruina");
        addItem(ModItems.domination, "Dominación");
        addItem(ModItems.annihilation, "Aniquilación");
        addItem(ModItems.tyrant, "Tirana");
        addItem(ModItems.magnificence, "Magnificencia");
        addItem(ModItems.infinity, "Infinidad");
        addItem(ModItems.interdiction, "Interdicción");
        addItem(ModItems.roundFan, "Paipay");
        addItem(ModItems.absolute, "Incuestionable");

        //Xigbar
        addItem(ModItems.standalone, "Independiente");
        addItem(ModItems.killerbee, "Abeja Asesina");
        addItem(ModItems.stingray, "Stingray");
        addItem(ModItems.counterweight, "Contrapeso");
        addItem(ModItems.precision, "Precisión");
        addItem(ModItems.dualHead, "Dos Cabezas");
        addItem(ModItems.bahamut, "Bahamut");
        addItem(ModItems.gullwing, "Ala de Gaviota");
        addItem(ModItems.blueFrame, "Marco Azul");
        addItem(ModItems.starShell, "Bengala");
        addItem(ModItems.sunrise, "Amanecer");
        addItem(ModItems.ignition, "Ignición");
        addItem(ModItems.armstrong, "Brazo Fuerte");
        addItem(ModItems.hardBoiledHeat, "Calor Hirviente");
        addItem(ModItems.diabloEye, "Ojo del Diablo");
        addItem(ModItems.doubleTap, "Doble Llave");
        addItem(ModItems.stardust, "Arena Estelar");
        addItem(ModItems.energyMuzzle, "Bozal de Energía");
        addItem(ModItems.crimeAndPunishment, "Crimen y Castigo");
        addItem(ModItems.cupidsArrow, "Flecha de Cupido");
        addItem(ModItems.finalWeapon, "Arma Final");
        addItem(ModItems.sharpshooter, "Tiradora");
        addItem(ModItems.dryer, "Secador");
        addItem(ModItems.trumpet, "Trompeta");

        //Xaldin
        addItem(ModItems.zephyr, "Céfiro");
        addItem(ModItems.moonglade, "Claro de la Luna");
        addItem(ModItems.aer, "Aer");
        addItem(ModItems.nescience, "Ignorancia");
        addItem(ModItems.brume, "Bruma");
        addItem(ModItems.asura, "Asura");
        addItem(ModItems.crux, "Quid");
        addItem(ModItems.paladin, "Paladín");
        addItem(ModItems.fellking, "Cayó el Rey");
        addItem(ModItems.nightcloud, "Noche Nublada");
        addItem(ModItems.shimmer, "Brillo");
        addItem(ModItems.vortex, "Vórtice");
        addItem(ModItems.scission, "Escisión");
        addItem(ModItems.heavenfall, "Caída Celestial");
        addItem(ModItems.aether, "Aether");
        addItem(ModItems.mazzaroth, "Mazzaroth");
        addItem(ModItems.hegemon, "Hegemón");
        addItem(ModItems.foxfire, "Zorro de Fuego");
        addItem(ModItems.yaksha, "Yaksha");
        addItem(ModItems.cynosura, "Cynosura");
        addItem(ModItems.dragonreign, "Reino del Dragón");
        addItem(ModItems.lindworm, "Sierpe");
        addItem(ModItems.broom, "Escoba");
        addItem(ModItems.wyvern, "Wyvern");

        //Vexen
        addItem(ModItems.testerZero, "Prueba Cero");
        addItem(ModItems.productOne, "Primer Producto");
        addItem(ModItems.deepFreeze, "Parálisis Total");
        addItem(ModItems.cryoliteShield, "Escudo Criolita");
        addItem(ModItems.falseTheory, "Teoría Falsa");
        addItem(ModItems.glacier, "Glaciar");
        addItem(ModItems.absoluteZero, "Cero Absoluto");
        addItem(ModItems.gunz, "Gunz");
        addItem(ModItems.mindel, "Mindel");
        addItem(ModItems.snowslide, "Alud");
        addItem(ModItems.iceberg, "Iceberg");
        addItem(ModItems.inquisition, "Inquisición");
        addItem(ModItems.scrutiny, "Escrutinio");
        addItem(ModItems.empiricism, "Empirismo");
        addItem(ModItems.edification, "Edificación");
        addItem(ModItems.contrivance, "Artimaña");
        addItem(ModItems.wurm, "Würm");
        addItem(ModItems.subzero, "Subcero");
        addItem(ModItems.coldBlood, "Sangre Fría");
        addItem(ModItems.diamondShield, "Escudo Diamante");
        addItem(ModItems.aegis, "Égida");
        addItem(ModItems.frozenPride, "Orgullo Helado");
        addItem(ModItems.potLid, "Tapa de Cazuela");
        addItem(ModItems.snowman, "Muñeco de Nieve");

        //Lexaeus
        addItem(ModItems.reticence, "Reticencia");
        addItem(ModItems.goliath, "Goliat");
        addItem(ModItems.copperRed, "Rojo Cobre");
        addItem(ModItems.daybreak, "Alba");
        addItem(ModItems.colossus, "Coloso");
        addItem(ModItems.ursaMajor, "Osa Mayor");
        addItem(ModItems.megacosm, "Macrocosmos");
        addItem(ModItems.terrene, "Terrenal");
        addItem(ModItems.fuligin, "Fuligin");
        addItem(ModItems.hardWinter, "Duro Invierno");
        addItem(ModItems.firefly, "Luciérnaga");
        addItem(ModItems.harbinger, "Heraldo");
        addItem(ModItems.redwood, "Velintonia");
        addItem(ModItems.sequoia, "Sequoya");
        addItem(ModItems.ironBlack, "Negro Fierro");
        addItem(ModItems.earthshine, "Brillo de Tierra");
        addItem(ModItems.octiron, "Octarino");
        addItem(ModItems.hyperion, "Modelo Hyperion");
        addItem(ModItems.clarity, "Claridad");
        addItem(ModItems.oneThousandAndOneNights, "1001 Noches");
        addItem(ModItems.cardinalVirtue, "Virtud Cardinal");
        addItem(ModItems.skysplitter, "Rompecielos");
        addItem(ModItems.bleepBloopBop, "Piiitidos");
        addItem(ModItems.monolith, "Monolito");

        //Zexion
        addItem(ModItems.blackPrimer, "Castilla Negra");
        addItem(ModItems.whiteTome, "Tomo Blanco");
        addItem(ModItems.illicitResearch, "Estudio Ilícito");
        addItem(ModItems.buriedSecrets, "Secretos Enterrados");
        addItem(ModItems.arcaneCompendium, "Compendio Arcano");
        addItem(ModItems.dissentersNotes, "Notas Disidentes");
        addItem(ModItems.nefariousCodex, "Códice Nefario");
        addItem(ModItems.mysticAlbum, "Álbum Místico");
        addItem(ModItems.cursedManual, "Manual Maldito");
        addItem(ModItems.tabooText, "Texto Tabú");
        addItem(ModItems.eldritchEsoterica, "Esoterismo Negro");
        addItem(ModItems.freakishBestiary, "Bestiario Raro");
        addItem(ModItems.madmansVita, "Currículo Loco");
        addItem(ModItems.untitledWritings, "Texto sin Nombre");
        addItem(ModItems.abandonedDogma, "Dogma Apartado");
        addItem(ModItems.atlasOfOmens, "Atlas Profético");
        addItem(ModItems.revoltingScrapbook, "Recortes Sucios");
        addItem(ModItems.lostHeterodoxy, "Preterodoxia");
        addItem(ModItems.otherworldlyTales, "Anales Infernales");
        addItem(ModItems.indescribableLore, "Saber Increíble");
        addItem(ModItems.radicalTreatise, "Tratado Radical");
        addItem(ModItems.bookOfRetribution, "Libro Retribución");
        addItem(ModItems.midnightSnack, "Aperitivo de Noche");
        addItem(ModItems.dearDiary, "Diario de Muerte");

        //Saix
        addItem(ModItems.newMoon, "Luna Nueva");
        addItem(ModItems.werewolf, "Hombre Lobo");
        addItem(ModItems.artemis, "Artemisa");
        addItem(ModItems.luminary, "Luminaria");
        addItem(ModItems.selene, "Selene");
        addItem(ModItems.moonrise, "Salida de Luna");
        addItem(ModItems.astrologia, "Astrología");
        addItem(ModItems.crater, "Cráter");
        addItem(ModItems.lunarPhase, "Fase Lunar");
        addItem(ModItems.crescent, "Luna Creciente");
        addItem(ModItems.gibbous, "Luna Llena");
        addItem(ModItems.berserker, "Enloquecedor");
        addItem(ModItems.twilight, "Crepúsculo");
        addItem(ModItems.queenOfTheNight, "Reina Nocturna");
        addItem(ModItems.balsamicMoon, "Luna Balsámica");
        addItem(ModItems.orbit, "Órbita");
        addItem(ModItems.lightYear, "Año Luz");
        addItem(ModItems.kingOfTheNight, "Rey Nocturno");
        addItem(ModItems.moonset, "Puesta de Luna");
        addItem(ModItems.horoscope, "Horóscopo");
        addItem(ModItems.dichotomy, "Dicotomía");
        addItem(ModItems.lunatic, "Lunática");
        addItem(ModItems.justDesserts, "Solo Postres");
        addItem(ModItems.bunnymoon, "Luna Conejera");

        //Axel
        addItem(ModItems.ashes, "Cenizas");
        addItem(ModItems.doldrums, "Estancamiento");
        addItem(ModItems.delayedAction, "Acción Retrasada");
        addItem(ModItems.diveBombers, "Bombarderos");
        addItem(ModItems.combustion, "Combustión");
        addItem(ModItems.moulinRouge, "Moulin Rouge");
        addItem(ModItems.blazeOfGlory, "Brillo Glorioso");
        addItem(ModItems.prometheus, "Prometeo");
        addItem(ModItems.ifrit, "Ifrit");
        addItem(ModItems.magmaOcean, "Océano de Magma");
        addItem(ModItems.volcanics, "Volcánicos");
        addItem(ModItems.inferno, "Infierno");
        addItem(ModItems.sizzlingEdge, "Filo Crepitante");
        addItem(ModItems.corona, "Corona");
        addItem(ModItems.ferrisWheel, "Norias");
        addItem(ModItems.burnout, "Quemazón");
        addItem(ModItems.omegaTrinity, "Trío Omega");
        addItem(ModItems.outbreak, "Estallido");
        addItem(ModItems.doubleEdge, "Doble Filo");
        addItem(ModItems.wildfire, "Fuego Desbocado");
        addItem(ModItems.prominence, "Importancia");
        addItem(ModItems.eternalFlames, "Llamas Eternas");
        addItem(ModItems.pizzaCut, "Porción de Pizza");
        addItem(ModItems.conformers, "Conformistas");

        //Demyx
        addItem(ModItems.basicModel, "Modelo Básico");
        addItem(ModItems.tuneUp, "Puesta a Punto");
        addItem(ModItems.quartet, "Cuarteto");
        addItem(ModItems.quintet, "Quinteto");
        addItem(ModItems.overture, "Obertura");
        addItem(ModItems.oldHand, "Vieja Mano");
        addItem(ModItems.daCapo, "Da Capo");
        addItem(ModItems.powerChord, "Acorde de Poder");
        addItem(ModItems.fermata, "Calderón");
        addItem(ModItems.interlude, "Interludio");
        addItem(ModItems.serenade, "Serenata");
        addItem(ModItems.songbird, "Pájaro Cantor");
        addItem(ModItems.riseToFame, "Ascenso a Fama");
        addItem(ModItems.rockStar, "Estrella de Rock");
        addItem(ModItems.eightFinger, "A Ocho Dedos");
        addItem(ModItems.concerto, "Concerto");
        addItem(ModItems.harmonics, "Armónicos");
        addItem(ModItems.millionBucks, "Millón de Pavos");
        addItem(ModItems.fortissimo, "Fortissimo");
        addItem(ModItems.upToEleven, "Hasta Once");
        addItem(ModItems.sanctuary, "Santuario");
        addItem(ModItems.arpeggio, "Arpegio");
        addItem(ModItems.princeOfAwesome, "Príncipe Imponente");
        addItem(ModItems.afterSchool, "Tras el Cole");

        //Luxord
        addItem(ModItems.theFool, "El Loco");
        addItem(ModItems.theMagician, "El Mago");
        addItem(ModItems.theStar, "La Estrella");
        addItem(ModItems.theMoon, "La Luna");
        addItem(ModItems.justice, "La Justicia");
        addItem(ModItems.theHierophant, "El Sumo Sacerdote");
        addItem(ModItems.theWorld, "El Mundo");
        addItem(ModItems.temperance, "La Templanza");
        addItem(ModItems.theHighPriestess, "La Papisa");
        addItem(ModItems.theTower, "La Torre");
        addItem(ModItems.theHangedMan, "El Colgado");
        addItem(ModItems.death, "La Muerte");
        addItem(ModItems.theHermit, "El Ermitaño");
        addItem(ModItems.strength, "La Fuerza");
        addItem(ModItems.theLovers, "Los Enamorados");
        addItem(ModItems.theChariot, "El Carro");
        addItem(ModItems.theSun, "El Sol");
        addItem(ModItems.theDevil, "El Diablo");
        addItem(ModItems.theEmpress, "La Emperatriz");
        addItem(ModItems.theEmperor, "El Emperador");
        addItem(ModItems.theJoker, "El Comodín");
        addItem(ModItems.fairGame, "Juego Limpio");
        addItem(ModItems.finestFantasy13, "Fabula Totalis 13");
        addItem(ModItems.highRollersSecret, "Secreto del Juego");

        //Marluxia
        addItem(ModItems.fickleErica, "Ericácea Voluble");
        addItem(ModItems.jiltedAnemone, "Anémona Plantada");
        addItem(ModItems.proudAmaryllis, "Amarilis Orgulloso");
        addItem(ModItems.madSafflower, "Alazor Loco");
        addItem(ModItems.poorMelissa, "Pobre Melisa");
        addItem(ModItems.tragicAllium, "Allium Trágico");
        addItem(ModItems.mournfulCineria, "Cineraria Dolida");
        addItem(ModItems.pseudoSilene, "Pseudo Silene");
        addItem(ModItems.faithlessDigitalis, "Digitalis Infiel");
        addItem(ModItems.grimMuscari, "Muscaria Tétrica");
        addItem(ModItems.docileVallota, "Vallota Dócil");
        addItem(ModItems.quietBelladonna, "Belladona En Paz");
        addItem(ModItems.partingIpheion, "Ipheion Saliente");
        addItem(ModItems.loftyGerbera, "Gerbera Elevada");
        addItem(ModItems.gallantAchillea, "Milenrama de Luz");
        addItem(ModItems.noblePeony, "Noible Peonía");
        addItem(ModItems.fearsomeAnise, "Anís Indómito");
        addItem(ModItems.vindictiveThistle, "Cardo Vengativo");
        addItem(ModItems.fairHelianthus, "Helianthus Justo");
        addItem(ModItems.solemnMagnolia, "Magnolia Solemne");
        addItem(ModItems.hallowedLotus, "Loto Sagrado");
        addItem(ModItems.gracefulDahlia, "Dalia Grácil");
        addItem(ModItems.stirringLadle, "Cucharón");
        addItem(ModItems.daintyBellflowers, "Campanilla Frágil");

        //Larxene
        addItem(ModItems.trancheuse, "Trinchador");
        addItem(ModItems.orage, "Tormenta");
        addItem(ModItems.tourbillon, "Torbellino");
        addItem(ModItems.tempete, "Tempestad");
        addItem(ModItems.carmin, "Carmín");
        addItem(ModItems.meteore, "Meteoro");
        addItem(ModItems.etoile, "Estrella");
        addItem(ModItems.irregulier, "Irregular");
        addItem(ModItems.dissonance, "Disonancia");
        addItem(ModItems.eruption, "Erupción");
        addItem(ModItems.soleilCouchant, "Puesta de Sol");
        addItem(ModItems.indigo, "índigo");
        addItem(ModItems.vague, "Oleaje");
        addItem(ModItems.deluge, "Diluvio");
        addItem(ModItems.rafale, "Ráfaga");
        addItem(ModItems.typhon, "Tifón");
        addItem(ModItems.extirpeur, "Extripador");
        addItem(ModItems.croixDuSud, "Cruz del Sur");
        addItem(ModItems.lumineuse, "Luminosa");
        addItem(ModItems.clairDeLune, "Claro de Luna");
        addItem(ModItems.volDeNuit, "Vuelo Nocturno");
        addItem(ModItems.foudre, "Rayo");
        addItem(ModItems.demoiselle, "Damisela");
        addItem(ModItems.ampoule, "Bombilla");

        //Entities
        addEntityType(ModEntities.TYPE_BLAST_BLOX,"Bloque Explosivo Prendido");
        addEntityType(ModEntities.TYPE_PAIR_BLOX, "Bloque Emparejado");
        addEntityType(ModEntities.TYPE_GUMMI_PIECE, "Pieza Gummi");
        addEntityType(ModEntities.TYPE_GUMMI_ENEMY, "Nave Sincorazón");

        addEntityType(ModEntities.TYPE_BLIZZARD, "Hielo");
        addEntityType(ModEntities.TYPE_FIRE, "Piro");
        addEntityType(ModEntities.TYPE_THUNDER, "Electro");
        addEntityType(ModEntities.TYPE_THUNDERBOLT, "Rayo Electro");
        addEntityType(ModEntities.TYPE_GRAVITY, "Gravedad");
        addEntityType(ModEntities.TYPE_MAGNET, "Magneto");
        addEntityType(ModEntities.TYPE_WATER, "Aqua");
        addEntityType(ModEntities.TYPE_KK_THROWABLE, "Chakram");
        addEntityType(ModEntities.TYPE_ORG_PORTAL, "Portal de la Organización");
        addEntityType(ModEntities.TYPE_HPORB, "Orbe de HP");
        addEntityType(ModEntities.TYPE_MPORB, "Orbe de MP");
        addEntityType(ModEntities.TYPE_DRIVEORB, "Orbe de DP");
        addEntityType(ModEntities.TYPE_MUNNY, "Platines");

        addEntityType(ModEntities.TYPE_SPAWNING_ORB, "Orbe Generador");

        addEntityType(ModEntities.TYPE_MOOGLE, "Moguri");
        addEntityType(ModEntities.TYPE_SHADOW, "Sombra");
        addEntityType(ModEntities.TYPE_MEGA_SHADOW, "MegaSombra");
        addEntityType(ModEntities.TYPE_GIGA_SHADOW, "GigaSombra");
        addEntityType(ModEntities.TYPE_DARKBALL, "Bola oscura");
        addEntityType(ModEntities.TYPE_SHADOW_GLOB, "Mole de Sombra");

        addEntityType(ModEntities.TYPE_MINUTE_BOMB, "Minuto Explosivo");
        addEntityType(ModEntities.TYPE_SKATER_BOMB, "Bomba Patinadora");
        addEntityType(ModEntities.TYPE_STORM_BOMB, "Bomba Tormentosa");
        addEntityType(ModEntities.TYPE_DETONATOR, "Detonador");

        addEntityType(ModEntities.TYPE_RED_NOCTURNE, "Nocturno Rojo");
        addEntityType(ModEntities.TYPE_BLUE_RHAPSODY, "Rapsodia Azul");
        addEntityType(ModEntities.TYPE_YELLOW_OPERA, "Ópera Amarilla");
        addEntityType(ModEntities.TYPE_GREEN_REQUIEM, "Réquiem Verde");
        addEntityType(ModEntities.TYPE_EMERALD_BLUES, "Blues Esmeralda");
        addEntityType(ModEntities.TYPE_LARGE_BODY, "Grandullón");
        addEntityType(ModEntities.TYPE_DIRE_PLANT, "Mala Hierba");
        addEntityType(ModEntities.TYPE_SOLDIER, "Soldado");
        addEntityType(ModEntities.TYPE_DESERTER, "Desertor");
        addEntityType(ModEntities.TYPE_COMMANDER, "Comandante");
        addEntityType(ModEntities.TYPE_AIR_SOLDIER, "Soldado Aéreo");
        addEntityType(ModEntities.TYPE_DEFENDER, "Defensor");
        addEntityType(ModEntities.TYPE_NEOSHADOW, "Neosombra");
        addEntityType(ModEntities.TYPE_NOVASHADOW, "Novasombra");
        addEntityType(ModEntities.TYPE_WHITE_MUSHROOM, "Seta Blanca");
        addEntityType(ModEntities.TYPE_BLACK_FUNGUS, "Hongo Negro");
        addEntityType(ModEntities.TYPE_BLOX_BUG, "Bloque de Error");

        addEntityType(ModEntities.TYPE_NOBODY_CREEPER, "Trepador");
        addEntityType(ModEntities.TYPE_DUSK, "Umbrío");
        addEntityType(ModEntities.TYPE_ASSASSIN, "Asesino");
        addEntityType(ModEntities.TYPE_DRAGOON, "Dragón");
        addEntityType(ModEntities.TYPE_MARLUXIA, "Marluxia");
        addEntityType(ModEntities.TYPE_WORLD_MARKER, "Mundo");

        addEntityType(ModEntities.TYPE_TRAINING_DUMMY, "Espantapájaros de entrenamiento");
        addEntityType(ModEntities.TYPE_MAGIC_TARGET, "Diana Mágica");
        addEntityType(ModEntities.TYPE_APPRENTICE, "Aprendiz");
        add("kingdomkeys.foreteller.ira", "Ira");
        add("kingdomkeys.foreteller.gula", "Gula");
        add("kingdomkeys.foreteller.ava", "Ava");
        add("kingdomkeys.foreteller.invi", "Invi");
        add("kingdomkeys.foreteller.aced", "Aced");
        addEntityType(ModEntities.TYPE_LIGHT_TRAINING_ORB, "Orbe de Luz");
        addEntityType(ModEntities.TYPE_DARK_TRAINING_ORB, "Orbe de Luz Sombrío");


        //Spawn eggs
        addItem(ModEntities.MOOGLE_EGG, "Generar Moguri");
        addItem(ModEntities.SHADOW_EGG, "Generar Sombra");
        addItem(ModEntities.MEGA_SHADOW_EGG, "Generar MegaSombra");
        addItem(ModEntities.GIGA_SHADOW_EGG, "Generar GigaSombra");
        addItem(ModEntities.DARKBALL_EGG, "Generar Bola oscura");
        addItem(ModEntities.SHADOW_GLOB_EGG, "Generar Mole de Sombra");

        addItem(ModEntities.LIGHT_TRAINING_ORB_EGG, "Generar Orbe de Luz");
        addItem(ModEntities.DARK_TRAINING_ORB_EGG, "Generar Orbe de Luz Sombrío");

        addItem(ModEntities.MINUTE_BOMB_EGG, "Generar Minuto Explosivo");
        addItem(ModEntities.SKATER_BOMB_EGG, "Generar Bomba Patinadora");
        addItem(ModEntities.STORM_BOMB_EGG, "Generar Bomba Tormentosa");
        addItem(ModEntities.DETONATOR_EGG, "Generar Detonador");

        addItem(ModEntities.RED_NOCTURNE_EGG, "Generar Nocturno Rojo");
        addItem(ModEntities.BLUE_RHAPSODY_EGG, "Generar Rapsodia Azul");
        addItem(ModEntities.YELLOW_OPERA_EGG, "Generar Ópera Amarilla");
        addItem(ModEntities.GREEN_REQUIEM_EGG, "Generar Réquiem Verde");
        addItem(ModEntities.EMERALD_BLUES_EGG, "Generar Blues Esmeralda");
        addItem(ModEntities.LARGE_BODY_EGG, "Generar Grandullón");
        addItem(ModEntities.DIRE_PLANT_EGG, "Generar Mala Hierba");
        addItem(ModEntities.SOLDIER_EGG, "Generar Soldado");
        addItem(ModEntities.DESERTER_EGG, "Generar Desertor");
        addItem(ModEntities.COMMANDER_EGG, "Generar Comandante");
        addItem(ModEntities.AIR_SOLDIER_EGG, "Generar Soldado Aéreo");
        addItem(ModEntities.DEFENDER_EGG, "Generar Defensor");
        addItem(ModEntities.NEOSHADOW_EGG, "Generar Neosombra");
        addItem(ModEntities.NOVASHADOW_EGG, "Generar Novasombra");
        addItem(ModEntities.WHITE_MUSHROOM_EGG, "Generar Seta Blanca");
        addItem(ModEntities.BLACK_FUNGUS_EGG, "Generar Hongo Negro");
        addItem(ModEntities.BLOX_BUG_EGG, "Generar Bloque de Error");

        addItem(ModEntities.NOBODY_CREEPER_EGG, "Generar Trepador");
        addItem(ModEntities.DUSK_EGG, "Generar Umbrío");
        addItem(ModEntities.ASSASSIN_EGG, "Generar Asesino");
        addItem(ModEntities.DRAGOON_EGG, "Generar Dragón");
        addItem(ModEntities.MARLUXIA_EGG, "Generar Marluxia");

        //Messages (above hotbar)
        add("message.magnet_blox.attract", "Modo Atracción");
        add("message.magnet_blox.repel", "Modo Repeler");
        add("message.magnet_blox.range", "El rango es: %s");
        add("message.form_unlocked", "Desbloqueado/a %s");
        add("message.chest.lock", "Usa una llave espada para bloquear el cofre");
        add("message.chest.can_be_locked", "Puede ser bloqueado con una llave espada");
        add("message.chest.locked", "Este cofre está bloqueado");
        add(Message_Chest + ".already_looted", "Ya has cogido lo que había dentro");
        add("message.chest.keyblade_set", "Has establecido tu llave espada para desbloquear este cofre");
        add("message.chest.unlocked", "El Cofre ha sido desbloqueado");
        add("message.chest.reward_set", "%s establecido como recompensa del cofre");
        add("message.pedestal.placed", "%s colocado en el pedestal");
        add("message.wayfinder.player_not_found", "Jugador %s no encontrado");
        add("message.wayfinder.in_your_party", "de tu grupo");
        add("message.wayfinder.not_in_party", "No estás en un grupo");
        add("message.wayfinder.player_not_in_party", "El jugador %s no está en tu grupo");
        add("message.wayfinder.your_wayfinder", "Este es tu siemprejuntos, dáselo a otro jugador");
        add("message.wayfinder.owner","Propietario: %s");
        add("message.wayfinder.cooldown","Recarga: %s%%");
        add("message.wayfinder.calling_for_help","%s te reclama, ¡usa su siemprejuntos!");
        add("message.wayfinder.asking_other_for_help","Llamando a %s para venir aquí");
        add("message.wayfinder.player_has_no_wayfinder","%s no tiene tu siemprejuntos encima ahora mismo");
        add("message.wayfinder.none","<Vacío>");
        add("message.wayfinder.tooltip1", "Click derecho para teletransportarte");
        add("message.wayfinder.tooltip2", "Shift + click derecho para llamar");

        add("message.recipe.already_learnt", "Receta ya aprendida para %s");
        add("message.recipe.cant_learn_yet", "Aún no puedes aprender esa receta");
        add("message.recipe.learnt", "Aprendida la receta de %s");
        add("message.recipe.no_more_to_learn", "No quedan más recetas para aprender");
        add("message.kingdomkeys.gui_toggle", "Interfaz establecida en: %s");

        //Station of awakening
        add("soa.menu.1", "Antes de poder abrir el menú.");
        add("soa.menu.2", "Debes tomar una decisión.");
        add("soa.menu.ok", "Adelante");
        add("soa.menu.cancel", "Mejor no");
        add("soa.warrior.1", "El poder del guerrero.");
        add("soa.warrior.2", "Valentía sin igual.");
        add("soa.warrior.3", "Una espada hecha para herir al prójimo.");
        add("soa.guardian.1", "El poder del guardián.");
        add("soa.guardian.2", "Bondad para ayudar a los amigos.");
        add("soa.guardian.3", "Un escudo cobarde que todo lo rechaza.");
        add("soa.mystic.1", "El poder del hechicero.");
        add("soa.mystic.2", "Fuerza interior.");
        add("soa.mystic.3", "Un bastón capaz de robarte el alma.");
        add("soa.choice.confirm", "¿Este es el poder que buscas?");
        add("soa.sacrifice.confirm", "¿Renuncias a este poder?");
        add("soa.ok", "Sí");
        add("soa.cancel", "No");
        add("soa.confirm.cancel", "Tal vez no");
        add("soa.title", "Estación del Despertar");
        add("soa.subtitle", "Descenso al Corazón");
        add("soa.choice.intro.1", "El poder está en ti.");
        add("soa.choice.intro.2", "Si le das forma...");
        add("soa.choice.intro.3", "te dará fuerza.");
        add("soa.choice.intro.4", "Elige bien.");
        add("soa.sacrifice.intro.1", "Tu camino está decidido.");
        add("soa.sacrifice.intro.2", "Ahora, ¿a qué renunciarás a cambio?");
        add("soa.reset.intro.1", "Elige con cuidado.");
        add("soa.reset.intro.2", "¿Qué forma adoptará tu poder?");
        add("soa.confirm.1", "Has elegido el");
        add("soa.confirm.warrior", "poder del guerrero.");
        add("soa.confirm.guardian", "poder del guardián.");
        add("soa.confirm.mystic", "poder del hechicero.");
        add("soa.confirm.3", "Has renunciado al");
        add("soa.confirm.5", "¿Es esta la forma que quieres eligir?");

        //Uniones
        add("soa.union.intro.1", "Cinco portadores te esperan.");
        add("soa.union.intro.2", "Uno de ellos te adiestrará.");
        add("soa.union.confirm", "¿Caminarás a su lado?");
        add("soa.union.chosen.1", "Tu unión está decidida.");
        add("soa.union.chosen.2", "El camino ya está abierto.");
        add("soa.union.switch", "¿Caminarás con ellos en su lugar?");
        add("soa.union.switched", "Tu unión ha cambiado.");
        add("soa.union.onward", "Ya has elegido. Sigue adelante, tu camino te espera.");
        add("soa.confirm.union", "Caminas junto a %s.");
        add("soa.reset.intro.3", "Si tu corazón duda, otro maestro te espera.");
        add("soa.chat.union.choice", "Las cinco uniones se fundaron después de que abandonaras la Estación del Despertar, así que no perteneces a ninguna. Hasta que te unas a una, ningún portador te hablará y no recibirás lux.");
        add("soa.chat.union.pick", "Elige a cuál acompañarás: ");
        add("kingdomkeys.union.none", "Sin unión");
        add("kingdomkeys.union.none.desc", "Ningún portador te ha reclamado.");
        add("kingdomkeys.union.unicornis", "Unicornis");
        add("kingdomkeys.union.unicornis.desc", "El liderazgo que guía con equilibrio.");
        add("kingdomkeys.union.leopardos", "Leopardos");
        add("kingdomkeys.union.leopardos.desc", "La astucia que sigue su propio camino.");
        add("kingdomkeys.union.vulpes", "Vulpes");
        add("kingdomkeys.union.vulpes.desc", "La empatía que protege lo que importa.");
        add("kingdomkeys.union.anguis", "Anguis");
        add("kingdomkeys.union.anguis.desc", "La sabiduría que observa pacientemente.");
        add("kingdomkeys.union.ursus", "Ursus");
        add("kingdomkeys.union.ursus.desc", "La fuerza que se alza por los demás.");

        add(HeartlessIntro1, "Este mundo ha sido conectado");
        add(HeartlessIntro2, "Unido a la oscuridad...");
        add(HeartlessIntro3, "Y pronto perderá la luz");

        //CO intro
        add(COIntro1, "Aquí, encontrar es perder");
        add(COIntro2, "y perder es encontrar.");
        add(COIntro3, "Así son las cosas en el Castillo del Olvido.");
        add(COIntroTitle, "Castillo del Olvido");

        add("co.criteria_greater", "Condición: Una carta de valor %s, superior o 0.");
        add("co.criteria_lesser", "Condición: Una carta de valor %s o inferior.");
        add("co.criteria_equal", "Condición: Una carta de valor 0.");
        add("co.criteria_total", "Condición: Cartas para sumar un totaL de %s o superior.");
        add("co.criteria_greater_no_zero", "Condición: Una carta de valor %s o superior.");

        add("co.available_cards", "Cartas disponibles");

        add("co.category", "CATEGORÍA");
        add("co.room_size", "TAMAÑO ESTANCIA");
        add("co.enemies", "ENEMIGOS");

        add("co.category.enemy", "ENEMIGO");
        add("co.category.status", "ESTATUS");
        add("co.category.bounty", "BOTÍN");
        add("co.category.encounter", "ENCUENTRO");
        add("co.category.special", "ESPECIAL");
        add("co.category.any", "CUALQUIERA");

        add("gui.cardpacks.title", "Pack de Cartas");
        add("co.card_pack.reveal_all", "Revelar todas");

        add("co.door_succeed","Domina las cartas y ábrete camino por el castillo. De ahora en adelante tendrás que apañártelas solo.");
        add("co.door_failed","Sujeta la carta ante ti. La puerta se abrirá y tras ella un nuevo mundo");

        add("co.encounter.wave", "Oleada");
        add("co.encounter.end", "Encuentro terminado");

        add("kingdomkeys.worldmap.no_building", "En este mundo no se puede construir");
        add("kingdomkeys.worldmap.locked", "El camino a este mundo aún no se te ha abierto");
        add("kingdomkeys.worldmap.confirm.land", "Desembarcar en %s");
        add("kingdomkeys.worldmap.confirm.launch", "Despegar de %s");
        add("kingdomkeys.worldmap.confirm.later", "Tal vez luego...");

        add("kingdomkeys.struggle.starting", "¡Empieza el Struggle...!");
        add("kingdomkeys.struggle.tournament.next_match", "Siguiente combate del torneo...");
        add("kingdomkeys.struggle.ffa.starting", "¡Empieza el todos contra todos...!");
        add("kingdomkeys.struggle.go", "¡YA!");
        add("kingdomkeys.struggle.win", "¡Has ganado!");
        add("kingdomkeys.struggle.lose", "Has perdido");
        add("kingdomkeys.struggle.chat.winner", "[Struggle] ¡El ganador del %2$s de %1$s es %3$s!");
        add("kingdomkeys.struggle.tournament.bye", "¡Pasas de ronda sin combatir!");
        add("kingdomkeys.struggle.tournament.champion", "Campeón del torneo:");
        add("kingdomkeys.struggle.tournament.round_winner", "Gana la ronda:");
        add("kingdomkeys.struggle.no_weapon", "¡Necesitas tener tu bate de Struggle en la barra de items!");
        add("kingdomkeys.struggle.tie.overtime", "¡Empate! ¡Muerte súbita!");
        add("kingdomkeys.struggle.draw", "¡Empate!");

        add(Strings.Gui_Menu_Struggle_Menu_Title, "Struggle");
        add(Strings.Gui_Menu_Struggle_Create_Title, "Empezar Struggle");
        add(Strings.Gui_Menu_Struggle_Join_Title, "Unirse a un Struggle");
        add(Strings.Gui_Menu_Struggle_Settings_Title, "Ajustes del Struggle");
        add(Strings.Gui_Menu_Struggle_Create_Button, "Crear partida");
        add(Strings.Gui_Menu_Struggle_Create_Button + ".desc", "Crea una nueva partida de Struggle en este tablero.");
        add(Strings.Gui_Menu_Struggle_Join_Button, "Unirse a partida");
        add(Strings.Gui_Menu_Struggle_Join_Button + ".desc", "Únete a la partida de Struggle que hay montada aquí.");
        add(Strings.Gui_Menu_Struggle_Settings_Button, "Ajustes del Struggle");
        add(Strings.Gui_Menu_Struggle_Settings_Button + ".desc", "Configura las esquinas de la arena, el modo y demás ajustes [Solo el dueño].");
        add(Strings.Gui_Menu_Struggle_Delete_Button, "Eliminar partida");
        add(Strings.Gui_Menu_Struggle_Delete_Button + ".desc", "Cancela y elimina esta partida por completo [Solo el dueño].");
        add(Strings.Gui_Menu_Struggle_Leave_Button, "Abandonar partida");
        add(Strings.Gui_Menu_Struggle_Leave_Button + ".desc", "Abandona la partida sin terminarla para los demás.");
        add(Strings.Gui_Menu_Struggle_Ready, "Listo");
        add(Strings.Gui_Menu_Struggle_Ready + ".desc", "Márcate como listo - la partida empieza cuando todos lo estén.");
        add(Strings.Gui_Menu_Struggle_Reason_Not_Configured, "El dueño no ha configurado las esquinas de la arena en Ajustes.");
        add(Strings.Gui_Menu_Struggle_Reason_Waiting, "Esperando a que se una al menos un jugador más.");
        add(Strings.Gui_Menu_Struggle_Cancel_Ready, "Cancelar listo");
        add(Strings.Gui_Menu_Struggle_Corners_Pos, "Esquinas (x,y,z)");
        add(Strings.Gui_Menu_Struggle_Name_And_Size, "Nombre y tamaño del Struggle");
        add(Strings.Gui_Menu_Struggle_Name, "Nombre del Struggle");
        add(Strings.Gui_Menu_Struggle_Damage_Mult, "Multiplicador de orbes (%)");
        add(Strings.Gui_Menu_Struggle_Round_Time, "Duración de la ronda (segundos)");
        add(Strings.Gui_Menu_Struggle_Starting_Score, "Orbes iniciales");
        add(Strings.Gui_Menu_Struggle_Spectator_Pos, "Zona de espectadores (x,y,z)");
        add(Strings.Gui_Menu_Struggle + ".duel", "Duelo");
        add(Strings.Gui_Menu_Struggle + ".tournament", "Torneo");
        add(Strings.Gui_Menu_Struggle + ".ffa", "Todos contra todos");

        //Biomes
        add("biome.kingdomkeys.dive_to_the_heart", "Descenso al Corazón");
        add("biome.kingdomkeys.realm_of_darkness", "Reino de la Oscuridad");
        add("biome.kingdomkeys.station_of_sorrow", "Estación del Pesar");
        add("biome.kingdomkeys.castle_oblivion", "Castillo del Olvido");
        add("biome.kingdomkeys.castle_oblivion_interior", "Interior del Castillo del Olvido");

        //Effects
        addKKEffect(ModMobEffects.FREEZE, "Hielo", "Ralentiza tu movimiento y termina causando quemadura de escarcha.");
        addKKEffect(ModMobEffects.AERO, "Aero", "Invoca un escudo de viento a tu alrededor, versiones superiores también dañan al contacto.");
        addKKEffect(ModMobEffects.STOP, "Paro", "Evita todo movimiento, todo el daño recibido se aplicará de golpe cuando el efecto termine.");
        addKKEffect(ModMobEffects.GRAVITY, "Gravedad", "Limita tu movimiento mientras estás aplastado.");
        addKKEffect(ModMobEffects.KO, "KO", "Permite a un jugador en tu grupo salvarte usando Cura o una Poción en tí.");
        addKKEffect(ModMobEffects.UNDERWORLD_CURSE, "Maldición del inframundo", "Impide usar formas de Fusión y Límites.");
        addKKEffect(ModMobEffects.ZERO_GRAVITY, "Ingravidez", "Te mantiene estacionario en el aire durante un tiempo.");
        addKKEffect(ModMobEffects.CONFUSE, "Confusión", "Invierte tu movimiento.");
        addKKEffect(ModMobEffects.MINI,"Mini","Reduce tu tamaño, vigila que no te pisen!");

        //CO Rooms
        addRoom("almighty_darkness", "Noche Cerrada");
        addRoom("bottomless_darkness", "Oscuridad Insondable");
        addRoom("black_room", "Sala Negra");
        addRoom("white_room", "Sala Blanca");
        addRoom("roulette_room", "Sala de la Ruleta");
        addRoom("feeble_darkness", "Oscuridad lánguida");
        addRoom("looming_darkness", "Tinieblas");
        addRoom("sleeping_darkness", "Oscuridad Latente");
        addRoom("teeming_darkness", "Oscuridad Total");
        addRoom("tranquil_darkness", "Oscuridad Tenue");

        addRoom("alchemic_waking", "Aula Alquímica");
        addRoom("martial_waking", "Aula Marcial");
        addRoom("sorcerous_waking", "Aula de Magia");
        addRoom("stagnant_space", "Ralentí");
        addRoom("weightless_space", "Espacio Liviano");

        addRoom("calm_bounty", "Botín Fácil");
        addRoom("false_bounty", "Falso Botín");
        addRoom("guarded_trove", "Tesoro Custodiado");
        addRoom("moments_reprieve", "Alivio Fugaz");
        addRoom("moogle_room", "Casa Moguri");
        addRoom("prosperous_repository", "Repositorio Próspero");
        addRoom("reposeful_grove", "Arboleda Serena");
        addRoom("treacherous_repository", "Repositorio Traicionero");

        addRoom("unknown_room", "Cuarto Desconocido");
        addRoom("conquerors_respite", "Reposo del Triunfador");
        addRoom("entrance_hall", "Entrada, planta %s");

        addRoom("room_of_beginnings", "Cuarto de los Comienzos");
        addRoom("room_of_guidance", "Cuarto de Guías");
        addRoom("room_of_rewards", "Cuarto de Recompensas");
        addRoom("room_of_truth", "Cuarto de la Verdad");


        //JEI
        add("jei.category.kingdomkeys.synthesis", "Síntesis de Objetos");
        add("jei.category.kingdomkeys.melding", "Síntesis de Ítems");
        add("jei.category.kingdomkeys.savepoints", "Mejoras de Puntos de Guardado");
        add("jei.category.kingdomkeys.keyblade_summon", "Invocación de Llave Espada");
        add("jei.category.kingdomkeys.synthesis.locked", "Receta no desbloqueada");
        add("jei.category.kingdomkeys.synthesis.unlocked", "Receta desbloqueada");
        add("jei.category.kingdomkeys.keyblade_summon.info", "Observa info para ver una guía básica");
        add("jei.info.kingdomkeys.moogle_projector", "Obtenido de los Moguri cuando son aplastados con un yunque. Utilizado en la Síntesis de Objetos y para subir de nivel las Llave Espada usando la Forja y depositando materiales de síntesis. Los Moguri también sirven para esto.");
        add("jei.info.kingdomkeys.organization_weapons", "Como miembro de la Organización puedes desbloquear armas desde el menú de equipamiento utilizando corazones obtenidos al derrotar enemigos, obtendrás el doble de corazones si utilizas una arma del miembro que elegiste. Invoca las armas con la tecla de invocar.");
        add("jei.info.kingdomkeys.organization_robes", "Equípate el set completo para unirte y seleccionar un miembro, sin importar a quien elijas puedes desbloquear cualquiera de las armas pero requiere que desbloquees las armas de los miembros adyacentes primero.");
        add("jei.info.kingdomkeys.proof_of_heart", "Obtenido al derrotar el Dragón, utilízalo para salir de la Organización.");
        add("jei.info.kingdomkeys.keychains", "Los llaveros pueden ser utilizados para invocar su Llave Espada correspondiente al equiparlo desde el menú de Kingdom Keys y pulsando la tecla de invocar.");
        add("jei.info.kingdomkeys.recipes", "Dropeada de los mobs y encontrada en las casas Moguri de las aldeas. Utilízalas para desbloquear recetas de síntesis.");
        add("jei.info.kingdomkeys.ghost_blox", "Aplíca una señal de redstone para conmutar la visibilidad del Bloque Fantasma y todos los adyacentes, mientras son invisibles no tienen colisión.");
        add("jei.info.kingdomkeys.danger_blox", "Similar al Cactus pero hace más daño, causa daño al contacto y cuando es golpeado. A diferencia del Cactus no tiene límite de crecimiento ni posicionamiento. Equípate unas botas para evitar el daño al andar en ellos.");
        add("jei.info.kingdomkeys.blast_blox", "Similar a la TNT pero con un mayor poder destructivo, se activa al contacto de cualquier cosa excepto una pluma en tu mano.");
        add("jei.info.kingdomkeys.bounce_blox", "Entidades que pisen este bloque rebotarán, agáchate para caer en el bloque sin rebotar.");
        add("jei.info.kingdomkeys.magnet_blox", "Atrae o empuja entidades en la dirección en la que mira. Aplica una señal de Redstone para activar, click derecho para cambiar el rango y agáchate y click derecho para cambiar entre los modos atracción y repeler.");
        add("jei.info.kingdomkeys.spell_orb", "Utilízalo para desbloquear la magia correspondiente. Una vez desbloqueada puede ser utilizada desde el menú de comandos siempre y cuando tengas suficientes PM, hasta el nivel 5 tendrás 0 PM. Se obtiene como recompensa de los Bloques de Premio.");
        add("jei.info.kingdomkeys.valor_orb", "Utilizado para desbloquear la Forma Valiente. Dicha forma dispone de un hueco para una segunda Llave Espada. Activarla requiere 3 Barras de Fusión. Obtenido como recompensa de los Bloques de Premio Raro.");
        add("jei.info.kingdomkeys.wisdom_orb", "Utilizado para desbloquear la Forma Sabia. Activarla requiere 3 Barras de Fusión. Obtenido como recompensa de los Bloques de Premio Raro.");
        add("jei.info.kingdomkeys.limit_orb", "Utilizado para desbloquear la Forma Suma. Activarla requiere 4 Barras de Fusión. Obtenido como recompensa de los Bloques de Premio Raro.");
        add("jei.info.kingdomkeys.master_orb", "Utilizado para desbloquear la Forma Maestra. Dicha forma dispone de un hueco para una segunda Llave Espada. Activarla requiere 4 Barras de Fusión. Obtenido como recompensa de los Bloques de Premio Raro.");
        add("jei.info.kingdomkeys.final_orb", "Utilizado para desbloquear la Forma Final. Dicha forma dispone de un hueco para una segunda Llave Espada. Activarla requiere 5 Barras de Fusión. Obtenido como recompensa de los Bloques de Premio Raro.");

        // Epic Fight
        add("epicfight.style.sora", "Sora");
        add("epicfight.style.roxas", "Roxas");
        add("epicfight.style.riku", "Riku");
        add("epicfight.style.terra", "Terra");
        add("epicfight.style.aqua", "Aqua");
        add("epicfight.style.ventus", "Ventus");

        add("epicfight.style.kh2_roxas_dual", "Roxas (KH2)");
        add("epicfight.style.days_roxas_dual", "Roxas (358/2 Days)");

        // Commands
        // general
        add("kingdomkeys.command.no_choice", "%s tiene que hacer una elección primero");
        add("kingdomkeys.command.player_only", "Este comando debe ejecutarlo un jugador");

        // ability
        add("kingdomkeys.command.ability.given", "Añadida la habilidad '%s' a %s");
        add("kingdomkeys.command.ability.given_permanent_self", "Se te ha dado la habilidad '%s' de forma permanente");
        add("kingdomkeys.command.ability.given_self", "Se te ha dado la habilidad '%s'");
        add("kingdomkeys.command.ability.removed", "Quitada la habilidad '%s' a %s");
        add("kingdomkeys.command.ability.removed_self", "Se te ha quitado la habilidad '%s'");
        add("kingdomkeys.command.ability.taken_all", "Quitadas todas las habilidades a %s");
        add("kingdomkeys.command.ability.taken_all_self", "Te han quitado tus habilidades");
        add("kingdomkeys.command.ability.unknown", "La habilidad '%s' no existe");

        // check
        add("kingdomkeys.command.check.checking", "Comprobando datos del jugador %s");
        add("kingdomkeys.command.check.data_null", "La PlayerData es nula para el jugador %s");
        add("kingdomkeys.command.check.player_not_found", "Jugador no encontrado %s");

        // choice
        add("kingdomkeys.command.choice.invalid", "El valor de CHOSEN o SACRIFICED no es válido");
        add("kingdomkeys.command.choice.reset_self", "Tu elección del Lugar del Despertar se ha restablecido");
        add("kingdomkeys.command.choice.same", "CHOSEN y SACRIFICED no pueden ser lo mismo");

        // convert
        add("kingdomkeys.command.convert.no_data", "No se han encontrado datos antiguos que convertir");
        add("kingdomkeys.command.convert.success", "Datos convertidos correctamente");
        add("kingdomkeys.command.convert.warning", "AVISO: este comando sobrescribe los datos de mundo y jugador de KK con los datos de KK existentes de Forge. Ejecútalo otra vez para confirmar que quieres sobrescribirlos");

        // dimension
        add("kingdomkeys.command.dimension.teleported", "%s teletransportado a la dimensión %s");
        add("kingdomkeys.command.dimension.unknown", "La dimensión '%s' no existe");

        // dp
        add("kingdomkeys.command.dp.add", "Añadidos %s DP a %s");
        add("kingdomkeys.command.dp.add_self", "Tus DP han aumentado en %s");
        add("kingdomkeys.command.dp.remove", "Quitados %s DP a %s");
        add("kingdomkeys.command.dp.remove_self", "Tus DP han disminuido en %s");
        add("kingdomkeys.command.dp.set", "DP de %s establecidos a %s");
        add("kingdomkeys.command.dp.set_self", "Tus DP se han establecido a %s");

        // drive
        add("kingdomkeys.command.drive.set", "%s de %s establecida al nivel %s");
        add("kingdomkeys.command.drive.set_self", "Tu nivel de %s ahora es %s");
        add("kingdomkeys.command.synthlevel.set", "Establecido el nivel de síntesis de %s en %s");
        add("kingdomkeys.command.synthlevel.set_self", "Tu nivel de síntesis ahora es %s");
        add("kingdomkeys.command.drive.unknown", "La forma '%s' no existe");

        // union
        add("kingdomkeys.command.union.set", "Te has unido a %s");
        add("kingdomkeys.command.union.already", "Ya perteneces a %s");
        add("kingdomkeys.command.union.org", "Quien sirve a la Organización no pertenece a ninguna unión");
        add("kingdomkeys.command.union.set_other", "%s ahora pertenece a %s");
        add("kingdomkeys.command.union.org_other", "%s sirve a la Organización y no puede pertenecer a ninguna unión");

        // exp
        add("kingdomkeys.command.exp.add", "Otorgados %s puntos de experiencia a %s");
        add("kingdomkeys.command.exp.add_self", "Tus puntos de experiencia han aumentado en %s");
        add("kingdomkeys.command.exp.set", "Puntos de experiencia de %s establecidos a %s");
        add("kingdomkeys.command.exp.set_self", "Tus puntos de experiencia ahora es %s");
        add("kingdomkeys.command.exp.set_self_abilities", "Tus puntos de experiencia ahora es %s; se te han añadido todas las habilidades que te faltaban");

        // focus
        add("kingdomkeys.command.focus.add", "Añadidos %s puntos de tino a %s");
        add("kingdomkeys.command.focus.add_self", "Tus puntos de tino han aumentado en %s");
        add("kingdomkeys.command.focus.remove", "Quitados %s puntos de tino a %s");
        add("kingdomkeys.command.focus.remove_self", "Tus puntos de tino han disminuido en %s");
        add("kingdomkeys.command.focus.set", "Puntos de tino de %s establecidos a %s");
        add("kingdomkeys.command.focus.set_self", "Tus puntos de tino se ha establecido a %s");

        // hearts
        add("kingdomkeys.command.hearts.add", "Añadidos %s corazones a %s");
        add("kingdomkeys.command.hearts.add_self", "Tus corazones han aumentado en %s");
        add("kingdomkeys.command.hearts.remove", "Quitados %s corazones a %s");
        add("kingdomkeys.command.hearts.remove_self", "Tus corazones han disminuido en %s");
        add("kingdomkeys.command.hearts.set", "Corazones de %s establecidos a %s");
        add("kingdomkeys.command.hearts.set_self", "Tus corazones se han establecido a %s");

        // level
        add("kingdomkeys.command.level.set", "Nivel de %s establecido a %s");
        add("kingdomkeys.command.level.set_self", "Tu nivel ahora es %s");

        // material
        add("kingdomkeys.command.material.given", "Dados x%s de '%s' a %s");
        add("kingdomkeys.command.material.given_all", "Dados todos los materiales a %s");
        add("kingdomkeys.command.material.given_all_self", "Te han dado todos los materiales");
        add("kingdomkeys.command.material.given_self", "Se te han dado x%s de '%s'");
        add("kingdomkeys.command.material.removed", "Quitado el material '%s' a %s");
        add("kingdomkeys.command.material.removed_self", "Se te han quitado x%s de '%s'");
        add("kingdomkeys.command.material.set", "Establecidos x%s de '%s' a %s");
        add("kingdomkeys.command.material.set_all", "Establecidos todos los materiales de %s a %s");
        add("kingdomkeys.command.material.set_all_self", "Todos tus materiales se han establecido a %s");
        add("kingdomkeys.command.material.set_self", "Tus '%s' se han establecido a x%s");
        add("kingdomkeys.command.material.taken_all", "Quitados todos los materiales a %s");
        add("kingdomkeys.command.material.taken_all_self", "Te han quitado tus materiales");
        add("kingdomkeys.command.material.unknown", "El material '%s' no existe");

        // lux
        add("kingdomkeys.command.lux.add", "Añadido %s de Lux a %s");
        add("kingdomkeys.command.lux.add_self", "Tu Lux ha aumentado en %s");
        add("kingdomkeys.command.lux.remove", "Quitado %s de Lux a %s");
        add("kingdomkeys.command.lux.remove_self", "Tu Lux ha disminuido en %s");
        add("kingdomkeys.command.story.visit", "El maestro ha venido a por %s");
        add("kingdomkeys.command.story.reset", "Olvidada la visita del maestro a %s");
        add("kingdomkeys.command.story.no_union", "%s no tiene unión de la que venga ningún maestro");
        add("kingdomkeys.command.story.no_room", "No hay sitio alrededor de %s donde ponerse el maestro");
        add("kingdomkeys.command.lux.set", "Lux de %s establecido a %s");
        add("kingdomkeys.command.lux.set_self", "Tu Lux se ha establecido a %s");

        // munny
        add("kingdomkeys.command.munny.add", "Añadidos %s platines a %s");
        add("kingdomkeys.command.munny.add_self", "Tus platines han aumentado en %s");
        add("kingdomkeys.command.munny.remove", "Quitados %s platines a %s");
        add("kingdomkeys.command.munny.remove_self", "Tus platines han disminuido en %s");
        add("kingdomkeys.command.munny.set", "Platines de %s establecidos a %s");
        add("kingdomkeys.command.munny.set_self", "Tus platines se han establecido a %s");

        // pay
        add("kingdomkeys.command.pay.not_enough", "No tienes suficientes platines (%s) para pagar a %s");
        add("kingdomkeys.command.pay.paid", "Has pagado %s platines a %s");
        add("kingdomkeys.command.pay.received", "Has recibido %s platines de %s");

        // recipe
        add("kingdomkeys.command.recipe.given", "Añadida la receta '%s' a %s");
        add("kingdomkeys.command.recipe.given_all", "Añadidas todas las recetas a %s");
        add("kingdomkeys.command.recipe.given_all_item", "Añadidas todas las recetas de objetos a %s");
        add("kingdomkeys.command.recipe.given_all_item_self", "Te han dado todas las recetas de objetos");
        add("kingdomkeys.command.recipe.given_all_keyblade", "Añadidas todas las recetas de llaves espada a %s");
        add("kingdomkeys.command.recipe.given_all_keyblade_self", "Te han dado todas las recetas de llaves espada");
        add("kingdomkeys.command.recipe.given_all_self", "Te han dado todas las recetas");
        add("kingdomkeys.command.recipe.given_self", "Se te ha dado la receta '%s'");
        add("kingdomkeys.command.recipe.removed", "Quitada la receta '%s' a %s");
        add("kingdomkeys.command.recipe.removed_self", "Se te ha quitado la receta '%s'");
        add("kingdomkeys.command.recipe.taken_all", "Quitadas todas las recetas a %s");
        add("kingdomkeys.command.recipe.taken_all_item", "Quitadas todas las recetas de objetos a %s");
        add("kingdomkeys.command.recipe.taken_all_item_self", "Te han quitado tus recetas de objetos");
        add("kingdomkeys.command.recipe.taken_all_keyblade", "Quitadas todas las recetas de llaves espada a %s");
        add("kingdomkeys.command.recipe.taken_all_keyblade_self", "Te han quitado tus recetas de llaves espada");
        add("kingdomkeys.command.recipe.taken_all_self", "Te han quitado tus recetas");
        add("kingdomkeys.command.recipe.unknown", "La receta '%s' no existe");

        // Teleporting
        add("kingdomkeys.teleport.returned_to", "Has vuelto a %s");
        add("kingdomkeys.teleport.teleported_to", "Has sido teletransportado a %s");

        // Parties
        add("kingdomkeys.party.invitation", "Has recibido una invitación para el grupo '%s'");

        // Gummi - ships, phone, hangar and blueprints
        add("kingdomkeys.gummi.hangar.area_width", "Ancho %s");
        add("kingdomkeys.gummi.hangar.area_depth", "Fondo %s");
        add("kingdomkeys.gummi.hangar.stopped_redstone", "Carga detenida por una señal de redstone");
        add("kingdomkeys.gummi.hangar.stopped_cores", "Carga detenida: hay más de un núcleo en la zona");
        add("kingdomkeys.gummi.hangar.several_ships", "Hay %s naves en la zona, deja solo una para ver sus datos");
        add("kingdomkeys.gummi.hangar.cost_value", "Coste: %s");
        add("kingdomkeys.gummi.hangar.area.off", "Off");
        add("kingdomkeys.gummi.hangar.area.odd", "Impar");
        add("kingdomkeys.gummi.hangar.area.even", "Par");
        add("kingdomkeys.gummi.hangar.area.both", "Ambos");

        // Keyblades
        add("kingdomkeys.keyblade.data_missing.desc1", "Si ves esto, el json de la llave espada falta o no se ha podido cargar");
        add("kingdomkeys.keyblade.data_missing.desc2", "Si el archivo existe, revisa la sintaxis; mira las llaves espada integradas como ejemplo");
        add("kingdomkeys.keyblade.data_missing.path", "Debería estar en data/%s/keyblades/%s.json");
        add("kingdomkeys.keyblade.data_missing.path_generic", "Debería estar en data/%s/keyblades/NOMBREDETULLAVEESPADAAQUI.json");
        add("kingdomkeys.keyblade.data_missing.title", "FALTAN LOS DATOS DE LA LLAVE ESPADA");
        add("kingdomkeys.keyblade.reach", "Alcance +%s");

        // Castle Oblivion and cards
        add("kingdomkeys.card.door.warned_you", "Te avisé; te he salvado de crashear o romper tu mundo");
        add("kingdomkeys.card.map.enemies", "Enemigos: %s");
        add("kingdomkeys.card.map.enemies_unknown", "Enemigos: ?");
        add("kingdomkeys.card.map.not_working", "TODAVÍA NO FUNCIONA");
        add("kingdomkeys.card.map.size", "Tamaño: %s");
        add("kingdomkeys.card.map.size_unknown", "Tamaño: ?");
        add("kingdomkeys.card.not_functional", "NO USAR, TODAVÍA NO FUNCIONA");
        add("kingdomkeys.castle_oblivion.name", "Castillo del Olvido");
        add("kingdomkeys.castle_oblivion.peaceful", "El Castillo del Olvido no funciona en dificultad pacífica");

        // Organization portals
        add("kingdomkeys.org_portal.belongs_to", "Este portal pertenece a %s");
        add("kingdomkeys.org_portal.yours_named", "Este es tu portal %s: %s");

        // Entities
        add("kingdomkeys.entity.nobody_of", "Incorpóreo de %s");
        add("kingdomkeys.command.heartless.turned", "%s ha caído en la oscuridad");
        add("kingdomkeys.command.heartless.restored", "%s ha encontrado su luz");
        add("kingdomkeys.command.heartless.already", "%s ya es un Sincorazón");
        add("kingdomkeys.command.heartless.not", "%s no es un Sincorazón");
        add("kingdomkeys.heartless_form.fell.intro", "Tu corazón ha caído en la oscuridad");
        add("kingdomkeys.heartless_form.fell.sub", "Encuentra su luz...");
        add("kingdomkeys.heartless_form.fell.sub_keyblade", "Una Llave Espada puede liberarlo...");
        add("kingdomkeys.heartless_form.freed.intro", "Una Llave Espada ha liberado tu corazón");
        add("kingdomkeys.heartless_form.restored.intro", "Has encontrado tu luz");
        add("kingdomkeys.heartless_form.restored.sub", "Pero tu Incorpóreo sigue en algún lugar...");
        add("kingdomkeys.heartless_form.merged.intro", "Te has fundido con tu Incorpóreo");
        add("kingdomkeys.heartless_form.merged.sub", "Ahora formas parte de la Organización XIII");
        add("kingdomkeys.memory_from_another_self.not_yours", "Este recuerdo pertenece a otra persona");
        add("kingdomkeys.memory_from_another_self.nothing_lost", "No tienes nada que recuperar");
        add("kingdomkeys.memory_from_another_self.recovered", "Recuperas lo que tu Incorpóreo se llevó");
        add("kingdomkeys.memory_from_another_self.use", "Clic derecho para recuperar lo que perdiste");
        add("kingdomkeys.memory_from_another_self.join", "Si llevas la ropa de la Organización, te convertirás en uno de sus miembros");
        add("kingdomkeys.entity.training_dummy.iframes", "Fotogramas de invencibilidad %s");

        // Generic GUI
        add("kingdomkeys.gui.hud_editor.title", "Editor de HUD");
        add("kingdomkeys.gui.config.color_picker", "Selector de color");
        add("kingdomkeys.gui.config.crown_height", "Altura de la corona");
        add("kingdomkeys.gui.config.crown_position", "Posición de corona");
        add("kingdomkeys.gui.no_options", "Sin opciones");
        add("kingdomkeys.gui.pedestal.reset", "Restablecer");
        add("kingdomkeys.gui.weapon_unlock.equip", "Equipar");
        add("kingdomkeys.gui.weapon_unlock.equipped", "Equipado");
        add("kingdomkeys.gui.weapon_unlock.unlock", "Desbloquear");
        add("kingdomkeys.gui.weapon_unlock.unlock_next", "Desbloquear y siguiente");
        add("kingdomkeys.gui.weapon_unlock.cost", "Coste en corazones: %s");
        add("kingdomkeys.gui.weapon_unlock.hearts", "Corazones actuales: %s");

        // Datapack, loading and data errors
        add("kingdomkeys.data.version_adjusted", "Tus datos se han ajustado de la versión %s a la %s; se te han corregido todas las habilidades");
        add("kingdomkeys.error.keyblade_missing_material", "Los datos de nivel de llave espada[%s] contienen material(es) que no están presentes en la etiqueta \"synthesis/materials\", no podrás mejorar esta llave espada");
        add("kingdomkeys.error.recipe_missing_material", "La receta[%s] contiene material(es) que no están presentes en la etiqueta \"synthesis/materials\", no podrás crear esta receta");
        add("kingdomkeys.error.synthesis_tag_failed", "La etiqueta de síntesis/materiales no se ha podido cargar por un datapack roto; arregla los problemas o la síntesis no funcionará. Revisa el log para ver qué falla");

        // Aviso de actualización en el menú principal
        add("kingdomkeys.update.available", "Kingdom Keys %s disponible (tienes la %s)");
        add("kingdomkeys.update.development", "Kingdom Keys %s - versión de desarrollo");
        add("kingdomkeys.update.links.title", "Kingdom Keys");
        add("kingdomkeys.update.links.body", "La versión %s ya está disponible. ¿Desde dónde quieres descargarla?");
        add("kingdomkeys.update.links.curseforge", "CurseForge");
        add("kingdomkeys.update.links.modrinth", "Modrinth");

        add(WarningInformation, "INFORMACIÓN");
        add(WarningAP, "Ese cambio te dejaría a deber %s PH de lo que gastan las habilidades que llevas equipadas. Desactiva alguna primero.");
        add(WarningSell, "Vas a vender x%s %s. ¿Estás seguro?");
        add(WarningPartyDisband, "'%s' se disolverá para todos sus miembros. No se puede deshacer.");
        add(WarningPartyLeave, "Saldrás de '%s'.");
        add(WarningPartyKick, "%s saldrá del grupo.");
        add(WarningShipOverwrite, "'%s' ya existe y se va a reemplazar, ¿estás seguro?.");
        add(WarningBlueprintOverwrite, "El plano ya tiene '%s', que se va a reemplazar, ¿estás seguro?");
        add(WarningPlateOccupied, "Ya hay una nave gummi en la plataforma, apártala primero.");
        add(WarningPlateNotClear, "La zona de construcción tiene que estar despejada para construir un plano creativo.");
        add(WarningBannedBlocks, "La estructura contiene bloques prohibidos: ");
        add(WarningNoCore, "La estructura no tiene un núcleo");
        add(WarningSingleCore, "La estructura solo puede tener un núcleo, actualmente hay ");
        add(WarningTooManyHastes, "Límite de Gummi Prisa superado: %1$s de %2$s");
        add(WarningMultiblockOutside, "Una estructura multibloque debe caber completamente dentro del área de construcción");
        add(WarningShipTooBig, "Esta Nave Gummi es demasiado grande");
        add(WarningFileUnreadable, "Ese archivo no se puede leer como Nave Gummi");
        add(WarningFileTooBig, "Esa Nave Gummi es demasiado grande para enviarla al servidor");
        add(WarningBlueprintTooBig, "Los planos son demasiado grandes para este hangar");
        add(WarningStockFull, "Tienes el inventario lleno");
        add(WarningStruggleRange, "La arena debe estar a menos de %s bloques de su tablón");
    }
}
