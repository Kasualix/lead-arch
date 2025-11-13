package me.kall.lead;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Lead {
    public static final String MOD_ID = "lead";
    public static final String MOD_NAME = "Lead";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public static void init() {
        LOGGER.info("[Lead] Loaded successfully.");
    }
}
