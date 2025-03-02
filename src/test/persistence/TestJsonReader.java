package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Board;
import model.Coordinate;
import model.Game;
import model.GameLauncher;
import model.Player;

// Tests JsonReader Class
public class TestJsonReader {
    JsonReader testReader;
    
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            GameLauncher gl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderOnGame() {
        JsonReader reader = new JsonReader("./data/testing/read/defaultGameLauncher.json");

        GameLauncher gl;
        try {
            gl = reader.read();
        } catch (IOException e) {
            fail("Unexpected IOException Caught!");
            return;
        }

        assertEquals(1, gl.getGameList().size());
        Game g = gl.getGameList().get(0);

        assertEquals("Game Not Started...", g.getWinStatus());
        assertFalse(g.started());
        assertFalse(g.isOver());

        Player p1 = g.getPlayerOne();
        Player p2 = g.getPlayerTwo();
        assertEquals("a", p1.getName());
        assertEquals("b", p2.getName());

        assertEquals(0, p1.getShipsSunk().size());
        assertEquals(0, p2.getShipsSunk().size());

        assertEquals(5, p1.getRemainingShips().size());
        assertEquals(5, p2.getRemainingShips().size());

        Player testPlayer = new Player("test");

        assertBoardsEqual(testPlayer.getAttackBoard(), p1.getAttackBoard());
        assertBoardsEqual(testPlayer.getAttackBoard(), p2.getAttackBoard());

        assertBoardsEqual(testPlayer.getShipBoard(), p1.getShipBoard());
        assertBoardsEqual(testPlayer.getShipBoard(), p2.getShipBoard());
    }

    private void assertBoardsEqual(Board b1, Board b2) {
        for (int i = 0; i < b1.getGameArray().size(); i++) {
            for (int j = 0; j < b1.getGameArray().get(i).size(); j++) {
                Coordinate c = new Coordinate(i, j);
                assertEquals(b1.getPieceAtCoord(c), b2.getPieceAtCoord(c));
            }
        }
    }
    
}
