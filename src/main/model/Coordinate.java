package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

public class Coordinate implements Writable {
    private static final int MAX_AXIS_DISTANCE = 10;
    private int posX;
    private int posY;

    // REQUIRES: 0 <= x <= MAX_AXIS_DISTANCE, 0 <= y <= MAX_AXIS_DISTANCE
    // MODIFIES: this
    // EFFECTS: initializes a coordinate with specified x and y coordinates
    public Coordinate(int x, int y) {
        this.posX = x;
        this.posY = y;
    }

    // REQUIRES: 0 <= c.getX() <= MAX_AXIS_DISTANCE,
    // 0 <= c.getY() <= MAX_AXIS_DISTANCE
    // c.getX() == this.x OR c.getY() = this.y
    // EFFECTS: Returns distance between this coordinate point and
    // the provided coordinate point with which it shares
    // a vertical or horizontal axis
    public int getAxisParallelDistance(Coordinate c) {
        if (this.posX == c.getPosX()) {
            return Math.abs(this.posY - c.getPosY());
        } else {
            return Math.abs(this.posX - c.getPosX());
        }
    }

    // EFFECTS: return true if c.getX() == this.x && c.getY() == this.y
    public boolean equalsCoord(Coordinate c) {
        return this.posX == c.getPosX() && this.posY == c.getPosY();
    }

    // EFFECTS: returns true if all coordinate points in the list are colinear and
    // parallel to the x or y axis
    public static boolean colinearAndParallelToAxis(ArrayList<Coordinate> coords) {
        Coordinate lastCoord = coords.get(0);
        for (int i = 1; i < coords.size(); i++) {
            if (!(coords.get(i).getPosX() == lastCoord.getPosX() || coords.get(i).getPosY() == lastCoord.getPosY())) {
                return false;
            }
        }
        return true;
    }

    public int getPosX() {
        return this.posX;
    }

    public int getPosY() {
        return this.posY;
    }

    // CITATION: templated based on toJson method in thingy class in CPSC210 JsonSerializableDemo Repository
    // EFFECTS: produces a json object to represent a coordinate
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("x", posX);
        json.put("y", posY);
        return json;
    }
}
