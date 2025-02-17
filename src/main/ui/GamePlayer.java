package ui;

import model.GameLauncher;
import model.Player;
import model.Ship;

import java.util.ArrayList;
import java.util.Scanner;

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
            System.out.println("The current game is: " + currentGame.getPlayerOne().getName() + " vs " + currentGame.getPlayerTwo().getName());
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

        System.out.println("Enter \"c\" to continue playing the current game");
        System.out.println("Enter \"gl\" to see the game list");
        System.out.println("Enter \"ng\" to add a new game to the game list");
        System.out.println("Enter \"q\" to quit the launcher");

        String userCmd = scanner.nextLine();

        System.out.println("\n\n\n\n\n");

        if (userCmd.equals("c")) {
           // playCurrentGame(launcher);  TODO: write playCurrentGame
           if (launcher.getCurrentGame() != null) {
            System.out.println("Continuing Current Game!");
           } else {
            System.out.println("No Current Game in Progress. Try a Different Action.");
            System.out.println();
            giveMainCommands(launcher);
           }
        } else if (userCmd.equals("gl")) {
            System.out.println("Viewing Game List!");
        } else if (userCmd.equals("ng")) {
            System.out.println("Making a New Game!");
            initNewGame(launcher);
        } else if (userCmd.equals("q")) {
            System.out.println("Thanks for playing! Goodbye!");
        } else {
            System.out.println("Invalid Command! Please try again.");
            giveMainCommands(launcher);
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
        System.out.println();
        System.out.println("Setting up Player One's Ships!");
        System.out.println("Hide the screen from Player Two!");
        System.out.println("Enter anything when ready to setup Player 1's ships:");
        scanner.nextLine();

        setupPlayerShips(g.getPlayerOne());

        System.out.println("Setting up Player Two's Ships!");
        System.out.println("Hide the screen from Player One!");
        System.out.println("Enter anything when ready to setup Player 2's ships:");
        scanner.nextLine();

        setupPlayerShips(g.getPlayerTwo());

        System.out.println("Setup Complete! Starting game and adding to game list!");
        System.out.println("Do you want to make this game the current game in the launcher? (y/n)");
        String resp = scanner.nextLine();

        while (!(resp.equals("y") || resp.equals("n"))) {
            System.out.println("Invalid response, try again.\n");

            System.out.println("Do you want to make this game the current game in the launcher? (y/n)");
            resp = scanner.nextLine();
        }

        if (resp.equals("y")) {
            System.out.println("Adding to launcher as current game!");
        }

        System.out.println("\n\n\n");

        g.start();
        gameLauncher.addNewGame(g);
        if (resp.equals("y")) {
            gameLauncher.setCurrentGame(g);
        }

        viewLauncher(gameLauncher);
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

        System.out.println();
        System.out.println("Enter the name of the ship you would like to move: ");

        String shipToEditName = scanner.nextLine();

        while (!shipNames.contains(shipToEditName)) {
            System.out.println("Invalid ship name");
            displayShipList(p.getRemainingShips());

            System.out.println();
            System.out.println("Please enter a valid ship name: ");
            shipToEditName = scanner.nextLine();
        }

        Ship shipToEdit = p.getRemainingShips().get(shipNames.indexOf(shipToEditName));

        System.out.println("Selected ship: ");
        displayShipInfo(shipToEdit);
        System.out.println();

        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();

        for (int i = 0; i < shipToEdit.getOccupiedSquares().size(); i++) {
            System.out.println("Coordinate" + (i + 1) + "/" + shipToEdit.getOccupiedSquares().size() + "\n");

            System.out.println("Enter an x-coordinate (Integer from 0 to 9):");
            int x = Integer.valueOf(scanner.nextLine());

            System.out.println("Enter a y-coordinate (Integer form 0 to 9)");
            int y = Integer.valueOf(scanner.nextLine());

            newCoords.add(new Coordinate(x, y));
        }

        boolean moveSuccessful = p.moveShip(shipToEditName, newCoords);

        if (moveSuccessful) {
            System.out.println("Ship Moved Successfully!");
        } else {
            System.out.println("Ship Move Failed!");
            System.out.println("Make sure the coordinates you enter are all empty and consecutively linear!");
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
