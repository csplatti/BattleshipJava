package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

// board for player's own ships and opponent's attack markers
public class PlayerShipBoard extends Board {
    public static final int NUM_DEFAULT_SHIPS = 5;
    private ArrayList<Ship> sunkShips;
    private ArrayList<Ship> remainingShips;

    // EFFECTS: constructs a board with
    // - empty sunkShips list
    // - remainingShipsList containing
    // - destoyer (2 squares)
    // - battleship (4 squares)
    // - cruiser (3 squares)
    // - carrier (5 squars)
    // - submarine (3 squares)
    // - a boardArray with
    // - GamePiece.SHIP at all squares occupied by ships
    // - GamePiece.EMPTY everywhere else
    public PlayerShipBoard() {
        super();
        sunkShips = new ArrayList<Ship>();
        remainingShips = initDefaultShipList();

        fillBoardWithRemainingShips();
    }

    // REQUIRES: 0 <= c.getX() <= MAX_BOARD_SIZE && 0 <= c.getY() <= MAX_BOARD_SIZE
    // MODIFIES: this
    // EFFECTS: 1) Returns true if hits a ship and puts a hit marker on that square,
    // then runs
    // updateSunk method to update the sunkShips list
    // 2) Returns false if c does not hit a ship and places a miss marker on that
    // square,
    // unless there already is a miss marker on that square
    public boolean receiveAttack(Coordinate c) {
        if (this.getPieceAtCoord(c) == GamePiece.SHIP) {
            this.placePieceAtCoord(c, GamePiece.HIT);
            updateSunk();
            return true;
        } else {
            this.placePieceAtCoord(c, GamePiece.MISS);
            return false;
        }
    }

    // EFFECTS: iterates through remainingShips, adding ships to sunkShips if all of
    // their occupiedSquares are marked with HIT
    private void updateSunk() {
        for (int i = 0; i < remainingShips.size(); i++) {
            Ship s = remainingShips.get(i);
            boolean allCoordsHit = true;

            for (Coordinate c : s.getOccupiedSquares()) {
                allCoordsHit = allCoordsHit && getPieceAtCoord(c).equals(GamePiece.HIT);
            }

            if (allCoordsHit) {
                remainingShips.remove(s);
                sunkShips.add(s);
            }
        }
    }

    // REQUIRES: shipList MUST contain ONE AND ONLY ONE ship with the name shipName
    // there must be no hit or miss markers on the board; only ships and empty
    // squares
    // MODIFIES: this
    // EFFECTS: changes the ship in shipList with shipName's coordinates/occupied
    // squares.
    // - returns true if the ship is moved successfully, false otherwise
    public boolean moveShip(String shipName, ArrayList<Coordinate> newCoords) {
        Ship targetShip = this.getShipByName(shipName);

        if (targetShip.getOccupiedSquares().size() != newCoords.size()) {
            return false;
        }

        for (Coordinate c : newCoords) {
            if (this.getPieceAtCoord(c) != GamePiece.EMPTY) {
                return false;
            }
        }

        for (int i = 0; i < newCoords.size(); i++) {
            this.placePieceAtCoord(newCoords.get(i), GamePiece.SHIP);
            this.placePieceAtCoord(targetShip.getOccupiedSquares().get(i), GamePiece.EMPTY);
        }

        targetShip.setNewCoords(newCoords);
        return true;
    }

    // EFFECTS: returns arraylist of all sunk ships in the order they were sunk
    public ArrayList<Ship> getSunkShips() {
        return this.sunkShips;
    }

    // EFFECTS: returns all ships that have not been sunk
    public ArrayList<Ship> getRemainingShips() {
        return this.remainingShips;
    }

    // EFFECTS: returns true if all ships in shipList have been sunk
    public boolean defeated() {
        return this.remainingShips.size() == 0 && this.sunkShips.size() == NUM_DEFAULT_SHIPS;
    }

    // MODIFIES: this
    // EFFECTS: places the game piece p at the specified coordinate
    // - returns true if the piece is placed successfully
    // - returns false if the place cannot be placed there
    // - miss piece cannot be placed on a ship
    // - hit piece cannot be placed on an empty square
    @Override
    public boolean placePieceAtCoord(Coordinate c, GamePiece p) {
        if (p == GamePiece.MISS && getPieceAtCoord(c) == GamePiece.SHIP) {
            return false;
        } else if (p == GamePiece.HIT && getPieceAtCoord(c) == GamePiece.EMPTY) {
            return false;
        } else {
            boardArray.get(c.getPosY()).set(c.getPosX(), p);
            return true;
        }
    }

