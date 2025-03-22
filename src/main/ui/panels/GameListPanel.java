package ui.panels;

import java.awt.Component;
import java.util.ArrayList;

import javax.swing.JComponent;
import javax.swing.JLabel;

import model.Game;
import ui.BattleShipPlayer;

public class GameListPanel extends FullScreenYCenteredPanel {

    private ArrayList<Game> games;

    public GameListPanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        setupPanel();
    }

    protected void setupPanel() {
        addHeader();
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
        this.removeAll();
        for (int i = 0; i < games.size(); i++) {
            addGameComponent(i, games.get(i));
        }
    }
            
    // MODIFIES: this
    // EFFECTS: adds specified game with index i to panel
    private void addGameComponent(int i, Game game) {
        JLabel gameLabel = new JLabel(getGameIconText(i, game));
        placeCenteredAlongYAxis(gameLabel);
    }

    // EFFECTS: returns the string to be added to each game icon
    private String getGameIconText(int i, Game game) {
        return i + ": " + game.getPlayerOne() + " v.s. " + game.getPlayerTwo() + "; " + game.getWinStatus();
    }

}
