package ui;

import model.GameLauncher;
import model.GamePiece;
import model.Player;
import model.Ship;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import model.Board;
import model.Coordinate;
import model.Game;

public class ConsoleGamePlayer {

    private static Scanner scanner = new Scanner(System.in);
    private static JsonWriter jWriter = new JsonWriter("./data/lastGameLauncherSave.json");
    private static JsonReader jReader = new JsonReader("./data/lastGameLauncherSave.json");

    public static void main(String[] args) throws Exception {
        GameLauncher launcher = new GameLauncher();
        viewLauncher(launcher);
        scanner.close();
    }

    // MODIFIES: launcher
    // EFFECTS: Gives the user all launcher information (currentGame & gameList)
    public static void viewLauncher(GameLauncher launcher) throws FileNotFoundException {
        ArrayList<Game> gameList = launcher.getGameList();

        System.out.flush();
        System.out.println("==========================================================");
        System.out.println("Welcome to the BattleShip Launcher!");
        System.out.println();
        if (gameList.size() != 0) {
            viewGameList(launcher);
        } else {
            System.out.println("No games in game list!");
        }
        System.out.println();

        giveMainCommands(launcher);

    }

    // MODIFIES: launcher
    // EFFECTS: gives user a number of main commands and handles their usage
    // any modifications made as a result of calling this class are
    // from calling other classes.
    public static void giveMainCommands(GameLauncher launcher) throws FileNotFoundException {
        printMainCommandInstructions();
        String userCmd = scanner.nextLine();

        if (userCmd.equals("g")) {
            if (launcher.getGameList().isEmpty()) {
                System.out.println("Empty Game List, Initialize a Game First!");
            } else {
                playGameInGameList(launcher);
            }
        } else if (userCmd.equals("gl")) {
            if (launcher.getGameList().size() == 0) {
                System.out.println("Empty Game List, Nothing to See!");
            } else {
                viewAndEditGameList(launcher);
            }
        } else if (userCmd.equals("ng")) {
            initNewGame(launcher);
        } else if (userCmd.equals("q")) {
            System.out.println("Thanks for playing! Goodbye!");
            return;
        } else if (userCmd.equals("s")) {
            jWriter.open();
            jWriter.write(launcher);
            jWriter.close();
        } else if (userCmd.equals("l")) {
            try {
                launcher = jReader.read();
            } catch (IOException e) {
                System.out.println("Error loading file, invalid file path!");
            }
        } else {
            System.out.println("Invalid Command! Please try again.");
        }
        viewLauncher(launcher);
    }

    // REQUIRES: !launcher.getGameList().isEmpty()
    // MODIFIES: launcher
    // EFFECTS: guides the user through picking a game to play in the game list
    // and calling playCurrentGame to allow the user to play that game
    private static void playGameInGameList(GameLauncher launcher) {
        viewGameList(launcher);
        System.out.println("Enter the index of the game you would like to play:");
        String indexString = scanner.nextLine();
        int index;

        try {
            index = Integer.valueOf(indexString);
            launcher.playGame(index);
            playCurrentGame(launcher);
        } catch (NumberFormatException e) {
            System.out.println("Invalid index, try again...");
        } catch (Exception e) {
            System.out.println("Invalid input, try again...");
        }
    }

    // REQUIRES: !gl.getGameList().isEmpty()
    // MODIFIES: gl
    // EFFECTS: guides user through viewing and removing games from the launcher
    // game list
    public static void viewAndEditGameList(GameLauncher gl) {
        viewGameList(gl);

        System.out.println("Do you want to remove any games? (y/n)");
        String resp = scanner.nextLine();

        if (resp.equals("y")) {
            viewGameList(gl);
            System.out.println("Enter the index you would like to remove:");
            String indexString = scanner.nextLine();

            try {
                int index = Integer.valueOf(indexString);
                gl.getGameList().remove(index);
                System.out.println("Removed index: " + index + "!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please try again...");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Index out of bounds, please try again...");
            }
        } else {
            System.out.println("Invalid response, returning to launcher...");
        }

    }

