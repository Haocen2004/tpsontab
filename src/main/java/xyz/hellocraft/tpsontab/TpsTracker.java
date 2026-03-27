package xyz.hellocraft.tpsontab;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TpsTracker {

    private static int tickCounter = 0;
    private static Component cachedFooter = null;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (++tickCounter < 20) return;
        tickCounter = 0;

        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) return;

        double mspt = calculateMspt(server);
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

    private static double calculateMspt(MinecraftServer server) {
        long sum = 0;
        int count = 0;
        for (long t : server.tickTimes) {
            if (t > 0) {
                sum += t;
                count++;
            }
        }
        if (count == 0) return -1;
        return (sum / (double) count) / 1_000_000.0;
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
