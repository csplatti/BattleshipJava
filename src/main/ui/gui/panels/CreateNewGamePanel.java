package ui.gui.panels;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Coordinate;
import model.Game;
import model.Player;
import model.Ship;
import ui.gui.BattleShipPlayer;
import ui.gui.panels.exceptions.CoordArraysNotSameLengthException;
import ui.gui.panels.exceptions.InvalidCoordinateSelectionException;
import ui.gui.panels.exceptions.NoSuchShipException;

// Panel interface through which user creates a game
public class CreateNewGamePanel extends FullScreenYCenteredPanel {
    private static final int NUM_NAME_INPUT_COLS = 8;

    private JButton back;
    private JButton next;

    private JButton edit;
    private JButton shipEditorSelectorSubmit;
    private JButton shipCoordinateSubmitButton;

    private JTextField playerOneNameInput;
    private JTextField playerTwoNameInput;

    private ArrayList<JTextField> newXCoordinates;
    private ArrayList<JTextField> newYCoordinates;

    private JTextField shipEditorSelector;

    private JLabel alert;

    private Game newGame;

    private Ship shipToEdit;

    private int currentSetupState = 1;
    // SETUP STATES
    // 1 = user entering player names
    // 2 = user being prompted to hide screen from player 2
    // 3 = user selecting ship locations for player 1
    // 4 = user being prompted to hide screen from player 1
    // 5 = user selecting ship locations for player 2

