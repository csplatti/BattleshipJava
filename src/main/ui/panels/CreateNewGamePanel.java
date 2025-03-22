package ui.panels;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import ui.BattleShipPlayer;

public class CreateNewGamePanel extends FullScreenYCenteredPanel {

    private JButton back;

    public CreateNewGamePanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        setupPanel();
    }

    @Override
    protected void setupPanel() {
        addBackButton();
    }
    
    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new GameListViewerButtonListener());
        back.setBounds(new Rectangle(25, 100));
        placeCenteredAlongYAxis(back);
    }

    // Action listener class for buttons
    private class GameListViewerButtonListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: returns user to game launcher
        @Override
        public void actionPerformed(ActionEvent e) {
            removeSelf();
            parentPlayer.add(new GameLauncherPanel(parentPlayer));
            parentPlayer.refresh();
        }
    }
}
