package ui.panels;

import java.awt.Component;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;

import model.Game;
import ui.BattleShipPlayer;

public class GameListViewerPanel extends FullScreenYCenteredPanel {

    private ArrayList<Game> games;

    private JButton back;

    public GameListViewerPanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        this.games = parentPlayer.getGameLauncher().getGameList();
        setupPanel();
    }

    protected void setupPanel() {
        addBackButton();
        addHeader();
        generateGameList();
    }

    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new BackButtonListener());
        back.setBounds(new Rectangle(25, 100));
        placeCenteredAlongYAxis(back);

    }

    // MODIFIES: this
    // EFFECTS: adds header to panel
    private void addHeader() {
        JLabel header = new JLabel("Current Game List:");
        placeCenteredAlongYAxis(header);
    }

    // MODIFIES: this
    // EFFECTS: creates game list icons and adds to panel
    public void generateGameList() {
        for (int i = 0; i < games.size(); i++) {
            addGameComponent(i, games.get(i));
        }
        this.refresh();
    }

    // MODIFIES: this
    // EFFECTS: repaints and revalidates this jpanel
    public void refresh() {
        this.repaint();
        this.revalidate();
    }
            
    // MODIFIES: this
    // EFFECTS: adds specified game with index i to panel
    private void addGameComponent(int i, Game game) {
        JLabel gameLabel = new JLabel(getGameIconText(i, game));
        placeCenteredAlongYAxis(gameLabel);
    }

    // EFFECTS: returns the string to be added to each game icon
    private String getGameIconText(int i, Game game) {
        String p1 = game.getPlayerOne().getName();
        String p2 = game.getPlayerTwo().getName();
        String gameName = p1 + " v.s. " + p2 + "; ";
        return i + ": " + gameName + game.getWinStatus();
    }

    private class BackButtonListener implements ActionListener {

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
