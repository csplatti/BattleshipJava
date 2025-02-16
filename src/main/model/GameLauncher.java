package model;

import java.util.ArrayList;

// holds list of games with methods for user to select and play games in it
public class GameLauncher {

    // EFFECTS: initializes gameList to an empty list and leaves currentGame uninitialized
    public GameLauncher() {
        // stub TODO:
    }


    // REQUIRES: gameList.size() > 0
    //           0 <= gameIndex < gameList.size()
    // MODIFIES: this
    // EFFECTS: sets the currentGame to the game at the specified
    //          index in gameList
    public Game playGame(int gameIndex) {
        return new Game("p1", "p2"); // stub TODO:
    }

    // MODIFIES: this
    // EFFECTS: adds game g to the beginning of gameList
    public void addNewGame(Game g) {
        // stub TODO:
    }

    // REQUIRES: gameList.size() > 0
    //           0 <= removalIndex < gameList.size()
    // MODIFIES: this
    // EFFECTS: removes the game at the specified index in gameList from gameList
    public void removeGame(int removalIndex) {
        // TODO:
    }

    // EFFECTS: returns gameList
    public ArrayList<Game> getGameList() {
        return new ArrayList<Game>(); // stub TODO:
    }

    // EFFECTS: returns currentGame
    public Game getCurrentGame() {
        return new Game("", ""); // stub TODO:
    }
}