    // EFFECTS: prints the instructions for main commands run from the main menu
    private static void printMainCommandInstructions() {
        System.out.println("Enter \"g\" to continue playing a game in the game list");
        System.out.println("Enter \"gl\" to see and remove games from the game list");
        System.out.println("Enter \"ng\" to add a new game to the game list");
        System.out.println();
        System.out.println("Enter \"l\" to load in the last save");
        System.out.println("Enter \"s\" to save all current games to file");
        System.out.println("Enter \"q\" to quit the launcher");
    }

    // REQUIRES: currentGame is assigned to a game g that has been started
    // MODIFIES: gl
    // EFFECTS: takes user through turns of player one and player two
    // in current game in provided launcher
    public static void playCurrentGame(GameLauncher gl) {
        Game g = gl.getCurrentGame();
        displayCurrentGameTitle(g);

        while (true) {
            if (g.isOver()) {
                displayGameResults(g);
                break;
            }
            displayTurnInfo(g);

            Coordinate attackCoord = receiveCoordinateInput();

            GamePiece pieceAtAttackCoord = g.getTurnPlayer().getAttackBoard().getPieceAtCoord(attackCoord);
            if (!pieceAtAttackCoord.equals(GamePiece.EMPTY)) {
                System.out.println("You have already attacked this coordinate! It was a " + pieceAtAttackCoord.name());
                continue;
            }

            boolean attackHit = g.playTurn(attackCoord);

            printTurnResult(attackCoord, attackHit);
            String resp = scanner.nextLine();

            if (!resp.equals("n")) {
                break;
            }
        }
    }

    // EFFECTS: prints a statement informing the user of whos turn it is in the game
    // g
    private static void displayTurnInfo(Game g) {
        String turnName = g.getTurnPlayer().getName();
        String oppName = g.getOpposingPlayer().getName();
        System.out.println("It is currently: " + turnName + "'s turn to attack " + oppName + "!");
        System.out.print(turnName + " has sunk ");

        ArrayList<Ship> shipsSunkByPlayerOne = g.getOpposingPlayer().getShipsSunk();
        if (shipsSunkByPlayerOne.isEmpty()) {
            System.out.print("none of " + oppName + "\'s ships!");
            System.out.println();
        } else {
            System.out.println(oppName + "\'s...");
            for (Ship s : shipsSunkByPlayerOne) {
                System.out.println("    " + s.getName());
            }
        }
    }

    // EFFECTS: prints the title of the provided game g
    private static void displayCurrentGameTitle(Game g) {
        String currentGameTitle = g.getPlayerOne().getName() + " vs " + g.getPlayerTwo().getName();
        System.out.println("Playing: " + currentGameTitle);
    }

    // REQUIRES: g.isOver()
    // EFFECTS: Prints that the game has ended, displays the win status of the game,
    // and displays a message telling the user that the game will return to
    // the main menu
    private static void displayGameResults(Game g) {
        System.out.println("The Game has Ended!");
        System.out.println(g.getWinStatus());
        System.out.println("Returning to main menu...");
    }

    // EFFECTS: receives and returns an input i where 0 <= i < Board.MAX_BOARD_SIZE
    public static Coordinate receiveCoordinateInput() {
        int x = getCoordComponentInput("x");

        int y = getCoordComponentInput("y");

        return new Coordinate(x, y);
    }

