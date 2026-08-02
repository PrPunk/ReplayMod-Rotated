package name.jschatz4.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
    // Same UUID ReplayMod derives for its camera entity:
    // UUID.nameUUIDFromBytes("ReplayModCamera".getBytes(StandardCharsets.UTF_8))
    private static final UUID REPLAYMOD_CAMERA_UUID =
            UUID.nameUUIDFromBytes("ReplayModCamera".getBytes(StandardCharsets.UTF_8));

    @Inject(method = "getInWallBlockState(Lnet/minecraft/entity/player/PlayerEntity;)Lnet/minecraft/block/BlockState;",
            at = @At("HEAD"), cancellable = true)
    private static void suppressForReplayCamera(PlayerEntity player, CallbackInfoReturnable<BlockState> info) {
        if (REPLAYMOD_CAMERA_UUID.equals(player.getUuid())) {
            info.setReturnValue(null);
        }
    }
}