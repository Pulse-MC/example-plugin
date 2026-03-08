package org.justc2t.pulsePlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.justc2t.pulsePlugin.commands.GhostBlockCommand;
import org.justc2t.pulsePlugin.commands.GhostEntityCommand;

public final class PulsePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("block").setExecutor( new GhostBlockCommand());
        getCommand("entity").setExecutor( new GhostEntityCommand());
    }
}
