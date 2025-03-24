package model;

import org.json.JSONObject;

import persistence.Writable;

// Object storing all information in an ongoing or finished Battleship game
public class Game implements Writable {
    Player playerOne;
    Player playerTwo;
    Player turnPlayer;
    Player opposingPlayer;
    
    boolean gameStarted;
    boolean gameFinished;

    String winStatus;

    // EFFECTS: creates two new players with the given names
    //          sets gameStarted to false
    //          sets turnPlayer to playerOne (the player who's turn it is)
    //          sets opposingPlayer to playerTwo (the opposing player of turnPlayer)
    //          sets gameFinished to false
    //          sets winStatus to "Game Not Started..."
    public Game(String playerOneName, String playerTwoName) {
        playerOne = new Player(playerOneName);
        turnPlayer = playerOne;

        playerTwo = new Player(playerTwoName);
        opposingPlayer = playerTwo;

        gameStarted = false;
        gameFinished = false;

        winStatus = "Game Not Started...";
    }

    // EFFECTS: creates a Game object with no initialized fields
    public Game() {

    }

    // REQUIRES: !gameStarted
    // MODIFIES: this
    // EFFECTS: sets gameStarted to true and winStatus to "Game Ongoing..."
    public void start() {
        winStatus = "Game Ongoing...";
        gameStarted = true;
    }

    // REQUIRES: gameStarted is true
    // MODIFIES: this
    // EFFECTS: if one of the players has been defeated...
    //              - set gameFinished to true and winStatus to Player.getName() + " Has Won!"
    public boolean isOver() {
        if (playerOne.defeated()) {
            setWinner(playerTwo);
            return true;
        } else if (playerTwo.defeated()) {
            setWinner(playerOne);
            return true;
        }
        return false;
    }

    // REQUIRES: p is one of playerOne or playerTwo
    //           if p is playerOne, then playerTwo.defeated() must be true
    //           if p is playerTwo, then playerOne.defeated() must be true
    // MODIFIES: this
    // EFFECTS: sets player p as the winner by setting gameFinished to true
    //         and adding their name to the winStatus
    private void setWinner(Player p) {
        gameFinished = true;
        winStatus = p.getName() + " has won!";
    }

    // REQUIRES: gameStarted is true
    // MODIFIES: this
    // EFFECTS: plays a turn on behalf of turnPlayer, attacking opposingPlayer
    //          then calls isOver() to check if the move ended the game
    public boolean playTurn(Coordinate c) {
        boolean attackHit = turnPlayer.attackOpponent(opposingPlayer, c);

        if (!attackHit) {
            Player temp = turnPlayer;
            turnPlayer = opposingPlayer;
            opposingPlayer = temp;
        } else {
            isOver();
        }
        return attackHit;
    }

    // EFFECTS: returns playerOne
    public Player getPlayerOne() {
        return playerOne;
    }

    // EFFECTS: returns playerTwo
    public Player getPlayerTwo() {
        return playerTwo;
    }

    // EFFECTS: returns turnPlayer
    public Player getTurnPlayer() {
        return turnPlayer;
    } 

    // EFFECTS: returns opposingPlayer
    public Player getOpposingPlayer() {
        return opposingPlayer;
    }

    // EFFECTS: returns gameStarted
    public boolean started() {
        return gameStarted; 
    }

    // EFFECTS: returns winStatus
    public String getWinStatus() {
        return winStatus; 
    }

    // EFFECTS: creates and returns a representative JSON object for this game
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("playerOne", playerOne.toJson());
        jsonObject.put("playerTwo", playerTwo.toJson());

        if (playerOne == turnPlayer) {
            jsonObject.put("turnPlayer", 1);
            jsonObject.put("opposingPlayer", 2);
        } else {
            jsonObject.put("turnPlayer", 2);
            jsonObject.put("opposingPlayer", 1);
        }

        jsonObject.put("gameStarted", gameStarted);
        jsonObject.put("gameFinished", gameFinished);

        jsonObject.put("winStatus", winStatus);

        return jsonObject;
    }

    // REQUIRES: p != playerTwo
    // MODIFIES: this
    // EFFECTS: sets playerOne to specified Player
    public void setPlayerOne(Player p) {
        this.playerOne = p;
    }

    // REQUIRES: p != playerOne
    // MODIFIES: this
    // EFFECTS: sets playerTwo to specified Player
    public void setPlayerTwo(Player p) {
        this.playerTwo = p;
    }

    // REQUIRES: p is one of playerOne or playerTwo
    // MODIFIES: this
    // EFFECTS: sets turnPlayer to specified Player
    public void setTurnPlayer(Player p) {
        this.turnPlayer = p;
    } 

    // REQUIRES: p is one of playerOne or playerTwo
    // MODIFIES: this
    // EFFECTS: sets opposingPlayer to specified Player
    public void setOppPlayer(Player p) {
        this.opposingPlayer = p;
    }

    // MODIFIES: this
    // EFFECTS: sets win status to given string
    public void setWinStatus(String ws) {
        this.winStatus = ws;
    }

    // MODIFIES: this
    // EFFECTS: sets gameStarted to given boolean
    public void setStarted(Boolean s) {
        this.gameStarted = s;
    }

    // MODIFIES: this
    // EFFECTS: sets gameFinished to given boolean
    public void setGameFinished(Boolean s) {
        this.gameFinished = s;
    }
    
}
