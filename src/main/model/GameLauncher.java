package model;

import java.util.ArrayList;

// holds list of games with methods for user to select and play games in it
public class GameLauncher {
    ArrayList<Game> gameList;
    Game currentGame;

    // EFFECTS: initializes gameList to an empty list and leaves currentGame uninitialized
    public GameLauncher() {
        gameList = new ArrayList<Game>();
        currentGame = null;
    }

    // REQUIRES: gameList.size() > 0
    //           0 <= gameIndex < gameList.size()
    // MODIFIES: this
    // EFFECTS: sets the currentGame to the game at the specified
    //          index in gameList
    public Game playGame(int gameIndex) {
        currentGame = gameList.get(gameIndex);
        return currentGame;
    }

    // MODIFIES: this
    // EFFECTS: adds game g to the beginning of gameList
    public void addNewGame(Game g) {
        gameList.add(0, g);
    }

    // REQUIRES: gameList.size() > 0
    //           0 <= removalIndex < gameList.size()
    // MODIFIES: this
    // EFFECTS: removes the game at the specified index in gameList from gameList
    public void removeGame(int removalIndex) {
        gameList.remove(removalIndex);
    }

    // EFFECTS: returns gameList
    public ArrayList<Game> getGameList() {
        return gameList;
    }

    // EFFECTS: returns currentGame
    public Game getCurrentGame() {
        return currentGame;
    }

    // MODIFIES: this
    // EFFECTS: changes the currentGame to the specified game
    public void setCurrentGame(Game g) {
        this.currentGame = g;
    }
}
