package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestPlayerAttackBoard {
    PlayerAttackBoard testPlayerAttackBoard;

    @BeforeEach
    void setup() {
        testPlayerAttackBoard = new PlayerAttackBoard();
    }

    @Test
    void testConstructor() {
        ArrayList<ArrayList<GamePiece>> boardArray = testPlayerAttackBoard.getGameArray();

        for (ArrayList<GamePiece> row : boardArray) {
            for (GamePiece p : row) {
                assertEquals(GamePiece.EMPTY, p);
            }
        }
    }

    // placePieceAtCoord tests
    @Test
    void testPlaceHitAtEmptyCoord() {
        assertTrue(testPlayerAttackBoard.placePieceAtCoord(new Coordinate(5, 5), GamePiece.HIT));
    }

    @Test
    void testPlaceMissAtEmptyCoord() {
        assertTrue(testPlayerAttackBoard.placePieceAtCoord(new Coordinate(2, 9), GamePiece.MISS));
    }

    @Test
    void testPlaceHitAtOccupiedCoord() {
        assertTrue(testPlayerAttackBoard.placePieceAtCoord(new Coordinate(1, 4), GamePiece.MISS));
        assertFalse(testPlayerAttackBoard.placePieceAtCoord(new Coordinate(1, 4), GamePiece.HIT));
    }

    // getPieceAtCoord tests
    @Test
    void testGetHitPieceAtCoord() {
        Coordinate c = new Coordinate(9, 9);

        assertTrue(testPlayerAttackBoard.placePieceAtCoord(c, GamePiece.HIT));
        assertEquals(GamePiece.HIT, testPlayerAttackBoard.getPieceAtCoord(c));
    }

    @Test
    void testGetMissPieceAtCoord() {
        Coordinate c = new Coordinate(1, 4);

        assertTrue(testPlayerAttackBoard.placePieceAtCoord(c, GamePiece.MISS));
        assertEquals(GamePiece.MISS, testPlayerAttackBoard.getPieceAtCoord(c));
    }

    @Test
    void testGetEmptyPieceAtCoord() {
        Coordinate c = new Coordinate(3, 2);

        assertEquals(GamePiece.EMPTY, testPlayerAttackBoard.getPieceAtCoord(c));
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/playerAttackBoardTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testPlayerAttackBoard.toJson());
        writer.close();
    }
}
