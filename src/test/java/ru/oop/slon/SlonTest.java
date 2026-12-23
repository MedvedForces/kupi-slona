package ru.oop.slon;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SlonTest {
    @Test
    void teasesBackWithUsersOwnLine() {
        Slon slon = new Slon();

        String response = slon.respond("Привет");

        assertTrue(response.contains("\"Привет\""));
        assertTrue(response.contains("А ты купи слона!"));
    }

    @Test
    void helpCommandListsAvailableCommands() {
        Slon slon = new Slon();

        String help = slon.respond("\\help");

        assertTrue(help.contains("\\help"));
        assertTrue(help.contains("\\exit"));
        assertFalse(help.equals(slon.greeting()));
    }

    @Test
    void exitCommandIsRecognized() {
        Slon slon = new Slon();

        assertTrue(slon.isExitCommand("\\exit"));
        assertFalse(slon.isExitCommand("Привет"));
    }
}
