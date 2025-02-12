package model;

import java.util.ArrayList;

// model for a Ship; holds ship length, name, and the squares it occupies
public class Ship {

    // REQUIRES: coords must be consecutive and parallel to an axis
    // EFFECTS: creates a ship with the given name that occupies the specified coords
    public Ship(String name, ArrayList<Coordinate> coords) {
        // stub
    }

    // REQUIRES: newCoords.size() = coords.size() && all c in newCoords must be consecutive and parallel to an axis
    // MODIFIES: this
    // EFFECTS: changes the ship's coordinates to a new set of coordinates, effectively moving the ship
    // TODO: how should i approach the idea that ship sizes should not change when they are being moved?
    public void moveShip(ArrayList<Coordinate> newCoords) {
        // stub
    }

    public ArrayList<Coordinate> getCoords() {
        return new ArrayList<Coordinate>(); //stub
    }

    public String getName() {
        return ""; //stub
    }



}
