package io.github.xfacthd.rsctrlunit.client.screen.widget;

import io.github.xfacthd.rsctrlunit.client.screen.ControllerScreen;
import io.github.xfacthd.rsctrlunit.common.net.payload.serverbound.ServerboundControllerActionPayload;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import java.util.function.Function;

public final class ActionButton extends Button.Plain {
    private final ControllerScreen owner;
    private final ServerboundControllerActionPayload.Action action;

    public ActionButton(Button.Builder builder, ControllerScreen owner, ServerboundControllerActionPayload.Action action) {
        super(builder);
        this.owner = owner;
        this.action = action;
    }

    @Override
    public void onPress(InputWithModifiers input) {
        ClientPacketDistributor.sendToServer(new ServerboundControllerActionPayload(owner.getMenu().containerId, action));
    }

    public static Builder builder(Component message) {
        return new Builder(message);
    }

    public static final class Builder extends Button.Builder<Builder> {
        private Builder(Component message) {
            super(message, _ -> { });
        }

        @Override
        public Button build() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Button build(Function<? super Builder, Button> builder) {
            throw new UnsupportedOperationException();
        }

        public ActionButton build(ControllerScreen owner, ServerboundControllerActionPayload.Action action) {
            return new ActionButton(this, owner, action);
        }
    }
}
