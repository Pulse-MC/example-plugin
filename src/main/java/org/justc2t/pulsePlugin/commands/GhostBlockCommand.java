package org.justc2t.pulsePlugin.commands;

import dev.pulsemc.pulse.api.network.PulsePlayer;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GhostBlockCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(sender instanceof Player p){
            PulsePlayer player = PulsePlayer.from(p); // Get PulsePlayer
            Block block = p.getTargetBlockExact(5);
            if(block == null) return false;
            player.getVirtualBlockManager().setBlock(block.getLocation(), Material.BEACON.createBlockData()); // Spawn a "Ghost block" at the target block position with the BlockData of a beacon
        }
        return false;
    }
}
