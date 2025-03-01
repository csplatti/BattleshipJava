package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.*;

import model.Coordinate;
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
        // TODO:
        return new GameLauncher(); // stub
    }

    // EFFECTS: parses and returns Player from JSON object
    public Player parsePlayer(JSONObject jsonObject) {
        return new Player(""); // stub TODO:
    }

    // EFFECTS: parses and returns PlayerAttackBoard from json object
    public PlayerAttackBoard parsePlayerAttackBoard(JSONObject jsonObject) {
        return new PlayerAttackBoard(); // stub TODO:
    }

    // EFFECTS: parses and returns player ship board from json object
    public PlayerShipBoard parsePlayerShipBoard(JSONObject jsonObject) {
        return new PlayerShipBoard(); // stub TODO:
    }

    // EFFECTS: parses and returns board array from json object
    public ArrayList<ArrayList<GamePiece>> parseBoardArray(JSONObject jsonObject) {
        return new ArrayList<ArrayList<GamePiece>>();
    }

    // EFFECTS: parses and returns GamePiece from JSON object
    public GamePiece parseGamePiece(JSONObject jsonObject) {
        return GamePiece.EMPTY; //stub TODO:
    }

    // EFFECTS: parses and returns Ship from JSON object
    public Ship parseShip(JSONObject jsonObject) {
        return new Ship("", new ArrayList<Coordinate>()); //stub TODO:
    }

    // EFFECTS: parses and returns Ship from JSON object
    public Coordinate parseCoordinate(JSONObject jsonObject) {
        return new Coordinate(0, 0); // stub TODO:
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
