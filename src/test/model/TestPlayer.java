package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestPlayer {
    Player testPlayerOne;
    Player testPlayerTwo;

    ArrayList<ArrayList<GamePiece>> defaultGameBoard;
    ArrayList<Ship> defaultShipList;

    PlayerShipBoard defaultShipBoard = new PlayerShipBoard();
    PlayerAttackBoard defaultAttackBoard = new PlayerAttackBoard();

    ArrayList<ArrayList<GamePiece>> defaultShipBoardArray = defaultShipBoard.getGameArray();
    ArrayList<ArrayList<GamePiece>> defaultAttackBoardArray = defaultAttackBoard.getGameArray();
    private Coordinate c;


    @BeforeEach
    void setup() {
        testPlayerOne = new Player("John");
        testPlayerTwo = new Player("David");
    }

    @Test
    void testConstructor() {
        assertEquals("John", testPlayerOne.getName());

        assertEquals(0, testPlayerOne.getShipsSunk().size());

        ArrayList<ArrayList<GamePiece>> playerOneAttackBoard;
        playerOneAttackBoard = testPlayerOne.getAttackBoard().getGameArray();

        // check that player attackBoard is equal to expected default
        for (int i = 0; i < playerOneAttackBoard.size(); i++) {
            for (int j = 0; j < playerOneAttackBoard.get(i).size(); j++) {
                assertEquals(defaultAttackBoardArray.get(i).get(j), playerOneAttackBoard.get(i).get(j));
            }
        }

        ArrayList<ArrayList<GamePiece>> playerOneShipBoard;
        playerOneShipBoard = testPlayerOne.getShipBoard().getGameArray();

        // check that player shipBoard is equal to expected default
        for (int i = 0; i < playerOneShipBoard.size(); i++) {
            for (int j = 0; j < playerOneShipBoard.get(i).size(); j++) {
                assertEquals(playerOneShipBoard.get(i).get(j), defaultShipBoardArray.get(i).get(j));
            }
        }

        assertEquals(0, testPlayerOne.getShipBoard().getSunkShips().size());
        assertEquals(PlayerShipBoard.NUM_DEFAULT_SHIPS, testPlayerOne.getShipBoard().getRemainingShips().size());
    }

    @Test
    void testAttackOpponentHit() {
        Coordinate c = new Coordinate(3, 3);
        assertTrue(testPlayerOne.attackOpponent(testPlayerTwo, c));
        assertEquals(GamePiece.HIT, testPlayerTwo.getShipBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.HIT, testPlayerOne.getAttackBoard().getPieceAtCoord(c));
    }

    @Test
    void testAttackOpponentMiss() {
        Coordinate c = new Coordinate(5, 7);
        assertFalse(testPlayerOne.attackOpponent(testPlayerTwo, c));
        assertEquals(GamePiece.MISS, testPlayerTwo.getShipBoard().getPieceAtCoord(c));
        assertEquals(GamePiece.MISS, testPlayerOne.getAttackBoard().getPieceAtCoord(c));
    }

    @Test
    void testReceiveAttackHit() {
        c = new Coordinate(6, 8);
        assertTrue(testPlayerOne.receiveAttack(c));
        assertEquals(GamePiece.HIT, testPlayerOne.getShipBoard().getPieceAtCoord(c));
    }

    @Test
    void testReceiveAttackMiss() {
        c = new Coordinate(4, 1);
        assertFalse(testPlayerOne.receiveAttack(c));
        assertEquals(GamePiece.MISS, testPlayerOne.getShipBoard().getPieceAtCoord(c));
    }

    @Test
    void testDefeatedTrueCase() {
        sinkAllShips(testPlayerOne);

        assertEquals(PlayerShipBoard.NUM_DEFAULT_SHIPS, testPlayerOne.getShipsSunk().size());
        assertEquals(0, testPlayerOne.getRemainingShips().size());
        
        assertTrue(testPlayerOne.defeated());
    }

    @Test
    void testDefeatedFalseCaseNoneSunk() {
        assertFalse(testPlayerOne.defeated());
    }

    @Test
    void testDefeatedFalseCaseSomeSunk() {
        sinkSubmarine(testPlayerOne);
        sinkCruiser(testPlayerOne);

        assertEquals(2, testPlayerOne.getShipsSunk().size());
        assertEquals(3, testPlayerOne.getRemainingShips().size());

        assertFalse(testPlayerOne.defeated());
    }

    @Test
    void testMoveShipParallel() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        Coordinate c1 = new Coordinate(1, 0);
        Coordinate c2 = new Coordinate(2, 0);
        Coordinate c3 = new Coordinate(3, 0);

        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);


        // checks that where the cruiser ship will be moved is empty
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }

        ArrayList<Coordinate> originalCoords = new ArrayList<Coordinate>();

        // gets coordinates of cruiser ship
        for (Ship s : testPlayerOne.getShipBoard().getRemainingShips()) {
            if (s.getName().equals("Cruiser")) {
                originalCoords = s.getOccupiedSquares();
                break;
            }
        }

        // checks that cruiser ship is in the expected position
        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.SHIP, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }
        
        //verifies that cruiser ship is moved successfully to new coords
        assertTrue(testPlayerOne.getShipBoard().moveShip("Cruiser", newCoords));

        // verifies that cruiser ship is at new coords
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.SHIP, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }

        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }
    }

    @Test
    void testMoveShipPerpindicular() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        Coordinate c1 = new Coordinate(0, 5);
        Coordinate c2 = new Coordinate(0, 6);
        Coordinate c3 = new Coordinate(0, 7);

        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);


        // checks that where the cruiser ship will be moved is empty
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }

        ArrayList<Coordinate> originalCoords = new ArrayList<Coordinate>();

        // gets coordinates of cruiser ship
        for (Ship s : testPlayerOne.getShipBoard().getRemainingShips()) {
            if (s.getName().equals("Cruiser")) {
                originalCoords = s.getOccupiedSquares();
                break;
            }
        }

        // checks that cruiser ship is in the expected position
        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.SHIP, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }
        
        //verifies that cruiser ship is moved successfully to new coords
        assertTrue(testPlayerOne.getShipBoard().moveShip("Cruiser", newCoords));

        // verifies that cruiser ship is at new coords
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.SHIP, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }

        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerOne.getShipBoard().getPieceAtCoord(c));
        }
    }

    @Test
    void moveShipInvalid() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        Coordinate c1 = new Coordinate(0, 5);
        Coordinate c2 = new Coordinate(0, 6);
        Coordinate c3 = new Coordinate(0, 7);

        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);
        
        assertFalse(testPlayerOne.moveShip("Destroyer", newCoords));
    }

    // utility
    static void sinkAllShips(Player p) {
        sinkSubmarine(p);
        sinkBattleship(p);
        sinkDestroyer(p);
        sinkCarrier(p);
        sinkCruiser(p);
    }

    static void sinkBattleship(Player p) {
        assertTrue(p.receiveAttack(new Coordinate(3, 3)));
        assertTrue(p.receiveAttack(new Coordinate(4, 3)));
        assertTrue(p.receiveAttack(new Coordinate(5, 3)));
        assertTrue(p.receiveAttack(new Coordinate(6, 3)));
    }

    static void sinkSubmarine(Player p) {
        assertTrue(p.receiveAttack(new Coordinate(6, 8)));
        assertTrue(p.receiveAttack(new Coordinate(7, 8)));
        assertTrue(p.receiveAttack(new Coordinate(8, 8))); 
    }

    static void sinkDestroyer(Player p) {
        assertTrue(p.receiveAttack(new Coordinate(7, 1)));
        assertTrue(p.receiveAttack(new Coordinate(8, 1)));
    }

    static void sinkCarrier(Player p) {
        assertTrue(p.receiveAttack(new Coordinate(1, 2)));
        assertTrue(p.receiveAttack(new Coordinate(1, 3)));
        assertTrue(p.receiveAttack(new Coordinate(1, 4)));
        assertTrue(p.receiveAttack(new Coordinate(1, 5)));
        assertTrue(p.receiveAttack(new Coordinate(1, 6)));
    }

    static void sinkCruiser(Player p) {
        assertTrue(p.receiveAttack(new Coordinate(4, 5)));
        assertTrue(p.receiveAttack(new Coordinate(4, 6)));
        assertTrue(p.receiveAttack(new Coordinate(4, 7)));
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/playerTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testPlayerOne.toJson());
        writer.close();
    }
    
}
