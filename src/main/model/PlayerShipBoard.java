package model;

import java.util.ArrayList;

// board for player's own ships and opponent's attack markers
public class PlayerShipBoard extends Board {

    // constructs an board with ships in positions specified in default shiplist
    public PlayerShipBoard() {
        // stub
    }

    // REQUIRES: 0 <= c.getX() <= MAX_BOARD_SIZE && 0 <= c.getY() <= MAX_BOARD_SIZE
    // MODIFIES: this
    // EFFECTS: Returns true if hits a ship and puts a hit marker on that square
    //          Returns false if c does not hit a ship and places a miss marker on that square
    public boolean receiveAttack(Coordinate c) {
        return false; // stub
    }

    // REQUIRES: shipList MUST contain ONE AND ONLY ONE ship with the name shipName
    // MODIFIES: this
    // EFFECTS: changes the ship in shipList with shipName's coordinates/occupied squares.
    //           - returns true if the ship is moved successfully, false otherwise
    public boolean moveShip(String shipName, ArrayList<Coordinate> newCoords) {
        return false; //stub
    }

    // EFFECTS: returns arraylist of all sunk ships in the order they were sunk
    public ArrayList<Ship> getSunkShips() {
        return new ArrayList<Ship>(); //stub
    }

    // EFFECTS: returns all ships that have not been sunk
    public ArrayList<Ship> getRemainingShips() {
        return new ArrayList<Ship>();
    }

    // EFFECTS: returns true if all ships in shipList have been sunk
    public boolean defeated() {
        return false; // stub
    }

}
