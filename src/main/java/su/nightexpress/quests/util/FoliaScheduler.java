package su.nightexpress.quests.util;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.TimeUnit;

public class FoliaScheduler {

    private final Plugin plugin;

    public FoliaScheduler(@NotNull Plugin plugin) {
        this.plugin = plugin;
    }

    public void runGlobal(@NotNull Runnable runnable) {
        this.plugin.getServer().getGlobalRegionScheduler().run(this.plugin, task -> runnable.run());
    }

    public void runGlobalLater(@NotNull Runnable runnable, long delayTicks) {
        this.plugin.getServer().getGlobalRegionScheduler().runDelayed(this.plugin, task -> runnable.run(), Math.max(1L, delayTicks));
    }

    public ScheduledTask runGlobalTimer(@NotNull Runnable runnable, long delayTicks, long periodTicks) {
        return this.plugin.getServer().getGlobalRegionScheduler().runAtFixedRate(this.plugin, task -> runnable.run(), delayTicks, periodTicks);
    }

    public void runAsync(@NotNull Runnable runnable) {
        this.plugin.getServer().getAsyncScheduler().runNow(this.plugin, task -> runnable.run());
    }

    public void runAsyncLater(@NotNull Runnable runnable, long delayTicks) {
        long delayMillis = Math.max(1L, delayTicks) * 50L;
        this.plugin.getServer().getAsyncScheduler().runDelayed(this.plugin, task -> runnable.run(), delayMillis, TimeUnit.MILLISECONDS);
    }

    public ScheduledTask runAsyncTimer(@NotNull Runnable runnable, long delayTicks, long periodTicks) {
        long delayMillis = Math.max(1L, delayTicks) * 50L;
        long periodMillis = Math.max(1L, periodTicks) * 50L;
        return this.plugin.getServer().getAsyncScheduler().runAtFixedRate(this.plugin, task -> runnable.run(), delayMillis, periodMillis, TimeUnit.MILLISECONDS);
    }

    public void runRegion(@NotNull Location location, @NotNull Runnable runnable) {
        this.plugin.getServer().getRegionScheduler().run(this.plugin, location, task -> runnable.run());
    }

    public void runRegionNextTick(@NotNull Location location, @NotNull Runnable runnable) {
        this.plugin.getServer().getRegionScheduler().runDelayed(this.plugin, location, task -> runnable.run(), 1L);
    }

    public void runEntity(@NotNull Entity entity, @NotNull Runnable runnable) {
        entity.getScheduler().run(this.plugin, task -> runnable.run(), null);
    }

    public void runEntityNextTick(@NotNull Entity entity, @NotNull Runnable runnable) {
        entity.getScheduler().runDelayed(this.plugin, task -> runnable.run(), null, 1L);
    }

    public void cancel(@NotNull ScheduledTask task) {
        task.cancel();
    }

    public void cancelAll() {
        this.plugin.getServer().getGlobalRegionScheduler().cancelTasks(this.plugin);
        this.plugin.getServer().getAsyncScheduler().cancelTasks(this.plugin);
    }
}
