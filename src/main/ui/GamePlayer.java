package ui;

import model.GameLauncher;
import model.GamePiece;
import model.Player;
import model.Ship;

import java.util.ArrayList;
import java.util.Scanner;

import model.Board;
import model.Coordinate;
import model.Game;

public class GamePlayer {
    public static void main(String[] args) throws Exception {
        GameLauncher launcher = new GameLauncher();
        viewLauncher(launcher);
    }

    // MODIFIES: launcher
    // EFFECTS: Gives the user all launcher information (currentGame & gameList)
    public static void viewLauncher(GameLauncher launcher) {
        ArrayList<Game> gameList = launcher.getGameList();
        Game currentGame = launcher.getCurrentGame();

        System.out.flush();
        System.out.println("Welcome to the BattleShip Launcher!");
        System.out.println();
        if (currentGame != null) {
            String playerOneName = currentGame.getPlayerOne().getName();
            String playerTwoName = currentGame.getPlayerTwo().getName();
            System.out.println("The current game is: " + playerOneName + " vs " + playerTwoName);
        } else {
            System.out.println("There is no current game!");
        }
        System.out.println();

        giveMainCommands(launcher);
        
    }

    // MODIFIES: launcher
    // EFFECTS: gives user a number of main commands and handles their usage
    //          any modifications made as a result of calling this class are
    //          from calling other classes.
    public static void giveMainCommands(GameLauncher launcher) {
        Scanner scanner = new Scanner(System.in); // TODO: what is this warning?
        printMainCommandInstructions();
        String userCmd = scanner.nextLine();

        if (userCmd.equals("c")) {
            if (launcher.getCurrentGame() != null) {
                playCurrentGame(launcher);
                viewLauncher(launcher);
                return;
            } else {
                System.out.println("No Current Game in Progress. Try a Different Action.");
                System.out.println();
            }
        } else if (userCmd.equals("gl")) {
            if (launcher.getGameList().size() == 0) {
                System.out.println("Empty Game List, Nothing to See!");
            } else {
                viewAndEditGameList(launcher);
            }
        } else if (userCmd.equals("ng")) {
            System.out.println("Making a New Game!");
            initNewGame(launcher);
            return;
        } else if (userCmd.equals("q")) {
            System.out.println("Thanks for playing! Goodbye!");
            return;
        } else if (userCmd.equals("s")) {
            if (launcher.getGameList().size() == 0) {
                System.out.println("No Games in the Game List!");
            } else {
                setGameListGameAsCurrent(launcher);
            }
        } else {
            System.out.println("Invalid Command! Please try again.");
        }
        giveMainCommands(launcher);
    }

