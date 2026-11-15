package de.qwatrum.basketball.bossbar;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class ModStatusBar {


    private static final Map<UUID, ServerBossEvent> ACTIVE_BARS = new HashMap<>();

    public static void register() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (!ACTIVE_BARS.isEmpty()) {

                Iterator<Map.Entry<UUID, ServerBossEvent>> iterator = ACTIVE_BARS.entrySet().iterator();
                while(iterator.hasNext()) {
                    Map.Entry<UUID, ServerBossEvent> entry = iterator.next();

                    ServerBossEvent bossBar = entry.getValue();

                    float newProgess = bossBar.getProgress() - 0.1f / 20.0f;

                    if (newProgess <= 0.0f) {
                        bossBar.setProgress(0.0f);
                        bossBar.removeAllPlayers();
                        iterator.remove();
                    } else {
                        bossBar.setProgress(newProgess);
                    }
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            removeBar(handler.getPlayer());
        });
    }

    public static void startBar(ServerPlayer player, String title) {

        removeBar(player);
        ServerBossEvent bossBar = new ServerBossEvent(
                UUID.randomUUID(),
                Component.literal(title),
                BossEvent.BossBarColor.WHITE,
                BossEvent.BossBarOverlay.PROGRESS
        );

        bossBar.setProgress(1.0f);
        bossBar.addPlayer(player);

        bossBar.setDarkenScreen(false);
        bossBar.setPlayBossMusic(false);
        bossBar.setCreateWorldFog(false);

        ACTIVE_BARS.put(player.getUUID(), bossBar);
    }

    public static void removeBar(ServerPlayer player) {

        ServerBossEvent existing = ACTIVE_BARS.remove(player.getUUID());
        if (existing != null) {
            existing.removeAllPlayers();
        }
    }

    public static boolean hasBar(ServerPlayer player) {

        if (ACTIVE_BARS.containsKey(player.getUUID())) {
            return true;
        } else {
            return false;
        }
    }
}
