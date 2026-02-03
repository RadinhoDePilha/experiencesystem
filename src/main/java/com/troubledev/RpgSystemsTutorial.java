package com.troubledev;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import  com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.troubledev.components.PlayerRPGComponent;
import com.troubledev.level.XPTable;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class RpgSystemsTutorial {

    public RpgSystemsTutorial(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        var registry = getEntityStoreRegistry();

        var rpgType = registry.registerComponent(
                PlayerRPGComponent.class,
                "MiniRPG_PlayerData",
                PlayerRPGComponent.CODEC
        );
        PlayerRPGComponent.setComponentType(rpgType);

        registry.registerSystem(new XPGainSystem());
        registry.registerSystem(new )
    }
}
