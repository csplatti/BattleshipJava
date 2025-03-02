package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.*;

import model.Coordinate;
import model.Game;
import model.GameLauncher;
import model.GamePiece;
import model.Player;
import model.PlayerAttackBoard;
import model.PlayerShipBoard;
import model.Ship;

// CITATION: This file used the JsonReader class in the JsonSerializationDemo repository in the CPSC 210 GitHub
//           The repository and the specified class can be found at this link
//           https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // CITATION: directly copied method from JsonReader class in the JsonSerializationDemo repository
    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public GameLauncher read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGameLauncher(jsonObject);
    }

    // CITATION: templated from parseWorkRoom method in JsonReader class in JsonSerializationDemo repo
    // EFFECTS: parses GameLauncher from json object and returns it
    public GameLauncher parseGameLauncher(JSONObject jsonObject) {
        GameLauncher gl = new GameLauncher();
        gl.setGameList(parseGameList(jsonObject.getJSONArray("gameList")));
        return gl;
    }

    // CITATION: templated from parseThingies Method in JsonReader class in JsonSerializationDemo repo
    // EFFECTS: parses and returns a list of games from json object
    private ArrayList<Game> parseGameList(JSONArray jsonArray) {
        ArrayList<Game> gameList = new ArrayList<Game>();
        for (Object j : jsonArray) {
            JSONObject g = (JSONObject) j;
            gameList.add(parseGame(g));
        }
        return gameList;
    }

    // EFFECTS: parses and returns a Game from a JSON object
    public Game parseGame(JSONObject j) {
        Player p1 = parsePlayer(j.getJSONObject("playerOne"));
        Player p2 = parsePlayer(j.getJSONObject("playerTwo"));
        ArrayList<Player> players = new ArrayList<Player>();
        players.add(p1);
        players.add(p2);
        Game g = new Game();

        g.setPlayerOne(p1);
        g.setPlayerTwo(p2);

        int turnPlayer = j.getInt("turnPlayer");
        int opposingPlayer = j.getInt("opposingPlayer");

        g.setTurnPlayer(players.get(turnPlayer - 1));
        g.setOppPlayer(players.get(opposingPlayer - 1));

        Boolean started = j.getBoolean("gameStarted");
        g.setStarted(started);

        Boolean over = j.getBoolean("gameFinished");
        g.setGameFinished(over);

        String winStatus = j.getString("winStatus");
        g.setWinStatus(winStatus);
        return g;
    }

    // EFFECTS: parses and returns Player from JSON object
    public Player parsePlayer(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Player p = new Player(name);

        PlayerShipBoard psb = parsePlayerShipBoard(jsonObject.getJSONObject("shipBoard"));
        p.setShipBoard(psb);

        PlayerAttackBoard pab = parsePlayerAttackBoard(jsonObject.getJSONObject("attackBoard"));
        p.setAttackBoard(pab);

        return p;
    }

    // EFFECTS: parses and returns PlayerAttackBoard from json object
    public PlayerAttackBoard parsePlayerAttackBoard(JSONObject jsonObject) {
        PlayerAttackBoard pab = new PlayerAttackBoard();

        JSONObject jsonBoard = jsonObject.getJSONObject("board");
        pab.setBoardArray(parseBoardArray(jsonBoard));

        return pab;
    }

    // EFFECTS: parses and returns player ship board from json object
    public PlayerShipBoard parsePlayerShipBoard(JSONObject jsonObject) {
        PlayerShipBoard psb = new PlayerShipBoard();

        JSONArray jsonSunkShips = jsonObject.getJSONArray("sunkShips");
        JSONArray jsonRemainingShips = jsonObject.getJSONArray("remainingShips");

        ArrayList<Ship> sunkShips = parseShipList(jsonSunkShips);
        ArrayList<Ship> remainingShips = parseShipList(jsonRemainingShips);

        psb.setSunkShips(sunkShips);
        psb.setRemainingShips(remainingShips);

        JSONObject jsonBoard = jsonObject.getJSONObject("board");
        psb.setBoardArray(parseBoardArray(jsonBoard));

        return psb;
    }

    // CITATION: templated from parseThingies Method in JsonReader class in JsonSerializationDemo repo
    // EFFECTS: parses and returns a list of ships from json object
    private ArrayList<Ship> parseShipList(JSONArray jsonArray) {
        ArrayList<Ship> shipList = new ArrayList<Ship>();
        for (Object j : jsonArray) {
            JSONObject s = (JSONObject) j;
            shipList.add(parseShip(s));
        }
        return shipList;
    }

    // EFFECTS: parses and returns board array from json object
    public ArrayList<ArrayList<GamePiece>> parseBoardArray(JSONObject jsonObject) {
        JSONArray jsonBoardArray = jsonObject.getJSONArray("boardArray");

        ArrayList<ArrayList<GamePiece>> boardArray = new ArrayList<ArrayList<GamePiece>>();

        for (Object row : jsonBoardArray) {
            JSONArray r = (JSONArray) row;
            ArrayList<GamePiece> rowArray = new ArrayList<GamePiece>();
            for (Object o : r) {
                String pieceObject = (String) o;
                rowArray.add(parseGamePiece(pieceObject));
            }
            boardArray.add(rowArray);
        }
        return boardArray;
    }

    // EFFECTS: parses and returns GamePiece from JSON object
    public GamePiece parseGamePiece(String pieceName) {
        if (pieceName.equals("EMPTY")) {
            return GamePiece.EMPTY;
        } else if (pieceName.equals("SHIP")) {
            return GamePiece.SHIP;
        } else if (pieceName.equals("HIT")) {
            return GamePiece.HIT;
        } else if (pieceName.equals("MISS")) {
            return GamePiece.MISS;
        } else {
            return null; // This should never happen
        }
    }

    // EFFECTS: parses and returns Ship from JSON object
    public Ship parseShip(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        ArrayList<Coordinate> coords = parseCoordList(jsonObject.getJSONArray("occupiedSquares"));

        Ship s = new Ship(name, coords);
        return s;
    }

     // CITATION: templated from parseThingies Method in JsonReader class in JsonSerializationDemo repo
    // EFFECTS: parses and returns a list of coordinates from json object
    private ArrayList<Coordinate> parseCoordList(JSONArray jsonArray) {
        ArrayList<Coordinate> coordList = new ArrayList<Coordinate>();
        for (Object j : jsonArray) {
            JSONObject s = (JSONObject) j;
            coordList.add(parseCoordinate(s));
        }
        return coordList;
    }

    // EFFECTS: parses and returns Ship from JSON object
    public Coordinate parseCoordinate(JSONObject jsonObject) {
        int x = jsonObject.getInt("x");
        int y = jsonObject.getInt("y");
        return new Coordinate(x, y);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

}
