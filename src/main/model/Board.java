package model;

import java.util.ArrayList;

// Abstract class to be extended by both battleship game boards
//  - player's = board with their own ships and opponents attacks on them
//  - player's board to keep track of attacks on opponent
public abstract class Board {
    protected static final int MAX_BOARD_SIZE = 10;
    protected ArrayList<ArrayList<GamePiece>> boardArray;

    // EFFECTS: creates an empty new board
    public Board() {
        // stub
    }

    // REQUIRES: 0 <= p <= 2 //TODO: ask TA how I should represent the different game pieces
    // MODIFIES: this
    // EFFECTS: places the game piece p at the specified coordinate
    //          - returns true if the piece is placed successfully
    //          - returns false if the place cannot be placed there
    //            - will be different depending on which of subclass the board takes on
    public boolean placePieceAtCoord(Coordinate c, GamePiece p) {
        return false; //stub
    }

    // EFFECTS: returns the piece on the board at coordinate c
    public GamePiece getPieceAtCoord(Coordinate c) {
        return GamePiece.EMPTY; // stub
    }

    // EFFECTS: returns boardArray
    public ArrayList<ArrayList<GamePiece>> getGameArray() {
        return boardArray;
    }

}
