package ui;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;

import model.GameLauncher;
import ui.panels.GameLauncherPanel;

// CITATION: This class was templated from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// Represents main window in which battleship game is played
public class BattleShipPlayer extends JFrame {
    public static final String SAVE_FILE_PATH = "./data/lastGameLauncherSave.json";

    GameLauncher gameLauncher;

    // CITATION for BattleShipPlayer constructor
    // This method was DIRECTLY LIFTED from the SpaceInvaders class in the CPSC210
    // BO2-SpaceInvadersBase Repo
    // link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // EFFECTS: sets up all necessary components to run the BattleShip GUI
    public BattleShipPlayer() {
        super("Space Invaders");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);
        add(new GameLauncherPanel(this));
        // game = new SIGame();
        // gp = new GamePanel(game);
        // sp = new ScorePanel(game);
        // add(gp);
        // add(sp, BorderLayout.NORTH);
        // addKeyListener(new KeyHandler());
        pack();
        centreOnScreen();
        setVisible(true);
        // addTimer();
        gameLauncher = new GameLauncher();
    }

    // CITATION for centreOnScreen method
    // This method was DIRECTLY LIFTED from the SpaceInvaders class in the CPSC210
    // BO2-SpaceInvadersBase Repo
    // link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // MODIFIES: this
    // EFFECTS: location of frame is set so frame is centred on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

    // MODIFIES: this
    // EFFECTS: Removes component from this JFrame
    public void remove(Component c) {
        super.remove(c);
        this.repaint();
        this.revalidate();
    }

    // EFFECTS: returns this game launcher
    public GameLauncher getGameLauncher() {
        return this.gameLauncher;
    }

    // MODIFIES: this
    // EFFECTS: sets gameLauncher to provided gl
    public void setGameLauncher(GameLauncher gl) {
        this.gameLauncher = gl;
    }

    // EFFECTS: repaints and revalidates this jframe
    public void refresh() {
        this.repaint();
        this.revalidate();
    }

    public static void main(String[] args) {
        new BattleShipPlayer();
    }
}
