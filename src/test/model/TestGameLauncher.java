package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestGameLauncher {
    GameLauncher testLauncher;
    Game g1;
    Game g2;

    @BeforeEach
    void setup() {
        testLauncher = new GameLauncher();
        g1 = new Game("Corbin", "Jacob");
        g2 = new Game("Sora", "Joseph");
    }

    @Test
    void testConstructor() {
        assertEquals(0, testLauncher.getGameList().size());
        assertNull(testLauncher.getCurrentGame());
    }

    // test playGame
    @Test
    void testPlayFirstGame() {
        testLauncher.addNewGame(g1);

        Game g = testLauncher.playGame(0);

        assertEquals("Corbin", g.getPlayerOne().getName());
        assertEquals("Jacob", g.getPlayerTwo().getName());
    }

    @Test
    void testPlayNotFirstGame() {
        testLauncher.addNewGame(g1);
        testLauncher.addNewGame(g2);

        Game gameOne = testLauncher.playGame(1);

        assertEquals("Corbin", gameOne.getPlayerOne().getName());
        assertEquals("Jacob", gameOne.getPlayerTwo().getName());

        Game gameTwo = testLauncher.playGame(0);

        assertEquals("Sora", gameTwo.getPlayerOne().getName());
        assertEquals("Joseph", gameTwo.getPlayerTwo().getName());
    }

    // test addNewGame
    @Test
    void testAddNewGameToEmpty() {
        assertEquals(0, testLauncher.getGameList().size());

        testLauncher.addNewGame(g1);

        assertEquals(1, testLauncher.getGameList().size());

        Game g = testLauncher.getGameList().get(0);

        assertEquals("Corbin", g.getPlayerOne().getName());
        assertEquals("Jacob", g.getPlayerTwo().getName());
    }

    @Test
    void testAddNewGameToNotEmpty() {
        assertEquals(0, testLauncher.getGameList().size());

        testLauncher.addNewGame(g1);

        assertEquals(1, testLauncher.getGameList().size());

        Game gameOne = testLauncher.getGameList().get(0);

        assertEquals("Corbin", gameOne.getPlayerOne().getName());
        assertEquals("Jacob", gameOne.getPlayerTwo().getName());

        testLauncher.addNewGame(g2);

        assertEquals(2, testLauncher.getGameList().size());

        Game gameTwo = testLauncher.getGameList().get(0);

        assertEquals("Sora", gameTwo.getPlayerOne().getName());
        assertEquals("Joseph", gameTwo.getPlayerTwo().getName());
    }

    // test removeGame
    @Test
    void testRemoveOnlyGame() {
        testLauncher.addNewGame(g1);
        assertEquals(1, testLauncher.getGameList().size());

        testLauncher.removeGame(0);

        assertEquals(0, testLauncher.getGameList().size());
    }

    @Test
    void testRemoveNotOnlyGame() {
        testLauncher.addNewGame(g2);
        testLauncher.addNewGame(g1);
        assertEquals(2, testLauncher.getGameList().size());

        testLauncher.removeGame(1);

        assertEquals(1, testLauncher.getGameList().size());

        Game g = testLauncher.getGameList().get(0);

        assertEquals("Corbin", g.getPlayerOne().getName());
        assertEquals("Jacob", g.getPlayerTwo().getName());
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/gameLauncherTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testLauncher.toJson());
        writer.close();
    }
}
