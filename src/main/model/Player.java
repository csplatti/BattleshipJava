package model;

import java.util.ArrayList;

// represents a player in the game battleship with their own
//  - name
//  - attack board
//  - ship board
//  - number of ships sunk
public class Player {

    // EFFECTS: Initializes a player with 
    //          - default PlayerAttackBoard
    //          - default PlayerShipBoard 
    //          - given name
    public Player(String name) {
        // stub TODO:
    }

    // MODIFIES: this, opp
    // EFFECTS: attacks the opposing player at coordinate c
    //           - returns true if the attack is a hit, adding a hit marker at coordinate c to
    //          this.attackBoard and the opponents PlayerShipBoard
    //           - returns false if the attack is a miss, adding MISS to this.attackboard and
    //          the opponent'ss PlayerShipBoard at coordinate c
    public boolean attackOpponent(Player opp, Coordinate c) {
        return false; // stub TODO:
    }

    // MODIFIES: this
    // EFFECTS: returns true if there is a ship at coordinate c and changes the square to HIT
    //          returns false otherwise and places MISS at coordinate c
    public boolean receiveAttack(Coordinate c) {
        return false; // stub TODO:
    }

    // EFFECTS: returns true if all player's ships have been sunk 
    //          (i.e. if shipBoard.defeated() returns true)
    public boolean defeated() {
        return false; // stub TODO:
    }

    public boolean moveShip(String shipName, ArrayList<Coordinate> newCoords) {
        return false; // stub TODO:
    }


    //EFFECTS: returns the player's name
    public String getName() {
        return ""; // stub TODO:
    }

    // EFFECTS: returns the player's ships that have been sunk (i.e. shipBoard.getSunkShips())
    public ArrayList<Ship> getShipsSunk() {
        return new ArrayList<Ship>(); // stub TODO:
    }

    // EFFECTS: returns the player's remaining/unsunk ships (i.e. shipBoard.getRemainingShips())
    public ArrayList<Ship> getRemainingShips() {
        return new ArrayList<Ship>(); // stub TODO:
    }

    // EFFECTS: returns the player's ship board
    public PlayerShipBoard getShipBoard() {
        return new PlayerShipBoard(); // stub TODO:
    }

    // EFFECTS: returns the player's attack board
    public PlayerAttackBoard getAttackBoard() {
        return new PlayerAttackBoard(); // stub TODO:
    }

}
