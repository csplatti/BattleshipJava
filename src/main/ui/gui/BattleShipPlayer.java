package ui.gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Toolkit;

import javax.swing.JFrame;

import model.GameLauncher;
import ui.gui.panels.FullScreenYCenteredPanel;
import ui.gui.panels.GameLauncherPanel;

// CITATION: This class was templated from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// Represents main window in which battleship game is played
public class BattleShipPlayer extends JFrame {
    public static final String SAVE_FILE_PATH = "./data/lastGameLauncherSave.json";

    private GameLauncher gameLauncher;

    private boolean atLauncher;

    // CITATION for BattleShipPlayer constructor
    // This method was DIRECTLY LIFTED from the SpaceInvaders class in the CPSC210
    // BO2-SpaceInvadersBase Repo
    // link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // EFFECTS: sets up all necessary components to run the BattleShip GUI
    public BattleShipPlayer() {
        super("BattleShip");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false);
        // try {
        //     TimeUnit.SECONDS.sleep(2);
        // } catch (InterruptedException e) {
        //     // cuts splash page short
        // }
        // removeAll();
        setLauncherTo(new GameLauncherPanel(this));
        // add(new GameSplashPagePanel());
        pack();
        centreOnScreen();
        setVisible(true);
        gameLauncher = new GameLauncher();
        // repaint();
    }

    // MODIFIES: this
    // EFFECTS: returns player to launcher state
    public void setLauncherTo(FullScreenYCenteredPanel p) {
        add(p);
        if (p instanceof GameLauncherPanel) {
            atLauncher = true;
        } else {
            atLauncher = false;
        }
        refresh();
    }

    // MODIFIES: this
    // EFFECTS: adds logo to game launcher panel if at game launcher screen
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        if (atLauncher) {
            g.setFont(new Font("Impact", 3, 40));

            g.setColor(Color.GRAY);
            // g.fillRect(300, 500, 400, 50);

            g.fillRect(460, 250, 20, 180);
            g.fillArc(300, 300, 400, 200, 180, 180);

            g.setColor(Color.RED);
            g.fillRect(480, 250, 80, 60);

            g.setColor(Color.BLACK);
            g.drawString("BATTLESHIP", FullScreenYCenteredPanel.WINDOW_WIDTH / 2 - 75, 450);

            g.setColor(new Color(247, 125, 17));
            g.fillOval(345, 375, 60, 60);

            g.setColor(Color.RED);
            g.fillOval(345 + 10, 375 + 10, 40, 40);

            g.setColor(Color.BLACK);
            g.fillOval(650, 420, 20, 20);

            g.fillOval(550, 470, 20, 20);
        }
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
