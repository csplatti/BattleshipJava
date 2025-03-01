package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Abstract class to be extended by both battleship game boards
//  - player's = board with their own ships and opponents attacks on them
//  - player's board to keep track of attacks on opponent
public abstract class Board implements Writable {
    public static final int MAX_BOARD_SIZE = 10;
    protected ArrayList<ArrayList<GamePiece>> boardArray;

    // EFFECTS: creates an empty new board
    public Board() {
        boardArray = new ArrayList<ArrayList<GamePiece>>();
        fillDefaultGameBoard();
    }

    // MODIFIES: this
    // EFFECTS: places the game piece p at the specified coordinate
    // - returns true if the piece is placed successfully
    // - returns false if the place cannot be placed there
    // - will be different depending on which of subclass the board takes on
    public abstract boolean placePieceAtCoord(Coordinate c, GamePiece p);

    // EFFECTS: returns the piece on the board at coordinate c
    public GamePiece getPieceAtCoord(Coordinate c) {
        return boardArray.get(c.getPosY()).get(c.getPosX()); // stub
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

    // CITATION: this method was templated from the thingiesToJson method from the WorkRoom class
    //           in the CPSC 210 JsonSerializableDemo Repository
    // EFFECTS: returns the board array as a 2d JSON array
    @Override
    public JSONObject toJson() {
        JSONObject jObject = new JSONObject();

        JSONArray jsonBoardArray = new JSONArray();
        for (ArrayList<GamePiece> row : boardArray) {
            JSONArray rowArray = new JSONArray();
            for (GamePiece p : row) {
                rowArray.put(p.toString());
            }
            jsonBoardArray.put(rowArray);
        }

        jObject.put("boardArray", jsonBoardArray);
        return jObject;
    }

    // EFFECTS: sets board array to provided board array
    public void setBoardArray(ArrayList<ArrayList<GamePiece>> boardArray) {
        this.boardArray = boardArray;
    }

}
