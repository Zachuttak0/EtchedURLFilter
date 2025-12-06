package net.urlfilter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class URLWhitelistConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = Paths.get("config", "etchedurlfilter.json");
    private static Set<String> whitelistedUrls = new HashSet<>();
    private static boolean whitelistEnabled = true;

    public static void init() {
        loadConfig();
    }

    private static void loadConfig() {
        try {
            if (Files.exists(CONFIG_PATH)) {
                Reader reader = Files.newBufferedReader(CONFIG_PATH);
                ConfigData data = GSON.fromJson(reader, ConfigData.class);
                reader.close();
                
                if (data != null) {
                    whitelistEnabled = data.enabled;
                    whitelistedUrls = new HashSet<>(data.whitelistedUrls);
                }
                
                System.out.println("Loaded whitelist config");
            } else {
                createDefaultConfig();
            }
        } catch (IOException e) {
            System.err.println("Failed to load config: " + e.getMessage());
            createDefaultConfig();
        }
    }

    private static void createDefaultConfig() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            
            ConfigData data = new ConfigData();
            data.enabled = true;
            data.whitelistedUrls = Arrays.asList(
                "youtube.com",
                "youtu.be",
                "soundcloud.com"
            );
            
            Writer writer = Files.newBufferedWriter(CONFIG_PATH);
            GSON.toJson(data, writer);
            writer.close();
            
            whitelistEnabled = data.enabled;
            whitelistedUrls = new HashSet<>(data.whitelistedUrls);
            
            System.out.println("Created default whitelist config");
        } catch (IOException e) {
            System.err.println("Failed to create default config: " + e.getMessage());
        }
    }

    public static boolean isUrlAllowed(String url) {
        if (!whitelistEnabled) {
            return true;
        }
        
        if (url == null || url.isEmpty()) {
            return false;
        }
        
        // Check if URL contains any whitelisted domain
        for (String domain : whitelistedUrls) {
            if (url.toLowerCase().contains(domain.toLowerCase())) {
                return true;
            }
        }
        
        return false;
    }

    public static Set<String> getWhitelistedUrls() {
        return new HashSet<>(whitelistedUrls);
    }

    public static boolean isWhitelistEnabled() {
        return whitelistEnabled;
    }

    private static class ConfigData {
        boolean enabled;
        List<String> whitelistedUrls;
    }
}