    // EFFECTS: creates a game panel in the initial state (entering player names)
    public CreateNewGamePanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        setupPanel();
        setupInitialPanel();
    }

    // MODIFIES: this
    // EFFECTS: adds back button and header to panel
    @Override
    protected void setupPanel() {
        addBackButton();
        if (currentSetupState != 2) {
            addHeader();
        }
    }

    // EFFECTS: calls methods to add all components to panel in stage 1
    private void setupInitialPanel() {
        addInputFieldsStage1();
        addContinueButton();
    }

    // EFFECTS: sets up stage 2 setup panel; prompts player 1 to hide screen from
    // player 2
    private void setupPanelStage2() {
        addGivenLabel("It is " + newGame.getPlayerOne().getName() + "'s turn to arrange their ships!");
        addGivenLabel("Hide the screen from " + newGame.getPlayerTwo().getName() + " and click continue!");
        addContinueButton();
    }

    // REQUIRES: newGame has been initialized
    // MODIFIES: this
    // EFFECTS: sets up stage 3 setup panel; player 1 selecting their ships
    private void setupPanelStage3() {
        addGivenLabel("It is " + newGame.getPlayerOne().getName() + "'s turn to arrange their ships!");
        addGivenLabel(newGame.getPlayerOne().getName() + "'s Ships are shown below:");
        displayShips(newGame.getPlayerOne());
        addEditButton();
        addContinueButton();
    }

    // EFFECTS: sets up stage 4 setup panel; prompts player 2 to hide screen from
    // player 1
    private void setupPanelStage4() {
        addGivenLabel("It is " + newGame.getPlayerTwo().getName() + "'s turn to arrange their ships!");
        addGivenLabel("Hide the screen from " + newGame.getPlayerOne().getName() + " and click continue!");
        addContinueButton();
    }

    // REQUIRES: newGame has been initialized
    // MODIFIES: this
    // EFFECTS: sets up stage 3 setup panel; player 1 selecting their ships
    private void setupPanelStage5() {
        addGivenLabel("It is " + newGame.getPlayerTwo().getName() + "'s turn to arrange their ships!");
        addGivenLabel(newGame.getPlayerTwo().getName() + "'s Ships are shown below:");
        displayShips(newGame.getPlayerTwo());
        addEditButton();
        addContinueButton();
    }

    // MODIFIES: this
    // EFFECTS: adds edit button to jpanel
    private void addEditButton() {
        edit = new JButton("edit");
        edit.addActionListener(new NewGamePanelListener());
        placeCenteredAlongYAxis(edit);
    }

    // EFFECTS: Prints information about the provided ship to the console
    private static String getShipInfo(Ship s) {
        String msg = s.getName() + "; COORDINATES: ";
        for (Coordinate c : s.getOccupiedSquares()) {
            msg += "(" + c.getPosX() + ", " + c.getPosY() + ") ";
        }
        return msg;
    }

    // MODIFIES: this
    // EFFECTS: adds information for all ships of player p to panel
    private void displayShips(Player p) {
        ArrayList<Ship> ships = p.getRemainingShips();
        for (Ship s : ships) {
            String shipInfo = getShipInfo(s);
            addGivenLabel(shipInfo);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a label with the given message to this panel
    private void addGivenLabel(String msg) {
        JLabel msgLabel = new JLabel(msg);
        placeCenteredAlongYAxis(msgLabel);
    }

    // MODIFIES: this
    // EFFECTS: adds continue button to panel
    private void addContinueButton() {
        next = new JButton("Continue");
        next.addActionListener(new NewGamePanelListener());

        placeCenteredAlongYAxis(next);
    }

    // MODIFIES: this
    // EFFECTS: performs necessary tasks to setup panel (i.e. adds defining
    // components)
    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new NewGamePanelListener());
        back.setBounds(new Rectangle(25, 100));
        placeCenteredAlongYAxis(back);
    }

    // MODIFIES: this
    // EFFECTS: adds input fields for player names to panel
    private void addInputFieldsStage1() {
        playerOneNameInput = new JTextField(NUM_NAME_INPUT_COLS);
        JPanel playerOneInputContainer = createTextInput("Name of Player 1:", playerOneNameInput);
        placeCenteredAlongYAxis(playerOneInputContainer);

        playerTwoNameInput = new JTextField(NUM_NAME_INPUT_COLS);
        JPanel playerTwoInputContainer = createTextInput("Name of Player 2:", playerTwoNameInput);
        placeCenteredAlongYAxis(playerTwoInputContainer);
    }

    // EFFECTS: returns a container panel with the provided test input field with a prompt (msg) preceeding it
    private JPanel createTextInput(String msg, JTextField tf) {
        JPanel container = new JPanel();

        JLabel prompt = new JLabel(msg);

        container.add(prompt);
        container.add(tf);

        container.setBounds(new Rectangle(20, 50));

        return container;
    }

    // MODIFIES: this
    // EFFECTS: adds header to this panel
    private void addHeader() {
        JLabel header = new JLabel("Please Enter the following information...");
        placeCenteredAlongYAxis(header);
    }

    // MODIFIES: this
    // EFFECTS: adds field for editing a given ship
    private void addShipEditorSelectorButton() {
        shipEditorSelector = new JTextField(10);
        JPanel textInput = createTextInput("Enter Name of Ship to Edit: ", shipEditorSelector);

        shipEditorSelectorSubmit = new JButton("Select");
        shipEditorSelectorSubmit.addActionListener(new NewGamePanelListener());

        textInput.add(shipEditorSelectorSubmit);

        placeCenteredAlongYAxis(textInput);
    }

    // MODIFIES: this
    // EFFECTS: sets panel to state 2
    private void setupState2() {
        currentSetupState = 2;
        setupPanel();
        setupPanelStage2();
    }

    // MODIFIES: this
    // EFFECTS: sets panel to state 3
    private void setupState3() {
        removeAll();
        currentSetupState = 3;
        setupPanel();
        setupPanelStage3();
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: sets panel to state 4; telling user to hide screen from player 1
    private void setupState4() {
        removeAll();
        currentSetupState = 4;
        setupPanel();
        setupPanelStage4();
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: sets panel to state 5; player 2 editing their ships
    private void setupState5() {
        removeAll();
        currentSetupState = 5;
        setupPanel();
        setupPanelStage5();
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: changes the panel to stage after the current stage
    private void moveToNextSetupStage() {
        if (currentSetupState == 1) {
            newGame = new Game(playerOneNameInput.getText(), playerTwoNameInput.getText());
            setupState2();
        } else if (currentSetupState == 2) {
            setupState3();
        } else if (currentSetupState == 3) {
            setupState4();
        } else if (currentSetupState == 4) {
            setupState5();
        } else if (currentSetupState == 5) {
            newGame.start();
            parentPlayer.getGameLauncher().addNewGame(newGame);
            addBackButton();
            addAlert("Game Successfully Added!");
        }
    }

    // MODIFIES: this
    // EFFECTS: changes panel to reflect a player editing their ships
    private void setupSelectShipToEditPanel(Player p) {
        removeAll();
        setupPanel();
        addGivenLabel(p.getName() + "is editing their ships!");
        addGivenLabel(newGame.getPlayerOne().getName() + "'s Ships are shown below:");
        displayShips(p);
        addShipEditorSelectorButton();
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: adds input fields for changing coordinates of a ship
    private void addInputsForShip(Ship s) {
        newXCoordinates = new ArrayList<JTextField>();
        newYCoordinates = new ArrayList<JTextField>();

        ArrayList<Coordinate> coords = s.getOccupiedSquares();

        for (int i = 0; i < coords.size(); i++) {
            JPanel coordXContainer = new JPanel();
            JPanel coordYContainer = new JPanel();

            JLabel labelX = new JLabel("x" + (i + 1));
            JLabel labelY = new JLabel("y" + (i + 1));

            JTextField coordXField = new JTextField("" + coords.get(i).getPosX(), 2);
            JTextField coordYField = new JTextField("" + coords.get(i).getPosY(), 2);

            newXCoordinates.add(coordXField);
            newYCoordinates.add(coordYField);

            coordXContainer.add(labelX);
            coordXContainer.add(coordXField);

            coordYContainer.add(labelY);
            coordYContainer.add(coordYField);

            placeCenteredAlongYAxis(coordXContainer);
            placeCenteredAlongYAxis(coordYContainer);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a submit button for the screen where the player edits their
    // ships
    private void addShipCoordinateSubmitButton() {
        shipCoordinateSubmitButton = new JButton("Submit");
        shipCoordinateSubmitButton.addActionListener(new NewGamePanelListener());

        placeCenteredAlongYAxis(shipCoordinateSubmitButton);
    }

    // MODIFIES: this
    // EFFECTS: changes panel to reflect a player editing the coordinates of one of
    // their ships
    private void setupEditShipPanel(Ship s, Player p) {
        removeAll();
        addBackButton();
        addGivenLabel("Enter new coordinates for the Following Ship...");
        String shipInfo = getShipInfo(s);
        addGivenLabel(shipInfo);
        addInputsForShip(s);
        addShipCoordinateSubmitButton();
    }

    // REQUIRES: newGame is initialized, currentSetupState == 3 or == 5
    // EFFECTS: selects current player
    private Player selectCurrentEditingPlayer() {
        if (currentSetupState == 3) {
            return newGame.getPlayerOne();
        } else if (currentSetupState == 5) {
            return newGame.getPlayerTwo();
        } else {
            return null; // TODO: come and fix this up with try catches
        }
    }

    // EFFECTS: returns the ship with the given name, or throws NoSuchShipException
    // if
    // no such ship exists
    private Ship getShipByName(String name, ArrayList<Ship> ships) throws NoSuchShipException {
        for (Ship s : ships) {
            if (s.getName().equals(name)) {
                return s;
            }
        }
        throw new NoSuchShipException();
    }

    // MODIFIES: this
    // EFFECTS: adds text to this jpanel to alert the user of some message
    private void addAlert(String msg) {
        if (this.isAncestorOf(this.alert)) {
            remove(alert);
        }
        alert = new JLabel(msg);
        placeCenteredAlongYAxis(alert);
        this.repaint();
        this.revalidate();
    }

    // EFFECTS: returns the coordinates submitted by the user as coordinate objects
    private ArrayList<Coordinate> getSubmittedCoords() {
        ArrayList<Coordinate> newCoords = new ArrayList<Coordinate>();
        for (int i = 0; i < newXCoordinates.size(); i++) {
            int newXCoord = Integer.valueOf(newXCoordinates.get(i).getText());
            int newYCoord = Integer.valueOf(newYCoordinates.get(i).getText());

            newCoords.add(new Coordinate(newXCoord, newYCoord));
        }
        return newCoords;
    }

    // MODIFIES: this
    // EFFECTS: receives and attempts to change the coordinates of the
    // given ship to the provided coordinates. If the coordinates are
    // invalid, the appropriate exception is thrown
    private void submitNewShipCoordinates(Ship s) throws InvalidCoordinateSelectionException {
        ArrayList<Coordinate> newCoords = getSubmittedCoords();

        boolean coordArraysSameLength = newCoords.size() == shipToEdit.getOccupiedSquares().size();
        boolean validNewCoords = Coordinate.colinearAndParallelToAxis(newCoords);
        if (!coordArraysSameLength) {
            throw new CoordArraysNotSameLengthException();
        } else if (!validNewCoords) {
            throw new InvalidCoordinateSelectionException();
        } else {
            selectCurrentEditingPlayer().moveShip(shipToEdit.getName(), newCoords);
        }
    }

    // MODIFIES: this
    // EFFECTS: performs necessary actions when user submits new ship location
    private void handleShipSelectorSubmitButton() {
        System.out.println("submitting...");
        Player p = selectCurrentEditingPlayer();
        try {
            shipToEdit = getShipByName(shipEditorSelector.getText(), p.getRemainingShips());
            setupEditShipPanel(shipToEdit, p);
            System.out.println("Ship selected!");
        } catch (NoSuchShipException ex) {
            addAlert("No such ship...");
        }
    }

    // MODIFIES: this
    // EFFECTS: handles user submitted coordinate for location of new ship
    private void handleShipCoordinateSubmit() {
        System.out.println("submitted new coords!");
        try {
            submitNewShipCoordinates(shipToEdit);
            if (currentSetupState == 3) {
                setupState3();
            } else {
                setupState5();
            }
        } catch (InvalidCoordinateSelectionException ex) {
            addAlert("Invalid Coordinate selection...");
        }
    }

    // Action listener class for buttons
    private class NewGamePanelListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: handles button actions
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(back)) {
                removeSelf();
                parentPlayer.setLauncherTo(new GameLauncherPanel(parentPlayer));
                // parentPlayer.refresh();
            } else if (e.getSource().equals(next)) {
                removeAll();
                moveToNextSetupStage();
                refresh();
            } else if (e.getSource().equals(edit)) {
                removeAll();
                Player p = selectCurrentEditingPlayer();
                setupSelectShipToEditPanel(p);
                refresh();
            } else if (e.getSource().equals(shipEditorSelectorSubmit)) {
                handleShipSelectorSubmitButton();
            } else if (e.getSource().equals(shipCoordinateSubmitButton)) {
                handleShipCoordinateSubmit();
            }
        }
    }
}
