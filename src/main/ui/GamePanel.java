package ui;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;

// CITATION: This class was templated from the GamePanel class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// panel in which the battleship game is rendered
public class GamePanel extends JPanel {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 400;

    public GamePanel() {
        super();
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
    }
}
