package ui.panels;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Game;
import ui.BattleShipPlayer;
import ui.panels.Exceptions.InvalidIndexException;

public class GameListViewerPanel extends FullScreenYCenteredPanel {

    private ArrayList<Game> games;

    private JButton back;
    private JButton playButton;

    private JButton remove;
    private JTextField removeInput;

    private JTextField gameSelectorInput;

    private JLabel alert;

    public GameListViewerPanel(BattleShipPlayer parentPlayer) {
        super(parentPlayer);
        this.games = parentPlayer.getGameLauncher().getGameList();
        setupPanel();
    }

    protected void setupPanel() {
        addBackButton();
        addHeader();
        generateGameList();
        addGameSelector();
        addGameRemover();
    }

    private void addGameRemover() {
        if (games.isEmpty()) {
            return;
        }
        JPanel removeContainer = new JPanel();

        if (games.size() > 1) {
            JLabel removeLabel = new JLabel("Enter an index to remove");
            removeContainer.add(removeLabel);

            removeInput = new JTextField(numColumnsForInputFields());

            removeContainer.add(removeInput);
        }

        remove = new JButton("Remove");
        remove.addActionListener(new GameListViewerButtonListener());
        removeContainer.add(remove);

        placeCenteredAlongYAxis(removeContainer);
    }

    private String getPlayGameInputMessage() {
        if (games.isEmpty()) {
            return "No Games to Play!";
        } else if (games.size() == 1) {
            return "Press play to play the only game!";
        } else {
            return "Enter game index:";
        }
    }

    private void addGameSelector() {
        JPanel container = new JPanel();

        String msg = getPlayGameInputMessage();
        JLabel msgLabel = new JLabel(msg);

        playButton = new JButton("Play");
        playButton.setBounds(new Rectangle(10, 5));
        playButton.addActionListener(new GameListViewerButtonListener());

        int numColumns;
        numColumns = numColumnsForInputFields();
        gameSelectorInput = new JTextField(numColumns);

        container.add(msgLabel);
        if (games.isEmpty()) {
            container.setBounds(new Rectangle(50, 10));
            placeCenteredAlongYAxis(container);
            return;
        }
        if (games.size() > 1) {
            container.add(gameSelectorInput);
        }
        container.add(playButton);

        container.setBounds(new Rectangle(50, 10));
        placeCenteredAlongYAxis(container);
    }

    // EFFECTS: produces the number of columns (same as number of digits) necessary
    // for the text field to fit all possible indeces
    private int numColumnsForInputFields() {
        int numColumns;
        if (games.size() == 0) {
            numColumns = 0;
        } else {
            numColumns = Math.max(1, (int) Math.ceil(Math.log10(games.size())));
        }
        return numColumns;
    }

    // MODIFIES: this
    // EFFECTS: adds back button to panel
    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new GameListViewerButtonListener());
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

    // MODIFIES: this
    // EFFECTS: removes the specified index, or the only game in the list from the
    // game list
    private void handleRemove() {
        if (games.size() == 1) {
            games.remove(0);
        } else {
            int removalIndex = Integer.valueOf(removeInput.getText());
            games.remove(removalIndex);
        }

    }

    // MODIFIES: this
    // EFFECTS: creates new GamePlayerPanel with the selected game
    //  if the selected index is valid. Otherwise throws InvalidIndexException
    private void playSelectedGame() throws InvalidIndexException {
        int index;
        if (games.size() == 1) {
            index = 0;
        } else {
            index = Integer.valueOf(gameSelectorInput.getText());
        }
        if (index < 0 || index >= games.size()) {
            throw new InvalidIndexException();
        } else {
            removeSelf();
            parentPlayer.add(new GamePlayerPanel(parentPlayer, games.get(index)));
            parentPlayer.refresh();
        }
    }

    // MODIFIES: this
    // EFFECTS: adds text to this jpanel to alert the user of some message
    public void addAlert(String msg) {
        if (this.isAncestorOf(this.alert)) {
            remove(alert);
        }
        alert = new JLabel(msg);
        placeCenteredAlongYAxis(alert);
        this.repaint();
        this.revalidate();
    }

    private class GameListViewerButtonListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: returns user to game launcher
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(back)) {
                removeSelf();
                parentPlayer.add(new GameLauncherPanel(parentPlayer));
                parentPlayer.refresh();
            } else if (e.getSource().equals(remove)) {
                handleRemove();
                removeSelf();
                parentPlayer.add(new GameListViewerPanel(parentPlayer));
                parentPlayer.refresh();
            } else if (e.getSource().equals(playButton)) {
                try {
                    playSelectedGame();
                } catch (InvalidIndexException ex) {
                    addAlert("Invalid index...");
                }
            }
        }
    }

}
