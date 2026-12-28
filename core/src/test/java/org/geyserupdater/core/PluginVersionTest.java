package org.geyserupdater.core;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class PluginVersionTest {
    @Test
    public void versionComesFromThePom() {
        String expected = System.getProperty("geyserupdater.expectedVersion");
        assertNotNull("Run through Maven so the pom version is passed in", expected);
        assertEquals(expected, PluginVersion.get());
    }
}