    // REQUIRES: axis is one of "x" or "y"
    // EFFECTS: receives a coordinate component input from user
    // and returns that input as an integer
    private static int getCoordComponentInput(String axis) {
        int n = -1;
        while (!(0 <= n && n < Board.MAX_BOARD_SIZE)) {
            System.out.println("Enter a(n) " + axis + " coordinate to attack");
            String stringX = scanner.nextLine();
            try {
                n = Integer.valueOf(stringX);
                if (!(0 <= n && n < Board.MAX_BOARD_SIZE)) {
                    // TODO: this logic should probably be handled by the model...
                    System.out.println("Not a valid coordinate, try again...");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again...");
                continue;
            }
        }
        return n;
    }

    // EFFECTS: prints results of a player's turn and gives command options
    // to exit or continue playing current game
    private static void printTurnResult(Coordinate c, boolean attackHit) {
        printAttackHitResult(c.getPosX(), c.getPosY(), attackHit);

        System.out.println("Enter \"n\" to initiate the next turn");
        System.out.println("Enter any other key to return to the launcher menu");
    }

    // EFFECTS: if attackHit, prints "( " + x + ", " + y + ") is a HIT!"
    // otherwise, prints "( " + x + ", " + y + ") is a MISS..."
    private static void printAttackHitResult(int x, int y, boolean attackHit) {
        if (attackHit) {
            System.out.println("(" + x + ", " + y + ") is a HIT!");
        } else {
            System.out.println("(" + x + ", " + y + ") is a MISS...");
        }
    }

    // REQUIRES: !gl.getGameList().isEmpty()
    // EFFECTS: prints out the index, title, and win status of each game in the game
    // list
    public static void viewGameList(GameLauncher gl) {
        System.out.println("Viewing Game List!");

        ArrayList<Game> gameList = gl.getGameList();

        for (int i = 0; i < gameList.size(); i++) {
            Game g = gameList.get(i);
            System.out.print(i + ": ");
            System.out.print(g.getPlayerOne().getName() + " vs " + g.getPlayerTwo().getName() + "; ");
            System.out.print(g.getWinStatus());
            System.out.println();
        }
    }

    // MODIFIES: launcher
    // EFFECTS: guides the user through initializing a new game,
    // adding the game to the game list and (if the user chooses so)
    // makes the game the current game in the launcher
    public static void initNewGame(GameLauncher launcher) {
        Game newGame;

        System.out.println();
        System.out.println("Making a new Game!");

        System.out.println("Enter a name for Player One:");
        String playerOneName = scanner.nextLine();

        System.out.println("Enter a name for Player Two:");
        String playerTwoName = scanner.nextLine();

        newGame = new Game(playerOneName, playerTwoName);

        System.out.println("New Game Initialized! Onto Setup Phase...");

        setupGame(newGame, launcher);
    }

    // REQUIRES: !g.started()
    // MODIFIES: g, gameLauncher
    // EFFECTS: Guides the user through setting up the ship positions for both
    // players
    // in the specified game g
    public static void setupGame(Game g, GameLauncher gameLauncher) {
        playerShipSetupMessage(g.getPlayerOne(), g.getPlayerTwo());
        scanner.nextLine();

        setupPlayerShips(g.getPlayerOne());

        playerShipSetupMessage(g.getPlayerTwo(), g.getPlayerOne());
        scanner.nextLine();

        setupPlayerShips(g.getPlayerTwo());

        System.out.println("Setup Complete! Starting game and adding to game list!");

        g.start();
        gameLauncher.addNewGame(g);
    }

    // EFFECTS: Prints message for setting up ships of player p1
    private static void playerShipSetupMessage(Player p1, Player p2) {
        System.out.println("Setting up " + p1.getName() + "\'s Ships! Hide the screen from " + p2.getName() + "!");
        System.out.println("Enter anything when ready to setup " + p1.getName() + "\'s ships:");
    }

    // MODIFIES: p
    // EFFECTS: guides the user through selecting a ship to move for
    // the specified player p
    public static void setupPlayerShips(Player p) {
        System.out.println();
        System.out.println("Here are Player " + p.getName() + "\'s Ships and their Coordinates:");
        displayShipList(p.getRemainingShips());

        System.out.println("Enter \"c\" to change a ship");
        System.out.println("Enter \"x\" to finalize Player " + p.getName() + "\'s ships");
        String nextCmd = scanner.nextLine();

        while (!(nextCmd.equals("c") || nextCmd.equals("x"))) {
            System.out.println("Invalid command, please try again. \n");

            System.out.println("Enter \"c\" to change a ship");
            System.out.println("Enter \"x\" to finalize Player " + p.getName() + "\'s ships");

            nextCmd = scanner.nextLine();
        }

        if (nextCmd.equals("c")) {
            editShipOrientation(p);
            setupPlayerShips(p);
        }
    }

    // MODIFIES: p
    // EFFECTS: Guides the user through changing the actual coordinates of a ship of
    // their choosing
    public static void editShipOrientation(Player p) {
        ArrayList<String> shipNames = getShipNames(p.getRemainingShips());

        initialShipEditingMessage(p);

        String shipToEditName = scanner.nextLine();

        while (!shipNames.contains(shipToEditName)) {
            invalidShipNameInputResponse(p);
            shipToEditName = scanner.nextLine();
        }

        Ship shipToEdit = p.getRemainingShips().get(shipNames.indexOf(shipToEditName));
        System.out.println("Selected ship: ");
        displayShipInfo(shipToEdit);

        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        for (int i = 0; i < shipToEdit.getOccupiedSquares().size(); i++) {
            System.out.println("Coordinate" + (i + 1) + "/" + shipToEdit.getOccupiedSquares().size() + "\n");

            System.out.println("Enter an x-coordinate (Integer from 0 to 9):");
            int x = Integer.valueOf(scanner.nextLine());

            System.out.println("Enter a y-coordinate (Integer from 0 to 9)");
            int y = Integer.valueOf(scanner.nextLine());

            newCoords.add(new Coordinate(x, y));
        }

        boolean moveSuccessful = p.moveShip(shipToEditName, newCoords);
        printShipMoveFeedback(moveSuccessful);
    }

    // EFFECTS: prints messages to player when ship selection in
    // editShipOrientation method is invalid
    private static void invalidShipNameInputResponse(Player p) {
        System.out.println("Invalid ship name");
        displayShipList(p.getRemainingShips());
        System.out.println("Please enter a valid ship name: ");
    }

    // EFFECTS: prints initial messages for changing the ship orientations of player
    // p
    private static void initialShipEditingMessage(Player p) {
        System.out.println("Changing Ship Orientations for " + p.getName());
        System.out.println("Current Ship Coordinates");
        displayShipList(p.getRemainingShips());
        System.out.println("Enter the name of the ship you would like to move: ");
    }

    // EFFECTS: if moveSuccessful, then prints "Ship Moved Successfully!"
    // otherwise prints "Ship Move Failed! Try Again..."
    private static void printShipMoveFeedback(boolean moveSuccessful) {
        if (moveSuccessful) {
            System.out.println("Ship Moved Successfully!");
        } else {
            System.out.println("Ship Move Failed! Try again...");
        }
    }

    // EFFECTS: returns the names of all ships in provided ships array
    public static ArrayList<String> getShipNames(ArrayList<Ship> ships) {
        ArrayList<String> names = new ArrayList<String>();

        for (Ship s : ships) {
            names.add(s.getName());
        }

        return names;
    }

    // EFFECTS: Prints information about the provided ship to the console
    public static void displayShipInfo(Ship s) {
        System.out.print(s.getName() + "; COORDINATES: ");
        for (Coordinate c : s.getOccupiedSquares()) {
            System.out.print("(" + c.getPosX() + ", " + c.getPosY() + ") ");
        }
        System.out.println();
    }

    // EFFECTS: Prints information about each ship in provided ship list
    public static void displayShipList(ArrayList<Ship> ships) {
        for (Ship s : ships) {
            displayShipInfo(s);
        }
        System.out.println();
    }

}
