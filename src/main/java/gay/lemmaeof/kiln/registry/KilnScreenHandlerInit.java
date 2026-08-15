package gay.lemmaeof.kiln.registry;

import net.fabricmc.fabric.api.screenhandler.v1.ScreenHandlerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import gay.lemmaeof.kiln.Kiln;
import gay.lemmaeof.kiln.block.screen.KilnScreenHandler;
import gay.lemmaeof.kiln.config.KilnModConfig;

public class KilnScreenHandlerInit {
    public static final MenuType<KilnScreenHandler> KILN_SCREEN_HANDLER = ScreenHandlerRegistry.registerSimple(new ResourceLocation(Kiln.MODID, "kiln"), KilnScreenHandler::new);

    public static void loadScreens() {
        if(KilnModConfig.get().debugMode) {
            Kiln.LOGGER.info("Kiln Common: Registry - Screen Handlers Registered");
        }
    }
}
