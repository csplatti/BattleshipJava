package model;

import java.util.ArrayList;

import org.json.JSONObject;

import persistence.Writable;

// represents a player in the game battleship with their own
//  - name
//  - attack board
//  - ship board
public class Player implements Writable {
    PlayerAttackBoard attackBoard;
    PlayerShipBoard shipBoard;
    String name;

    // EFFECTS: Initializes a player with 
    //          - default PlayerAttackBoard
    //          - default PlayerShipBoard 
    //          - given name
    public Player(String name) {
        attackBoard = new PlayerAttackBoard();
        shipBoard = new PlayerShipBoard();
        this.name = name;
    }

    // MODIFIES: this, opp
    // EFFECTS: attacks the opposing player at coordinate c
    //           - returns true if the attack is a hit, adding a hit marker at coordinate c to
    //          this.attackBoard and the opponents PlayerShipBoard
    //           - returns false if the attack is a miss, adding MISS to this.attackboard and
    //          the opponent'ss PlayerShipBoard at coordinate c
    public boolean attackOpponent(Player opp, Coordinate c) {
        boolean attackHit = opp.receiveAttack(c);
        if (attackHit) { //attack is a hit
            this.attackBoard.placePieceAtCoord(c, GamePiece.HIT);
            return true;
        } else { // attack is not a hit
            this.attackBoard.placePieceAtCoord(c, GamePiece.MISS);
            return false;
        }
    }

    // REQUIRES: shipBoard.getPieceAtCoord(c) is equal to GamePiece.SHIP OR GamePiece.EMPTY
    // MODIFIES: this
    // EFFECTS: returns true if there is a ship at coordinate c and changes the square to HIT
    //          returns false otherwise and places MISS at coordinate c
    public boolean receiveAttack(Coordinate c) {
        return shipBoard.receiveAttack(c);
    }

    // EFFECTS: returns true if all player's ships have been sunk 
    //          (i.e. if shipBoard.defeated() returns true)
    public boolean defeated() {
        boolean noRemainingShips = shipBoard.getRemainingShips().isEmpty();
        if (!noRemainingShips) {
            return false;
        }

        for (Ship s : shipBoard.getSunkShips()) {
            for (Coordinate c : s.getOccupiedSquares()) {
                if (shipBoard.getPieceAtCoord(c) != GamePiece.HIT) {
                    return false;
                }
            }
        }

        return true;
    }

    // REQUIRES: coordinates in newCoords all map to a square with GamePiece.EMPTY
    // MODIFIES: this
    // EFFECTS: moves ship with the given name to the new specified coordinates
    public boolean moveShip(String shipName, ArrayList<Coordinate> newCoords) {
        return shipBoard.moveShip(shipName, newCoords);
    }


    // EFFECTS: returns the player's name
    public String getName() {
        return this.name;
    }

    // EFFECTS: returns the player's ships that have been sunk (i.e. shipBoard.getSunkShips())
    public ArrayList<Ship> getShipsSunk() {
        return shipBoard.getSunkShips();
    }

    // EFFECTS: returns the player's remaining/unsunk ships (i.e. shipBoard.getRemainingShips())
    public ArrayList<Ship> getRemainingShips() {
        return shipBoard.getRemainingShips();
    }

    // EFFECTS: returns the player's ship board
    public PlayerShipBoard getShipBoard() {
        return shipBoard;
    }

    // EFFECTS: returns the player's attack board
    public PlayerAttackBoard getAttackBoard() {
        return attackBoard;
    }

    // EFFECTS: creates a representative json object for this player
    @Override
    public JSONObject toJson() {
        JSONObject jObject = new JSONObject();

        jObject.put("name", name);
        jObject.put("attackBoard", attackBoard.toJson());
        jObject.put("shipBoard", shipBoard.toJson());

        return jObject;
    }

    // EFFECTS: sets shipBoard to the provided PlayerShipBoard
    public void setShipBoard(PlayerShipBoard psb) {
        this.shipBoard = psb;
    }

    // EFFECTS: sets attackBoard to the provided PlayerShipBoard
    public void setAttackBoard(PlayerAttackBoard pab) {
        this.attackBoard = pab;
    }

    // EFFECTS: sets name to provided name
    public void setName(String name) {
        this.name = name;
    }

}
