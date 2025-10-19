package com.techneya.config;

import org.aeonbits.owner.ConfigCache;

public class ConfigFactory {
    
    private ConfigFactory() {
        // Private constructor to prevent instantiation
    }
    
    public static FrameworkConfig getConfig() {
        return ConfigCache.getOrCreate(FrameworkConfig.class);
    }
}

