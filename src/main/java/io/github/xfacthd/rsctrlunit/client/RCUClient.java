package io.github.xfacthd.rsctrlunit.client;

import com.mojang.serialization.MapCodec;
import io.github.xfacthd.rsctrlunit.RedstoneControllerUnit;
import io.github.xfacthd.rsctrlunit.client.model.UnbakedControllerModel;
import io.github.xfacthd.rsctrlunit.client.net.ClientNetworkHandler;
import io.github.xfacthd.rsctrlunit.client.screen.ControllerScreen;
import io.github.xfacthd.rsctrlunit.client.screen.ProgrammerScreen;
import io.github.xfacthd.rsctrlunit.client.texture.AreaMaskSource;
import io.github.xfacthd.rsctrlunit.common.RCUContent;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = RedstoneControllerUnit.MOD_ID, dist = Dist.CLIENT)
public final class RCUClient {
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(RedstoneControllerUnit.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends SpriteSource>> SPRITE_SOURCES = register(ClientRegistries.SPRITE_SOURCE_TYPE);
    private static final DeferredRegister<MapCodec<? extends CustomUnbakedBlockStateModel>> BLOCK_STATE_MODELS = register(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE);

    public RCUClient(IEventBus modBus) {
        MENU_SCREENS.register(modBus);
        SPRITE_SOURCES.register(modBus);
        BLOCK_STATE_MODELS.register(modBus);

        MENU_SCREENS.registerScreen(RCUContent.MENU_TYPE_CONTROLLER, ControllerScreen::new);
        MENU_SCREENS.registerScreen(RCUContent.MENU_TYPE_PROGRAMMER, ProgrammerScreen::new);

        SPRITE_SOURCES.register("mask", () -> AreaMaskSource.CODEC);

        BLOCK_STATE_MODELS.register("controller", () -> UnbakedControllerModel.CODEC);

        modBus.addListener(ClientNetworkHandler::onRegisterPayloadHandlers);
    }

    private static <T> DeferredRegister<T> register(ResourceKey<Registry<T>> key) {
        return DeferredRegister.create(key, RedstoneControllerUnit.MOD_ID);
    }
}
