package model;

import java.util.ArrayList;

// model for a Ship; holds ship length, name, and the squares it occupies
public class Ship {
    private String name;
    private ArrayList<Coordinate> occupiedSquares;

    // REQUIRES: coords must be consecutive and parallel to an axis
    // EFFECTS: creates a ship with the given name that occupies the specified
    // coords
    public Ship(String name, ArrayList<Coordinate> coords) {
        this.name = name;
        this.occupiedSquares = coords;
    }

    // REQUIRES: newCoords.size() = coords.size() && all c in newCoords must be
    // consecutive and parallel to an axis
    // MODIFIES: this
    // EFFECTS: changes the ship's coordinates to a new set of coordinates,
    // effectively moving the ship
    // TODO: how should i approach the idea that ship sizes should not change when
    // they are being moved?
    public void moveShip(ArrayList<Coordinate> newCoords) {
        this.occupiedSquares = newCoords;
    }

    public ArrayList<Coordinate> getOccupiedSquares() {
        return this.occupiedSquares; // stub
    }

    public String getName() {
        return this.name; // stub
    }

    // EFFECTS: produces true if the values in all fields of ship s 
    //          are equal to all of those in this ship
    public boolean equalsShip(Ship s) {
        return false; // stub
    }

}
