package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestGame {
    Game testGame;

    @BeforeEach
    void setup() {
        testGame = new Game("Jerry", "Thomas");
    }

    @Test
    void testConstructor() {
        assertEquals("Jerry", testGame.getPlayerOne().getName());
        assertEquals("Thomas", testGame.getPlayerTwo().getName());

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());

        assertFalse(testGame.started());
        assertFalse(testGame.isOver());
    }

    @Test
    void testStart() {
        assertFalse(testGame.started());
        testGame.start();
        assertTrue(testGame.started());
    }

    // isOver tests
    @Test
    void isOverTrueCase() {
        TestPlayer.sinkAllShips(testGame.getPlayerOne());

        assertTrue(testGame.isOver());
    }

    @Test
    void isOverFalseCaseSomeSunk() {
        TestPlayer.sinkBattleship(testGame.getPlayerTwo());
        TestPlayer.sinkCarrier(testGame.getPlayerTwo());
        TestPlayer.sinkCarrier(testGame.getPlayerOne());
        
        assertFalse(testGame.isOver());
    }

    @Test
    void isOverFalseCaseNoneSunk() {
        assertFalse(testGame.isOver());
    }

    // playTurn tests
    @Test
    void testPlayTurnMiss() {
        Coordinate c = new Coordinate(2, 1);

        assertEquals("Game Not Started...", testGame.getWinStatus());

        assertFalse(testGame.started());
        testGame.start();
        assertTrue(testGame.started());

        assertEquals("Game Ongoing...", testGame.getWinStatus());

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());

        assertFalse(testGame.playTurn(c));

        assertEquals("Thomas", testGame.getTurnPlayer().getName());
        assertEquals("Jerry", testGame.getOpposingPlayer().getName());

        assertEquals(GamePiece.MISS, testGame.getOpposingPlayer().getAttackBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.MISS, testGame.getTurnPlayer().getShipBoard().getPieceAtCoord(c));

        assertEquals("Game Ongoing...", testGame.getWinStatus());
    }

    @Test
    void testPlayTurnHitNoSinkNotGameOver() {
        Coordinate c = new Coordinate(2, 1);

        assertEquals("Game Not Started...", testGame.getWinStatus());

        assertFalse(testGame.started());
        testGame.start();
        assertTrue(testGame.started());

        assertEquals("Game Ongoing...", testGame.getWinStatus());

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());

        assertFalse(testGame.playTurn(c));

        assertEquals("Thomas", testGame.getTurnPlayer().getName());
        assertEquals("Jerry", testGame.getOpposingPlayer().getName());

        assertEquals(GamePiece.MISS, testGame.getOpposingPlayer().getAttackBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.MISS, testGame.getTurnPlayer().getShipBoard().getPieceAtCoord(c)); 

        assertEquals("Game Ongoing...", testGame.getWinStatus());
    }

    @Test
    void testPlayTurnHitSinkNotGameOver() {
        assertEquals("Game Not Started...", testGame.getWinStatus());

        assertFalse(testGame.started());
        testGame.start();
        assertTrue(testGame.started());

        assertEquals("Game Ongoing...", testGame.getWinStatus());

        assertTrue(testGame.playTurn(new Coordinate(7, 1)));

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());

        Coordinate c = new Coordinate(8, 1);

        assertTrue(testGame.playTurn(c));

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());
        
        assertEquals(GamePiece.HIT, testGame.getTurnPlayer().getAttackBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.HIT, testGame.getOpposingPlayer().getShipBoard().getPieceAtCoord(c));

        assertEquals(1, testGame.getOpposingPlayer().getShipBoard().getSunkShips().size());
        assertEquals("Game Ongoing...", testGame.getWinStatus());
    }

    @Test
    void testPlayTurnHitGameOver() {
        TestPlayer.sinkBattleship(testGame.getPlayerTwo());
        TestPlayer.sinkCarrier(testGame.getPlayerTwo());
        TestPlayer.sinkCruiser(testGame.getPlayerTwo());
        TestPlayer.sinkSubmarine(testGame.getPlayerTwo());

        testGame.getOpposingPlayer().getShipBoard().placePieceAtCoord(new Coordinate(7,1), GamePiece.HIT);

        assertEquals("Game Not Started...", testGame.getWinStatus()); 

        assertFalse(testGame.started());
        testGame.start();
        assertTrue(testGame.started());

        assertEquals("Game Ongoing...", testGame.getWinStatus());

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());

        Coordinate c = new Coordinate(8, 1);

        assertTrue(testGame.playTurn(c));

        assertEquals("Jerry", testGame.getTurnPlayer().getName());
        assertEquals("Thomas", testGame.getOpposingPlayer().getName());
        
        assertEquals(GamePiece.HIT, testGame.getTurnPlayer().getAttackBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.HIT, testGame.getOpposingPlayer().getShipBoard().getPieceAtCoord(c));

        assertTrue(testGame.isOver());
        assertEquals("Jerry Has Won!", testGame.getWinStatus());
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
                JsonWriter writer = new JsonWriter("./data/testing/write/gameTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testGame.toJson());
        writer.close();
    }
}
