package model;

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
    //          - returns true if the current game piece at coord c is EMPTY and
    //          places the new piece at c
    //          - otherwise returns false
    @Override
    public boolean placePieceAtCoord(Coordinate c, GamePiece p) {
        if (getPieceAtCoord(c).equals(GamePiece.EMPTY)) {
            boardArray.get(c.getY()).set(c.getX(), p);
            return true;
        } else {
            return false;
        }
    }

    // EFFECTS: returns the gamePiece at coordinate c on playerAttackBoard
    public GamePiece getPieceAtCoord(Coordinate c) {
        return boardArray.get(c.getY()).get(c.getX());
    }

}