    // helper methods
    // EFFECTS: returns the first ship in remainingShips with the given name
    private Ship getShipByName(String name) {
        for (Ship s : remainingShips) {
            if (s.getName().equals(name)) {
                return s;
            }
        }
        return null;
    }

    // MODIFIES: this
    // EFFECTS: places ship game pieces at the coordinates of each ship in
    // remainingShips
    private void fillBoardWithRemainingShips() {
        for (Ship s : remainingShips) {
            for (Coordinate c : s.getOccupiedSquares()) {
                this.placePieceAtCoord(c, GamePiece.SHIP);
            }
        }
    }

    // EFFECTS: creates a list of all 5 default ships in battleship
    private ArrayList<Ship> initDefaultShipList() {
        ArrayList<Ship> defaultShipList = new ArrayList<Ship>();
        defaultShipList.add(initDestroyerShip());
        defaultShipList.add(initBattleshipShip());
        defaultShipList.add(initCruiserShip());
        defaultShipList.add(initCarrierShip());
        defaultShipList.add(initSubmarineShip());
        return defaultShipList;
    }

    // EFFECTS: creates and returns a destroyer ship (2 long)
    // coordinates are arbitrary but always the same
    // for all calls this method
    private Ship initDestroyerShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(7, 1));
        coords.add(new Coordinate(8, 1));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        return new Ship("Destroyer", coords);
    }

    // EFFECTS: creates and returns a battleship (4 long)
    // coordinates are arbitrary but always the same
    // for all calls this method
    private Ship initBattleshipShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(3, 3));
        coords.add(new Coordinate(4, 3));
        coords.add(new Coordinate(5, 3));
        coords.add(new Coordinate(6, 3));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        return new Ship("Battleship", coords);
    }

    // EFFECTS: creates and returns a carrier ship (5 long)
    // coordinates are arbitrary but always the same
    // for all calls this method
    private Ship initCarrierShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(1, 2));
        coords.add(new Coordinate(1, 3));
        coords.add(new Coordinate(1, 4));
        coords.add(new Coordinate(1, 5));
        coords.add(new Coordinate(1, 6));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        return new Ship("Carrier", coords);

    }

    // EFFECTS: creates and returns a cruiser ship (3 long)
    // coordinates are arbitrary but always the same
    // for all calls this method
    private Ship initCruiserShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(4, 5));
        coords.add(new Coordinate(4, 6));
        coords.add(new Coordinate(4, 7));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        return new Ship("Cruiser", coords);
    }

    // EFFECTS: creates and returns a submarine ship (3 long)
    // coordinates are arbitrary but always the same
    // for all calls this method
    private Ship initSubmarineShip() {
        ArrayList<Coordinate> coords = new ArrayList<Coordinate>();

        coords.add(new Coordinate(6, 8));
        coords.add(new Coordinate(7, 8));
        coords.add(new Coordinate(8, 8));

        assertTrue(Coordinate.colinearAndParallelToAxis(coords));

        return new Ship("Submarine", coords);

    }

    // EFFECTS: returns a json object for this PlayerShipBoard
    @Override
    public JSONObject toJson() {
        JSONObject jsonBoardObject = super.toJson();
        JSONObject jsonPlayerShipBoard = new JSONObject();

        JSONArray jsonSunkShipsArray = shipArrayToJsonArray(sunkShips);
        JSONArray jsonRemainingShipsArray = shipArrayToJsonArray(remainingShips);

        jsonPlayerShipBoard.put("board", jsonBoardObject);
        jsonPlayerShipBoard.put("sunkShips", jsonSunkShipsArray);
        jsonPlayerShipBoard.put("remainingShips", jsonRemainingShipsArray);
        return jsonPlayerShipBoard;
    }

    // EFFECTS: produces a json array for the provided list of ships
    private JSONArray shipArrayToJsonArray(ArrayList<Ship> ships) {
        JSONArray shipsJsonArray = new JSONArray();

        for (Ship s : ships) {
            shipsJsonArray.put(s.toJson());
        }

        return shipsJsonArray;
    }

    // EFFECTS: sets remainingShips to provided ships array
    public void setRemainingShips(ArrayList<Ship> ships) {
        this.remainingShips = ships;
    }

    // EFFECTS: sets sunkShips to provided ships array
    public void setSunkShips(ArrayList<Ship> ships) {
        this.sunkShips = ships;
    }

}
