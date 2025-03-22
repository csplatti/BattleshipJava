package ui.panels;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import org.w3c.dom.events.MouseEvent;

import model.GameLauncher;
import persistence.JsonReader;
import ui.BattleShipPlayer;
import ui.ConsoleGamePlayer;

// CITATION: This class was templated from the GamePanel class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// panel in which the battleship game is rendered
public class GameLauncherPanel extends JPanel {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    private BattleShipPlayer parentPlayer;

    private JButton viewOngoingGamesButton;
    private JButton newGameButton;
    private JButton loadLastSaveButton;
    private JButton saveCurrentGames;

    private JsonReader jReader;

    private JLabel alert;

    public GameLauncherPanel(BattleShipPlayer parentPlayer) {
        super();
        this.parentPlayer = parentPlayer;
        this.jReader = new JsonReader(BattleShipPlayer.READER_PATH);
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));

        setupPanel();
    }

    // MODIFIES: this
    // EFFECTS: adds all defining components to panel
    private void setupPanel() {
        System.out.println(this.getLayout());
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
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

        //this.repaint();
        //this.revalidate();
    }

    // MODIFIES b, this
    // EFFECTS: sets size of specified button and adds to this panel along center verital axis.
    private void setupNewButton(JButton b) {
        b.addActionListener(new buttonClickListener());
        b.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(b);
    }

    // MODIFIES: this, c
    // EFFECTS: places component c on this panel along the central vertical axis
    private void placeCenteredAlongYAxis(JComponent c) {
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.add(c);
    }

    private void addAlert(String msg) {
        if (this.isAncestorOf(this.alert)) {
            remove(alert);
        }
        alert = new JLabel(msg);
        placeCenteredAlongYAxis(alert);
        this.repaint();
        this.revalidate();
    }

    // MODIFIES: parentPlayer
    // EFFECTS: removes self from parentPlayer
    private void removeSelf() {
        System.out.println("test");
        parentPlayer.remove(this);
    }

    // MODIFIES: this
    // EFFECTS: loads last saved game launcher into this.parentPlayer.gameLauncher
    private void loadLastSave() {
        try {
            GameLauncher lastSave = jReader.read();
            parentPlayer.setGameLauncher(lastSave);
            addAlert("Save Successfully Loaded!");
        } catch (IOException ex) {
            addAlert("Error Loading Save!");
            System.out.println("IOException");
        }
        //ConsoleGamePlayer.viewGameList(parentPlayer.getGameLauncher());
    }


    // CITATION for centreString method
    //  This method was DIRECTLY LIFTED from the DrawingEditor class in the CPSC210 SimpleDrawingPlayer-Starter Repo
    //      link to repo: https://github.students.cs.ubc.ca/CPSC210/SimpleDrawingPlayer-Starter

    // provides action listener functions for buttons
    private class buttonClickListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: performs necessary action when one of the buttons is pressed
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(viewOngoingGamesButton)) {
                System.out.println("Viewing Ongoing Games...");
                ConsoleGamePlayer.viewGameList(parentPlayer.getGameLauncher());
            } else if (e.getSource().equals(newGameButton)){
                System.out.println("Creating New Game...");
            } else if (e.getSource().equals(loadLastSaveButton)) {
                System.out.println("Loading last Save...");
                loadLastSave();
            } else if (e.getSource().equals(saveCurrentGames)) {
                System.out.println("Saving Current Games...");
            } else {
                System.out.println("How did we get here..."); // should never happen
            }
        }
    }

    
}
