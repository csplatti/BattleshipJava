package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import persistence.JsonWriter;

public class TestCoordinate {
    Coordinate testCoord1;
    Coordinate testCoord2;
    Coordinate testCoord3;

    @BeforeEach
    void runBefore() {
        testCoord1 = new Coordinate(5, 1);
        testCoord2 = new Coordinate(0, 1);
        testCoord3 = new Coordinate(5, 3);
    }

    @Test
    void testConstructor() {
        assertEquals(5, testCoord1.getPosX());
        assertEquals(1, testCoord1.getPosY());

        assertEquals(0, testCoord2.getPosX());
        assertEquals(1, testCoord2.getPosY());

        assertEquals(5, testCoord3.getPosX());
        assertEquals(3, testCoord3.getPosY());
    }

    @Test
    void testVerticalDistance() {
        assertEquals(2, testCoord1.getAxisParallelDistance(testCoord3));
    }

    @Test
    void testHorizontalDistance() {
        assertEquals(5, testCoord2.getAxisParallelDistance(testCoord1));
    }

    @Test
    void testZeroDistanceSamePoint() {
        assertEquals(0, testCoord2.getAxisParallelDistance(testCoord2));
    }

    @Test
    void testColinearAndParallelToAxisTrueYAxis() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(5, 10));
        coords.add(new Coordinate(3, 10));
        coords.add(new Coordinate(7, 10));
        coords.add(new Coordinate(8, 10));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));
    }

    @Test
    void testColinearAndParallelToAxisTrueXAxis() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(1, 3));
        coords.add(new Coordinate(1, 9));
        coords.add(new Coordinate(1, 4));
        coords.add(new Coordinate(1, 1));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));
    }

    @Test
    void testColinearAndParallelToAxisFalseButColinear() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(1, 1));
        coords.add(new Coordinate(2, 2));
        coords.add(new Coordinate(3, 3));
        coords.add(new Coordinate(4, 4));

        assertFalse(Coordinate.colinearAndParallelToAxis(coords));
    }

    @Test
    void testColinearAndParallelToAxisFalseNotColinear() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(3, 8));
        coords.add(new Coordinate(1, 1));
        coords.add(new Coordinate(9, 1));
        coords.add(new Coordinate(0, 9));

        assertFalse(Coordinate.colinearAndParallelToAxis(coords));
    }

    @Test
    void testEqualsCoordTrue() {
        Coordinate p1 = new Coordinate(5, 10);
        Coordinate p2 = new Coordinate(5, 10);

        assertTrue(p1.equalsCoord(p2));
        assertTrue(p2.equalsCoord(p1));
    }

    @Test
    void testEqualsCoordXNotEqualButYEqual() {
        Coordinate p1 = new Coordinate(3, 8);
        Coordinate p2 = new Coordinate(7, 8);

        assertFalse(p1.equalsCoord(p2));
        assertFalse(p2.equalsCoord(p1));
    }

    @Test
    void testEqualsCoordYNotEqualButXEqual() {
        Coordinate p1 = new Coordinate(1, 2);
        Coordinate p2 = new Coordinate(1, 6);

        assertFalse(p1.equalsCoord(p2));
        assertFalse(p2.equalsCoord(p1));
    }

    @Test
    void testEqualsCoordNeitherComponentEqual() {
        Coordinate p1 = new Coordinate(2, 3);
        Coordinate p2 = new Coordinate(5, 7);

        assertFalse(p1.equalsCoord(p2));
        assertFalse(p2.equalsCoord(p1));
    }

    // To JSON
    @Test
    void testToJsonDoesntCrash() {
        JsonWriter writer = new JsonWriter("./data/testing/write/coordTest.json");
        try {
            writer.open();
        } catch (FileNotFoundException e) {
            System.out.println("No Such File!");
        }
        writer.writeAnyJsonObj(testCoord1.toJson());
        writer.close();
    }
}