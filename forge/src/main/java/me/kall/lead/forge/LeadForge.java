package me.kall.lead.forge;

import net.minecraftforge.fml.common.Mod;

import me.kall.lead.Lead;

@Mod(Lead.MOD_ID)
public final class LeadForge {
    public LeadForge() {
        Lead.init();
    }
}
