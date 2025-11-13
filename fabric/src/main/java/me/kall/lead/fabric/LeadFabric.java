package me.kall.lead.fabric;

import net.fabricmc.api.ModInitializer;

import me.kall.lead.Lead;

public final class LeadFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Lead.init();
    }
}
