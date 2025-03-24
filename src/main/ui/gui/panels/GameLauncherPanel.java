package ui.gui.panels;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JLabel;

import model.GameLauncher;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.ConsoleGamePlayer;
import ui.gui.BattleShipPlayer;

// CITATION: This class was templated from the GamePanel class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// panel in which the battleship game is rendered
public class GameLauncherPanel extends FullScreenYCenteredPanel {
    private JButton viewOngoingGamesButton;
    private JButton newGameButton;
    private JButton loadLastSaveButton;
    private JButton saveCurrentGames;

    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    private JLabel alert;

    public GameLauncherPanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        this.jsonReader = new JsonReader(BattleShipPlayer.SAVE_FILE_PATH);
        this.jsonWriter = new JsonWriter(BattleShipPlayer.SAVE_FILE_PATH);

        setupPanel();
    }

    // MODIFIES: this
    // EFFECTS: adds all defining components to panel
    protected void setupPanel() {
        addText();
        addButtons();
    }

    // MODIFIES: this
    // EFFECTS: adds text to this panel
    private void addText() {
        JLabel header = new JLabel("Welcome to the BattleShip Launcher. Select one of the options below...");
        placeCenteredAlongYAxis(header);
    }

    // MODIFIES: this
    // EFFECTS: adds buttons to this panel
    private void addButtons() {
        viewOngoingGamesButton = new JButton("View Ongoing Games");
        setupNewButton(viewOngoingGamesButton);

        newGameButton = new JButton("Create New Game");
        setupNewButton(newGameButton);

        loadLastSaveButton = new JButton("Load Last Save");
        setupNewButton(loadLastSaveButton);

        saveCurrentGames = new JButton("Save Current Games");
        setupNewButton(saveCurrentGames);

        // this.repaint();
        // this.revalidate();
    }

    // MODIFIES b, this
    // EFFECTS: sets size of specified button and adds to this panel along center
    // verital axis.
    private void setupNewButton(JButton b) {
        b.addActionListener(new ButtonClickListener());
        b.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(b);
    }

    // MODIFIES: this
    // EFFECTS: adds text to this jpanel to alert the user of some message
    public void addAlert(String msg) {
        if (this.isAncestorOf(this.alert)) {
            remove(alert);
        }
        alert = new JLabel(msg);
        placeCenteredAlongYAxis(alert);
        this.repaint();
        this.revalidate();
    }

    // EFFECTS: changes the current panel to the provided FullSCreenYCenteredPanel
    private void addNewFullscreenPanel(FullScreenYCenteredPanel jp) {
        parentPlayer.setLauncherTo(jp);
    }

    // MODIFIES: this
    // EFFECTS: loads last saved game launcher into this.parentPlayer.gameLauncher
    private void loadLastSave() {
        try {
            GameLauncher lastSave = jsonReader.read();
            parentPlayer.setGameLauncher(lastSave);
            addAlert("Save Successfully Loaded!");
        } catch (IOException ex) {
            addAlert("Error Loading Save!");
            System.out.println("IOException");
        }
        parentPlayer.refresh();
    }

    // MODIFIES: this
    // EFFECTS: changes screen to game list panel
    private void switchToNewFSPanel(FullScreenYCenteredPanel fsp) {
        ConsoleGamePlayer.viewGameList(parentPlayer.getGameLauncher());
        removeSelf();
        addNewFullscreenPanel(fsp);
        parentPlayer.refresh();
    }

    // EFFECTS: saves current game to the save file
    private void saveCurrentGame() {
        try {
            jsonWriter.open();
            jsonWriter.write(parentPlayer.getGameLauncher());
            jsonWriter.close();
            addAlert("Save Successfully Loaded!");
        } catch (IOException ex) {
            addAlert("Error Saving File!");
            System.out.println("IOException");
        }
        parentPlayer.refresh();
        // ConsoleGamePlayer.viewGameList(parentPlayer.getGameLauncher());
    }

    // CITATION for centreString method
    // This method was DIRECTLY LIFTED from the DrawingEditor class in the CPSC210
    // SimpleDrawingPlayer-Starter Repo
    // link to repo:
    // https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter

    // provides action listener functions for buttons
    private class ButtonClickListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: performs necessary action when one of the buttons is pressed
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(viewOngoingGamesButton)) {
                // System.out.println("Viewing Ongoing Games...");
                switchToNewFSPanel(new GameListViewerPanel(parentPlayer));
            } else if (e.getSource().equals(newGameButton)) {
                System.out.println("Creating New Game...");
                switchToNewFSPanel(new CreateNewGamePanel(parentPlayer));
            } else if (e.getSource().equals(loadLastSaveButton)) {
                // System.out.println("Loading last Save...");
                loadLastSave();
            } else if (e.getSource().equals(saveCurrentGames)) {
                // System.out.println("Saving Current Games...");
                saveCurrentGame();
            } else {
                System.out.println("How did we get here..."); // should never happen
            }
        }
    }

}
