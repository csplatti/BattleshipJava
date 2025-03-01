package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestPlayerShipBoard {
    PlayerShipBoard testPlayerShipBoard;

    ArrayList<ArrayList<GamePiece>> defaultGameBoard;
    ArrayList<Ship> defaultShipList;

    Ship carrier;
    Ship cruiser;
    Ship submarine;
    Ship destroyer;
    Ship battleship;

    @BeforeEach
    void setup() {
        testPlayerShipBoard = new PlayerShipBoard();

        fillDefaultShipList();
        fillDefaultGameBoard();
    }

    @Test
    void testConstructor() {
        assertTrue(defaultGameBoard.equals(testPlayerShipBoard.getGameArray()));

        for (int i = 0; i < defaultShipList.size(); i++) {
            assertTrue(defaultShipList.get(i).equalsShip(testPlayerShipBoard.getRemainingShips().get(i)));
        }
        assertTrue(testPlayerShipBoard.getSunkShips().isEmpty());
    }

    // placePieceAtCoord tests
    @Test
    void testPlaceHitPieceAtShipCoord() {
        Coordinate c = new Coordinate(1, 2);
        assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));

        assertTrue(testPlayerShipBoard.placePieceAtCoord(c, GamePiece.HIT));
        assertEquals(GamePiece.HIT, testPlayerShipBoard.getPieceAtCoord(c));
    }

    @Test
    void testPlaceHitPieceAtNonShipCoord() {
        Coordinate c = new Coordinate(2, 1);
        assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));

        assertFalse(testPlayerShipBoard.placePieceAtCoord(c, GamePiece.HIT));
        assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));
    }

    @Test
    void testPlaceMissPieceAtNonShipCoord() {
        Coordinate c = new Coordinate(2, 5);
        assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));

        assertTrue(testPlayerShipBoard.placePieceAtCoord(c, GamePiece.MISS));

        assertEquals(GamePiece.MISS, testPlayerShipBoard.getPieceAtCoord(c));
    }

    @Test
    void testPlaceMissPieceAtShipCoord() {
        Coordinate c = new Coordinate(7, 1);
        assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));

        assertFalse(testPlayerShipBoard.placePieceAtCoord(c, GamePiece.MISS));

        assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));
    }

    // receiveAttack tests
    @Test
    void testReceiveAttackHit() {
        Coordinate c = new Coordinate(6, 8);
        assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));

        assertTrue(testPlayerShipBoard.receiveAttack(c));

        assertEquals(GamePiece.HIT, testPlayerShipBoard.getPieceAtCoord(c));
    }

    @Test
    void testReceiveAttackMiss() {
        Coordinate c = new Coordinate(5, 7);
        assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));

        assertFalse(testPlayerShipBoard.receiveAttack(c));

        assertEquals(GamePiece.MISS, testPlayerShipBoard.getPieceAtCoord(c));
    }

    // moveShip tests
    @Test
    void testMoveShipToParallelPosition() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        Coordinate c1 = new Coordinate(9, 4);
        Coordinate c2 = new Coordinate(9, 5);
        Coordinate c3 = new Coordinate(9, 6);
        Coordinate c4 = new Coordinate(9, 7);
        Coordinate c5 = new Coordinate(9, 8);

        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);
        newCoords.add(c4);
        newCoords.add(c5);

        // checks that where the carrier ship will be moved is empty
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));
        }

        ArrayList<Coordinate> originalCoords = new ArrayList<Coordinate>();

        // gets coordinates of Carrier ship
        for (Ship s : defaultShipList) {
            if (s.getName().equals("Carrier")) {
                originalCoords = s.getOccupiedSquares();
                break;
            }
        }

        assertEquals(newCoords.size(), originalCoords.size());

        // checks that carrier ship is in the expected position
        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));
        }

        // verifies that carrier ship is moved successfully to new coords
        assertTrue(testPlayerShipBoard.moveShip("Carrier", newCoords));

        // verifies that carrier ship is at new coords
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));
        }

        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));
        }

        ArrayList<Coordinate> currentCoords = new ArrayList<Coordinate>();
        // gets current coordinates of cruiser ship
        for (Ship s : testPlayerShipBoard.getRemainingShips()) {
            if (s.getName().equals("Carrier")) {
                currentCoords = s.getOccupiedSquares();
                break;
            }
        }

        // verifies that cruiser coords references newCoords array
        assertEquals(newCoords, currentCoords);

        // verifies that cruiser ship object updated its coords (by value);
        for (Coordinate p1 : newCoords) {
            boolean foundCoord = false;
            for (Coordinate p2 : currentCoords) {
                if (p1.getPosX() == p2.getPosX() && p1.getPosY() == p2.getPosY()) {
                    foundCoord = true;
                    break;
                }
            }
            assertTrue(foundCoord);
        }
    }

    @Test
    void testMoveShipToPerpindicularPosition() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        Coordinate c1 = new Coordinate(6, 7);
        Coordinate c2 = new Coordinate(7, 5);
        Coordinate c3 = new Coordinate(8, 5);

        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);

        // checks that where the cruiser ship will be moved is empty
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));
        }

        ArrayList<Coordinate> originalCoords = new ArrayList<Coordinate>();

        // gets coordinates of cruiser ship
        for (Ship s : defaultShipList) {
            if (s.getName().equals("Cruiser")) {
                originalCoords = s.getOccupiedSquares();
                break;
            }
        }

        // checks that cruiser ship is in the expected position
        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));
        }

        // verifies that cruiser ship is moved successfully to new coords
        assertTrue(testPlayerShipBoard.moveShip("Cruiser", newCoords));

        // verifies that cruiser ship is at new coords
        for (Coordinate c : newCoords) {
            assertEquals(GamePiece.SHIP, testPlayerShipBoard.getPieceAtCoord(c));
        }

        for (Coordinate c : originalCoords) {
            assertEquals(GamePiece.EMPTY, testPlayerShipBoard.getPieceAtCoord(c));
        }

        ArrayList<Coordinate> currentCoords = new ArrayList<Coordinate>();
        // gets current coordinates of cruiser ship
        for (Ship s : testPlayerShipBoard.getRemainingShips()) {
            if (s.getName().equals("Cruiser")) {
                currentCoords = s.getOccupiedSquares();
                break;
            }
        }

        // verifies that cruiser coords references newCoords array
        assertEquals(newCoords, currentCoords);

        // verifies that cruiser ship object updated its coords (by value);
        for (Coordinate p1 : newCoords) {
            boolean foundCoord = false;
            for (Coordinate p2 : currentCoords) {
                if (p1.getPosX() == p2.getPosX() && p1.getPosY() == p2.getPosY()) {
                    foundCoord = true;
                    break;
                }
            }
            assertTrue(foundCoord);
        }
    }

    // getSunkShips tests
    @Test
    void testGetSunkShipsNoSunkShipsNoHits() {
        assertTrue(testPlayerShipBoard.getSunkShips().isEmpty());
    }

    @Test
    void testGetSunkShipsNoSunkShipsSomeHits() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(7, 1)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 2)));

        assertTrue(testPlayerShipBoard.getSunkShips().isEmpty());
    }

    @Test
    void testGetSunkShipsSomeSunkShips() {
        sinkSubmarine();
        sinkBattleship();

        assertFalse(testPlayerShipBoard.getSunkShips().isEmpty());
        assertEquals(2, testPlayerShipBoard.getSunkShips().size());

        assertEquals("Submarine", testPlayerShipBoard.getSunkShips().get(0).getName());
        assertEquals("Battleship", testPlayerShipBoard.getSunkShips().get(1).getName());
    }

    @Test
    void testGetSunkShipsAllSunkShips() {
        sinkAllShips();

        ArrayList<Ship> sunkShips = testPlayerShipBoard.getSunkShips();

        assertEquals(5, sunkShips.size());

        assertEquals("Submarine", sunkShips.get(0).getName());
        assertEquals("Battleship", sunkShips.get(1).getName());
        assertEquals("Destroyer", sunkShips.get(2).getName());
        assertEquals("Carrier", sunkShips.get(3).getName());
        assertEquals("Cruiser", sunkShips.get(4).getName());
    }

    // defeated tests
    @Test
    void testDefeatedWhenNotDefeatedNoShipsSunk() {
        assertFalse(testPlayerShipBoard.defeated());
    }

    @Test
    void testDefeatedWhenNotDefeatedSomeShipsSunk() {
        sinkSubmarine();
        sinkBattleship();

        assertFalse(testPlayerShipBoard.defeated());
    }

    @Test
    void testDefeatedWhenDefeated() {
        sinkAllShips();

        assertTrue(testPlayerShipBoard.defeated());
    }

    // helper methods
    void sinkAllShips() {
        sinkSubmarine();
        sinkBattleship();
        sinkDestroyer();
        sinkCarrier();
        sinkCruiser();
    }

    void sinkBattleship() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(3, 3)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(4, 3)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(5, 3)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(6, 3)));
    }

    void sinkSubmarine() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(6, 8)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(7, 8)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(8, 8)));
    }

    void sinkDestroyer() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(7, 1)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(8, 1)));
    }

    void sinkCarrier() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 2)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 3)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 4)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 5)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(1, 6)));
    }

    void sinkCruiser() {
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(4, 5)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(4, 6)));
        assertTrue(testPlayerShipBoard.receiveAttack(new Coordinate(4, 7)));
    }

    // Setup Methods
    void initShips() {
        initDestroyerShip();
        initBattleshipShip();
        initCruiserShip();
        initCarrierShip();
        initSubmarineShip();
    }

    void initCarrierShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(1, 2));
        coords.add(new Coordinate(1, 3));
        coords.add(new Coordinate(1, 4));
        coords.add(new Coordinate(1, 5));
        coords.add(new Coordinate(1, 6));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        carrier = new Ship("Carrier", coords);

    }

    void initCruiserShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(4, 5));
        coords.add(new Coordinate(4, 6));
        coords.add(new Coordinate(4, 7));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        cruiser = new Ship("Cruiser", coords);
    }

    void initSubmarineShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(6, 8));
        coords.add(new Coordinate(7, 8));
        coords.add(new Coordinate(8, 8));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        submarine = new Ship("Submarine", coords);

    }

    void initDestroyerShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(7, 1));
        coords.add(new Coordinate(8, 1));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        destroyer = new Ship("Destroyer", coords);
    }

    void initBattleshipShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(3, 3));
        coords.add(new Coordinate(4, 3));
        coords.add(new Coordinate(5, 3));
        coords.add(new Coordinate(6, 3));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        battleship = new Ship("Battleship", coords);
    }

    void fillDefaultShipList() {
        defaultShipList = new ArrayList<Ship>();
        initShips();
        defaultShipList.add(destroyer);
        defaultShipList.add(battleship);
        defaultShipList.add(cruiser);
        defaultShipList.add(carrier);
        defaultShipList.add(submarine);
    }

    void fillDefaultGameBoard() {
        defaultGameBoard = new ArrayList<ArrayList<GamePiece>>();

        for (int i = 0; i < 10; i++) {
            ArrayList<GamePiece> nextRow = new ArrayList<GamePiece>();
            for (int j = 0; j < 10; j++) {
                nextRow.add(GamePiece.EMPTY);
            }
            defaultGameBoard.add(nextRow);
        }

        for (Ship s : defaultShipList) {
            for (Coordinate c : s.getOccupiedSquares()) {
                defaultGameBoard.get(c.getPosY()).set(c.getPosX(), GamePiece.SHIP);
            }
        }
    }

    void printBoard(ArrayList<ArrayList<GamePiece>> board) {
        for (ArrayList<GamePiece> arr : board) {
            for (GamePiece p : arr) {
                System.out.print(p.name() + " ");
            }
            System.out.println();
        }
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/playerShipBoardTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testPlayerShipBoard.toJson());
        writer.close();
    }
}
