package ui;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Rectangle;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

// CITATION: This class was templated from the GamePanel class in the CPSC210 BO2-SpaceInvadersBase Repo
//  link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

// panel in which the battleship game is rendered
public class GamePanel extends JPanel {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    public GamePanel() {
        super();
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
        JButton viewOngoingGamesButton = new JButton("View Ongoing Games");
        viewOngoingGamesButton.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(viewOngoingGamesButton);

        JButton newGameButton = new JButton("Create New Game");
        newGameButton.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(newGameButton);

        JButton loadLastSave = new JButton("Load Last Save");
        loadLastSave.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(loadLastSave);

        JButton saveCurrentGames = new JButton("Save Current Games");
        saveCurrentGames.setBounds(new Rectangle(200, 75));
        placeCenteredAlongYAxis(saveCurrentGames);





        //this.repaint();
        //this.revalidate();
    }

    // MODIFIES: this, c
    // EFFECTS: places component c on this panel along the central vertical axis
    private void placeCenteredAlongYAxis(JComponent c) {
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.add(c);
    }


    // CITATION for centreString method
    //  This method was DIRECTLY LIFTED from the GamePanel class in the CPSC210 BO2-SpaceInvadersBase Repo
    //      link to repo: https://github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase

    // Centres a string on the screen
	// modifies: g
	// effects:  centres the string str horizontally onto g at vertical position yPos
	// private void centreString(String str, Graphics g, FontMetrics fm, int yPos) {
	// 	int width = fm.stringWidth(str);
	// 	g.drawString(str, (WINDOW_WIDTH - width) / 2, yPos);
	// }
}
