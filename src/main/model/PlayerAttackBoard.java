package model;

import org.json.JSONObject;

// Game board for player to track their attacks on their opponent
// Board can only have HIT, MISS, and EMPTY squares
public class PlayerAttackBoard extends Board {

    // EFFECTS: creates an emtpy PlayerAttackBoard
    public PlayerAttackBoard() {
        super();
    }

    // REQUIRES: p != SHIP && p != EMPTY
    // MODIFIES: THIS
    // EFFECTS: places the specified gamePiece p at coordinate c on gameboard
    // - returns true if the current game piece at coord c is EMPTY and
    // places the new piece at c
    // - otherwise returns false
    @Override
    public boolean placePieceAtCoord(Coordinate c, GamePiece p) {
        if (getPieceAtCoord(c).equals(GamePiece.EMPTY)) {
            boardArray.get(c.getPosY()).set(c.getPosX(), p);
            return true;
        } else {
            return false;
        }
    }

    // EFFECTS: returns the gamePiece at coordinate c on playerAttackBoard
    public GamePiece getPieceAtCoord(Coordinate c) {
        return boardArray.get(c.getPosY()).get(c.getPosX());
    }

    // EFFECTS: creates and returns a JSON object for this PlayerAttackBoard
    @Override
    public JSONObject toJson() {
        JSONObject jObject = new JSONObject();

        jObject.put("board", super.toJson());

        return jObject;
    }

}
