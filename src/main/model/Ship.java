package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

// model for a Ship; holds ship length, name, and the squares it occupies
public class Ship implements Writable {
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
        if (!this.name.equals(s.getName())) {
            return false;
        }

        for (Coordinate thisCoord : this.occupiedSquares) {
            boolean match = false;
            for (Coordinate paramCoord : s.getOccupiedSquares()) {
                if (thisCoord.equalsCoord(paramCoord)) {
                    match = true;
                }
            }

            if (!match) {
                return false;
            }
        }

        return true;
    }

    // MODIFIES: this
    // EFFECTS: sets occupiedSquares to newCoords
    public void setNewCoords(ArrayList<Coordinate> newCoords) {
        this.occupiedSquares = newCoords;
    }

    @Override
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

}
