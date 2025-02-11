package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        assertEquals(5, testCoord1.getX());
        assertEquals(1, testCoord1.getY());

        assertEquals(0, testCoord2.getX());
        assertEquals(1, testCoord2.getY());

        assertEquals(5, testCoord3.getX());
        assertEquals(3, testCoord3.getY());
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
}