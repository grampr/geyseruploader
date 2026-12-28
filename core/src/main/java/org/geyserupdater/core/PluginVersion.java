package org.geyserupdater.core;

import java.io.InputStream;
import java.util.Properties;

/**
 * The plugin's own version, written into version.properties by Maven at build time
 * from the parent pom's revision, so it never has to be edited by hand.
 */
public final class PluginVersion {
    private static final String VERSION = load();

    private PluginVersion() {}

    public static String get() {
        return VERSION;
    }

    private static String load() {
        try (InputStream in = PluginVersion.class.getResourceAsStream("version.properties")) {
            if (in == null) return "unknown";
            Properties props = new Properties();
            props.load(in);
            String value = props.getProperty("version", "").trim();
            // An unfiltered copy (e.g. running from an IDE without Maven) still holds the placeholder.
            return value.isEmpty() || value.startsWith("${") ? "unknown" : value;
        } catch (Exception ex) {
            return "unknown";
        }
    }
}
