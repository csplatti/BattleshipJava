package persistence;

import org.json.JSONObject;

// CITATION: This file is DIRECTLY COPIED from the Writable interface in the 
//           JsonSerializationDemo repository in the CPSC 210 GitHub
//           The repository and the specified class can be found at this link
//           https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}