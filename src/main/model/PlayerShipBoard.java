package model;

import java.util.ArrayList;

// board for player's own ships and opponent's attack markers
public class PlayerShipBoard extends Board {

    // constructs an empty board with no ships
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

    // REQUIRES: !boardLocked
    // MODIFIES: this
    // EFFECTS: places SHIP game piece on all squares occupied by ships in shipList
    public void setupShips() {
        // stub
    }

    // EFFECTS: returns true if all ships in shipList have been sunk
    public boolean defeated() {
        return false; // stub
    }

}
