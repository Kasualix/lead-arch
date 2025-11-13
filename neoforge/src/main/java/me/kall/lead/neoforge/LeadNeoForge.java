package me.kall.lead.neoforge;

import me.kall.lead.Lead;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Lead.MOD_ID)
public final class LeadNeoForge {
    public LeadNeoForge(IEventBus modBus, Dist dist, ModContainer container) {
        Lead.init();
    }
}
