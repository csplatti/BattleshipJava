package ui;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;

// CITATION: This class was templated from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// Represents main window in which battleship game is played
public class BattleShipPlayer extends JFrame {

    // CITATION for BattleShipPlayer constructor
    //  This method was DIRECTLY LIFTED from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
    //      link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // EFFECTS: sets up all necessary components to run the BattleShip GUI
    public BattleShipPlayer() {
        super("Space Invaders");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setUndecorated(false);
        add(new GamePanel(this));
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
    }

    // CITATION for centreOnScreen method
    //  This method was DIRECTLY LIFTED from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
    //      link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // Centres frame on desktop
	// modifies: this
	// effects:  location of frame is set so frame is centred on desktop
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

    public static void main(String[] args) {
        new BattleShipPlayer();
    }
}
