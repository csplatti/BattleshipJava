package ui;

import javax.swing.JFrame;

// CITATION: This class was templated from the SpaceInvaders class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// Represents main window in which battleship game is played
public class BattleShipPlayer extends JFrame {

    public BattleShipPlayer() {
        super("Space Invaders");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setUndecorated(false);
        add(new GamePanel());
		// game = new SIGame();
		// gp = new GamePanel(game);
		// sp = new ScorePanel(game);
		// add(gp);
		// add(sp, BorderLayout.NORTH);
		// addKeyListener(new KeyHandler());
		pack();
		// centreOnScreen();
		setVisible(true);
		// addTimer();
    }
    public static void main(String[] args) {
        new BattleShipPlayer();
    }
}
