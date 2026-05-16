package xyz.hellocraft.tpsontab;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public class TpsTracker {

    private static int tickCounter = 0;
    private static Component cachedFooter = null;

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (++tickCounter < 20) return;
        tickCounter = 0;

        MinecraftServer server = event.getServer();

        double mspt = server.getCurrentSmoothedTickTime();
        if (mspt <= 0) return;

        double tps = Math.min(20.0, 1000.0 / mspt);
        cachedFooter = buildColoredFooter(tps, mspt);

        ClientboundTabListPacket packet = new ClientboundTabListPacket(Component.empty(), cachedFooter);
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            player.connection.send(packet);
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (cachedFooter != null && event.getEntity() instanceof ServerPlayer player) {
            player.connection.send(new ClientboundTabListPacket(Component.empty(), cachedFooter));
        }
    }

    private static Component buildColoredFooter(double tps, double mspt) {
        ChatFormatting color = ChatFormatting.GREEN;
        if (mspt >= 0.0D) {
            color = ChatFormatting.DARK_GREEN;
        }
        if (mspt >= 20.0D) {
            color = ChatFormatting.GREEN;
        }
        if (mspt >= 35.0D) {
            color = ChatFormatting.YELLOW;
        }
        if (mspt >= 45.0D) {
            color = ChatFormatting.RED;
        }
        ChatFormatting finalColor = color;

        return Component.literal("TPS: ").withStyle(style -> style.withColor(ChatFormatting.GRAY))
            .append(Component.literal("%.1f".formatted(tps)).withStyle(style -> style.withColor(finalColor)))
                .append(Component.literal(" MSPT: ").withStyle(style -> style.withColor(ChatFormatting.GRAY)))
            .append(Component.literal("%.1f".formatted(mspt)).withStyle(style -> style.withColor(finalColor)));
    }
}