    public static void viewAndEditGameList(GameLauncher gl) {
        Scanner scanner = new Scanner(System.in);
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
                viewGameList(gl);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please try again...");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Index out of bounds, please try again...");
            }
        }

    }

    // EFFECTS: prints the instructions for main commands run from the main menu
    private static void printMainCommandInstructions() {
        System.out.println("Enter \"c\" to continue playing the current game");
        System.out.println("Enter \"gl\" to see and remove games from the game list");
        System.out.println("Enter \"s\" to set a game in the game list as the current game");
        System.out.println("Enter \"ng\" to add a new game to the game list");
        System.out.println("Enter \"q\" to quit the launcher");
    }

    // MODIFIES: gl
    // EFFECTS: takes user through turns of player one and player two
    //          in current game in provided launcher
    public static void playCurrentGame(GameLauncher gl) {
        Scanner scanner = new Scanner(System.in);
        Game g = gl.getCurrentGame();
        String currentGameTitle = g.getPlayerOne().getName() + " vs " + g.getPlayerTwo().getName();
        System.out.println("Playing: " + currentGameTitle);

        while (true) {
            if (g.isOver()) {
                System.out.println("The Game has Ended!");
                System.out.println(g.getWinStatus());

                System.out.println("Returning to main menu...");
                break;
            }
            String turnName = g.getTurnPlayer().getName();
            String oppName = g.getOpposingPlayer().getName();
            System.out.println("It is currently: " + turnName + "'s turn to attack " + oppName + "!");
            System.out.println("Enter an x coordinate to attack");
            String stringX = scanner.nextLine();

            int x;
            try {
                x = Integer.valueOf(stringX);
                if (!(0 <= x && x < Board.MAX_BOARD_SIZE)) { 
                    //TODO: this logic should probably be handled by the model...
                    System.out.println("Not a valid coordinate, try again...");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again...");
                continue;
            }
            System.out.println("Enter a y coordinate to attack");
            String stringY = scanner.nextLine();
            
            int y;
            try {
                y = Integer.valueOf(stringY);
                if (!(0 <= y && y < Board.MAX_BOARD_SIZE)) { 
                    //TODO: this logic should probably be handled by the model...
                    System.out.println("Not a valid coordinate, try again...");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again...");
                continue;
            }

            Coordinate attackCoord = new Coordinate(x, y);

            GamePiece pieceAtAttackCoord = g.getTurnPlayer().getAttackBoard().getPieceAtCoord(attackCoord);
            if (!pieceAtAttackCoord.equals(GamePiece.EMPTY)) {
                System.out.println("You have already attacked this coordinate! It was a " + pieceAtAttackCoord.name());
                continue;
            }

            boolean attackHit = g.playTurn(attackCoord);

            if (attackHit) {
                System.out.println("( " + x + ", " + y + ") is a HIT!");
            } else {
                System.out.println("( " + x + ", " + y + ") is a MISS...");
            }

            System.out.println("Enter \"n\" to initiate the next turn");
            System.out.println("Enter any other key to return to the launcher menu");
            String resp = scanner.nextLine();

            if (!resp.equals("n")) {
                break;
            }
        }
    }

    public static void setGameListGameAsCurrent(GameLauncher gl) {
        viewGameList(gl);

        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> indeces = new ArrayList<Integer>();

        for (int i = 0; i < gl.getGameList().size(); i++) {
            indeces.add(i);
        }

        System.out.println("Enter the index of the game to set as current game: ");
        String indexString = scanner.nextLine();

        try {
            int index = Integer.valueOf(indexString);

            if (!(0 <= index && index < gl.getGameList().size())) {
                System.out.println("Invalid index, please start again.");
                return;
            }

            gl.setCurrentGame(gl.getGameList().get(index));

            System.out.println("Current game set to index: " + index + "!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, please start again.");
        }

    }

    public static void viewGameList(GameLauncher gl) {
        System.out.println("\n\n\n");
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

    // EFFECTS: guides the user through initializing a new game,
    //          adding the game to the game list and (if the user chooses so)
    //          makes the game the current game in the launcher
    public static void initNewGame(GameLauncher launcher) {
        Game newGame;

        System.out.println();
        System.out.println("Making a new Game!");

        Scanner scanner = new Scanner(System.in);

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
    // EFFECTS: Guides the user through setting up the ship positions for both players
    //          in the specified game g
    public static void setupGame(Game g, GameLauncher gameLauncher) {
        Scanner scanner = new Scanner(System.in);
        playerShipSetupMessage(g.getPlayerOne(), g.getPlayerTwo());
        scanner.nextLine();

        setupPlayerShips(g.getPlayerOne());

        playerShipSetupMessage(g.getPlayerTwo(), g.getPlayerOne());
        scanner.nextLine();

        setupPlayerShips(g.getPlayerTwo());

        setupCompleteMessage();
        String resp = scanner.nextLine();

        while (!(resp.equals("y") || resp.equals("n"))) {
            System.out.println("Invalid response, try again.\n");

            System.out.println("Do you want to make this game the current game in the launcher? (y/n)");
            resp = scanner.nextLine();
        }

        if (resp.equals("y")) {
            System.out.println("Adding to launcher as current game!");
        }

        g.start();
        gameLauncher.addNewGame(g);
        if (resp.equals("y")) {
            gameLauncher.setCurrentGame(g);
        }

        viewLauncher(gameLauncher);
    }

    private static void setupCompleteMessage() {
        System.out.println("Setup Complete! Starting game and adding to game list!");
        System.out.println("Do you want to make this game the current game in the launcher? (y/n)");
    }

    // EFFECTS: Prints message for setting up ships of player p1
    private static void playerShipSetupMessage(Player p1, Player p2) {
        System.out.println("Setting up " + p1.getName() + "\'s Ships! Hide the screen from " + p2.getName() + "!");
        System.out.println("Enter anything when ready to setup " + p1.getName() + "\'s ships:");
    }

    // MODIFIES: p
    // EFFECTS: guides the user through selecting a ship to move for
    //          the specified player p
    public static void setupPlayerShips(Player p) {
        Scanner scanner = new Scanner(System.in);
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
    // EFFECTS: Guides the user through changing the actual coordinates of a ship of their choosing
    public static void editShipOrientation(Player p) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> shipNames = getShipNames(p.getRemainingShips());

        System.out.println("Changing Ship Orientations for " + p.getName());
        System.out.println("Current Ship Coordinates");
        displayShipList(p.getRemainingShips());

        System.out.println("Enter the name of the ship you would like to move: ");

        String shipToEditName = scanner.nextLine();

        while (!shipNames.contains(shipToEditName)) {
            System.out.println("Invalid ship name");
            displayShipList(p.getRemainingShips());
            System.out.println("Please enter a valid ship name: ");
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

    // EFFECTS: if moveSuccessful, then prints "Ship Moved Successfully!"
    //          otherwise prints "Ship Move Failed! Try Again..."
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
            System.out.print("(" + c.getX() + ", " + c.getY() + ") ");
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
