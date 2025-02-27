package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

public class Coordinate implements Writable {
    private static final int MAX_AXIS_DISTANCE = 10;
    private int x;
    private int y;

    // REQUIRES: 0 <= x <= MAX_AXIS_DISTANCE, 0 <= y <= MAX_AXIS_DISTANCE
    // MODIFIES: this
    // EFFECTS: initializes a coordinate with specified x and y coordinates
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // REQUIRES: 0 <= c.getX() <= MAX_AXIS_DISTANCE, 
    //           0 <= c.getY() <= MAX_AXIS_DISTANCE
    //           c.getX() == this.x OR c.getY() = this.y
    // EFFECTS: Returns distance between this coordinate point and
    //          the provided coordinate point with which it shares
    //          a vertical or horizontal axis
    public int getAxisParallelDistance(Coordinate c) {
        if (this.x == c.getX()) {
            return Math.abs(this.y - c.getY());
        } else {
            return Math.abs(this.x - c.getX());
        }
    }

    // EFFECTS: return true if c.getX() == this.x && c.getY() == this.y
    public boolean equalsCoord(Coordinate c) {
        return this.x == c.getX() && this.y == c.getY();
    }

    // EFFECTS: returns true if all coordinate points in the list are colinear and parallel to the x or y axis
    public static boolean colinearAndParallelToAxis(ArrayList<Coordinate> coords) {
        Coordinate lastCoord = coords.get(0);
        for (int i = 1; i < coords.size(); i++) {
            if (!(coords.get(i).getX() == lastCoord.getX() || coords.get(i).getY() == lastCoord.getY())) {
                return false;
            }
        }
        return true;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    @Override
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }
}
