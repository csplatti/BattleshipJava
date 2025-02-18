package model;

import java.util.ArrayList;

// Abstract class to be extended by both battleship game boards
//  - player's = board with their own ships and opponents attacks on them
//  - player's board to keep track of attacks on opponent
public abstract class Board {
    public static final int MAX_BOARD_SIZE = 10;
    protected ArrayList<ArrayList<GamePiece>> boardArray;

    // EFFECTS: creates an empty new board
    public Board() {
        boardArray = new ArrayList<ArrayList<GamePiece>>();
        fillDefaultGameBoard();
    }

    // MODIFIES: this
    // EFFECTS: places the game piece p at the specified coordinate
    //          - returns true if the piece is placed successfully
    //          - returns false if the place cannot be placed there
    //            - will be different depending on which of subclass the board takes on
    public abstract boolean placePieceAtCoord(Coordinate c, GamePiece p);

    // EFFECTS: returns the piece on the board at coordinate c
    public GamePiece getPieceAtCoord(Coordinate c) {
        return boardArray.get(c.getY()).get(c.getX()); // stub
    }

    // EFFECTS: returns boardArray
    public ArrayList<ArrayList<GamePiece>> getGameArray() {
        return boardArray;
    }

    // helpers
    // MODIFIES: this
    // EFFECTS: fills boardArray with empty game pieces
    void fillDefaultGameBoard() {
        boardArray = new ArrayList<ArrayList<GamePiece>>();

        for (int i = 0; i < MAX_BOARD_SIZE; i++) {
            ArrayList<GamePiece> nextRow = new ArrayList<GamePiece>();
            for (int j = 0; j < MAX_BOARD_SIZE; j++) {
                nextRow.add(GamePiece.EMPTY);
            }
            boardArray.add(nextRow);
        }
    }

}
