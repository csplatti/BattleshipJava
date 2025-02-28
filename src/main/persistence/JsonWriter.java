package persistence;

import org.json.JSONObject;
import model.*;


import java.io.*;
// CITATION: This file used the JsonWriter class in the JsonSerializationDemo repository in the CPSC 210 GitHub
//           The repository and the specified class can be found at this link
//           https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
// Represents a writer that writes JSON representation of workroom to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // COPIED FROM JsonSerializationDemo REPO
    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // COPIED FROM JsonSerializationDemo REPO
    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of workroom to file
    public void write(GameLauncher gl) {
        JSONObject json = gl.toJson();
        System.out.println(json);
        //saveToFile(json.toString(TAB));
    }

    public void writeAnyJsonObj(JSONObject obj) {
        saveToFile(obj.toString(TAB));
    }

    // COPIED FROM JsonSerializationDemo REPO
    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // COPIED FROM JsonSerializationDemo REPO
    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}
