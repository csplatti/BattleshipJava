package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestShip {
    Ship testShip1;
    Ship testShip2;

    Coordinate p11;
    Coordinate p12;
    Coordinate p13;

    Coordinate p21;
    Coordinate p22;

    ArrayList<Coordinate> shipOneCoordList;
    ArrayList<Coordinate> shipTwoCoordList;

    @BeforeEach
    void runBefore() {
        p11 = new Coordinate(5, 3);
        p12 = new Coordinate(5, 4);
        p13 = new Coordinate(5, 5);

        p21 = new Coordinate(9, 8);
        p21 = new Coordinate(10, 8);

        shipOneCoordList = new ArrayList<Coordinate>();
        shipOneCoordList.add(p11);
        shipOneCoordList.add(p12);
        shipOneCoordList.add(p13);

        shipTwoCoordList = new ArrayList<Coordinate>();
        shipTwoCoordList.add(p21);
        shipTwoCoordList.add(p22);

        testShip1 = new Ship("destroyer", shipOneCoordList);
        testShip2 = new Ship("short", shipTwoCoordList);
    }

    @Test
    void testConstructor() {
        assertEquals("destroyer", testShip1.getName());
        assertEquals("short", testShip2.getName());

        assertEquals(3, testShip1.getOccupiedSquares().size());
        assertEquals(2, testShip2.getOccupiedSquares().size());
    }

    @Test
    void moveShipParallelOrientation() {
        assertEquals(shipOneCoordList, testShip1.getOccupiedSquares());

        Coordinate c1 = new Coordinate(3, 1);
        Coordinate c2 = new Coordinate(3, 2);
        Coordinate c3 = new Coordinate(3, 3);

        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        newCoords.add(c1);
        newCoords.add(c2);
        newCoords.add(c3);

        testShip1.moveShip(newCoords);

        assertEquals(newCoords, testShip1.getOccupiedSquares());
    }

    @Test
    void moveShipPerpindicularOrientation() {
        assertEquals(shipTwoCoordList, testShip2.getOccupiedSquares());

        Coordinate c1 = new Coordinate(5, 1);
        Coordinate c2 = new Coordinate(5, 2);

        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        newCoords.add(c1);
        newCoords.add(c2);

        testShip2.moveShip(newCoords);

        assertEquals(newCoords, testShip2.getOccupiedSquares());
    }

    @Test
    void testShipEqualsTrue() {
        ArrayList<Coordinate> coordList1 = new ArrayList<Coordinate>();
        ArrayList<Coordinate> coordList2 = new ArrayList<Coordinate>();

        Coordinate p11 = new Coordinate(1, 3);
        Coordinate p12 = new Coordinate(2, 3);

        Coordinate p21 = new Coordinate(1, 3);
        Coordinate p22 = new Coordinate(2, 3);

        coordList1.add(p11);
        coordList1.add(p12);

        coordList2.add(p21);
        coordList2.add(p22);

        Ship s1 = new Ship("S1", coordList1);
        Ship s2 = new Ship("S1", coordList2);

        assertTrue(s1.equalsShip(s2));
        assertTrue(s2.equalsShip(s1));
    }

    @Test
    void testShipEqualsFalseDiffName() {
        ArrayList<Coordinate> coordList1 = new ArrayList<Coordinate>();
        ArrayList<Coordinate> coordList2 = new ArrayList<Coordinate>();

        Coordinate p11 = new Coordinate(5, 3);
        Coordinate p12 = new Coordinate(5, 2);

        Coordinate p21 = new Coordinate(4, 8);
        Coordinate p22 = new Coordinate(5, 8);

        coordList1.add(p11);
        coordList1.add(p12);

        coordList2.add(p21);
        coordList2.add(p22);

        Ship s1 = new Ship("s3", coordList1);
        Ship s2 = new Ship("s2", coordList2);

        assertFalse(s1.equalsShip(s2));
        assertFalse(s2.equalsShip(s1));
    }

    @Test
    void testShipEqualsFalseSameName() {
        ArrayList<Coordinate> coordList1 = new ArrayList<Coordinate>();
        ArrayList<Coordinate> coordList2 = new ArrayList<Coordinate>();

        Coordinate p11 = new Coordinate(1, 2);
        Coordinate p12 = new Coordinate(3, 2);

        Coordinate p21 = new Coordinate(5, 9);
        Coordinate p22 = new Coordinate(1, 3);

        coordList1.add(p11);
        coordList1.add(p12);

        coordList2.add(p21);
        coordList2.add(p22);

        Ship s1 = new Ship("s", coordList1);
        Ship s2 = new Ship("s", coordList2);

        assertFalse(s1.equalsShip(s2));
        assertFalse(s2.equalsShip(s1));
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/shipTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testShip1.toJson());
        writer.close();
    }
}