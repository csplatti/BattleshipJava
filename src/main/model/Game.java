package model;

// Object storing all information in an ongoing or finished Battleship game
public class Game {

    // EFFECTS: creates two new players with the given names
    //          sets gameStarted to false
    //          sets turnPlayer to playerOne (the player who's turn it is)
    //          sets opposingPlayer to playerTwo (the opposing player of turnPlayer)
    //          sets gameFinished to false
    //          sets winStatus to "Game Not Started..."
    public Game(String playerOneName, String playerTwoName) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: sets gameStarted to true and winStatus to "Game Ongoing..."
    public void start() {
        // stub TODO:
    }

    // REQUIRES: gameStarted is true
    // MODIFIES: this
    // EFFECTS: if one of the players has been defeated...
    //              - set gameFinished to true and winStatus to Player.getName() + " Has Won!"
    public boolean isOver() {
        return false; // stub TODO:
    }

    // REQUIRES: gameStarted is true
    // MODIFIES: this
    // EFFECTS: plays a turn on behalf of turnPlayer, attacking opposingPlayer
    //          then calls isOver() to check if the move ended the game
    public void playTurn(Coordinate c) {
        // stub
    }

    // EFFECTS: returns playerOne
    public Player getPlayerOne() {
        return new Player("");
    }

    // EFFECTS: returns playerTwo
    public Player getPlayerTwo() {
        return new Player("");
    }
}
