package ui.panels;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import model.Game;
import ui.BattleShipPlayer;

public class GamePlayerPanel extends FullScreenYCenteredPanel {

    private JButton back;
    
    private Game game;

    public GamePlayerPanel(BattleShipPlayer parentPlayer, Game g) {
        super(parentPlayer);
        setupPanel();
    }

    // MODIFIES:
    // EFFECTS: adds all information about the current game and the current player's
    //  turn to the panel
    @Override
    protected void setupPanel() {
        addBackButton();

    }

    // MODIFIES: this
    // EFFECTS: adds back button to panel
    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new GamePlayerPanelListener());
        back.setBounds(new Rectangle(25, 100));
        placeCenteredAlongYAxis(back);
    }
    
    private class GamePlayerPanelListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: returns user to game launcher
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(back)) {
                removeSelf();
                parentPlayer.add(new GameLauncherPanel(parentPlayer));
                parentPlayer.refresh();
            }
        }
    }
}
