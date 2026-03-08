package org.justc2t.pulsePlugin.commands;

import dev.pulsemc.pulse.api.network.PulsePlayer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GhostEntityCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player p){
            PulsePlayer player = PulsePlayer.from(p); // Get the PulsePlayer
            Block block = p.getTargetBlockExact(5); // Get target block
            if(block == null) return false;
            player.getVirtualEntityManager().spawnEntity(block.getLocation().add(0, 1, 0), EntityType.ZOMBIE_NAUTILUS.getEntityClass()); // Spawn an entity that is visible to the player BUT is server-side also
        }
        return false;
    }
}
