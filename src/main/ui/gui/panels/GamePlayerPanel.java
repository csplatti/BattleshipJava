package ui.gui.panels;

import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

import model.Board;
import model.Coordinate;
import model.Game;
import model.GamePiece;
import model.Ship;
import ui.gui.BattleShipPlayer;
import ui.gui.panels.exceptions.AlreadyAttackedException;
import ui.gui.panels.exceptions.EmptyAttackException;

// represents panel through which user plays games
public class GamePlayerPanel extends FullScreenYCenteredPanel {
    private static final int DEFAULT_GRID_SQUARE_SIZE = 15;

    private JButton back;
    private JButton next;
    private JButton submitAttack;

    private JTextField attackXInputField;
    private JTextField attackYInputField;

    private JLabel alert;
    private JLabel attackFeedbackLabel;
    
    private Game game;

    // MODIFIES: this
    // EFFECTS: sets game to given game and initializes attackFeedbackLabel 
    //   (to avoid null pointers later, not ideal I know)
    //  and sets up game
    public GamePlayerPanel(BattleShipPlayer parentPlayer, Game g) {
        super(parentPlayer);
        game = g;
        attackFeedbackLabel = new JLabel("");
        setupPanel();
    }

    // MODIFIES: this
    // EFFECTS: adds all information about the current game and the current player's
    //  turn to the panel
    @Override
    protected void setupPanel() {
        if (game.isOver()) {
            initiateGameOver();
        } else {
            addBackButton();
            addGameHeader();
            addTurnIndicator();
            addContinueButton();
        }
    }

    // MODIFIES: this
    // EFFECTS: adds continue button to
    private void addContinueButton() {
        next = new JButton("Initiate Turn");
        next.addActionListener(new GamePlayerPanelListener());
        placeCenteredAlongYAxis(next);
    }

    // MODIFIES: this
    // EFFECTS: adds label indicating which player's turn it is
    private void addTurnIndicator() {
        String msg = "It is \"" + game.getTurnPlayer().getName() + "\"'s turn..."; 
        addGivenLabel(msg);
        addGivenLabel("Hide the screen from \"" + game.getOpposingPlayer().getName() + "\"!");
    }

    // MODIFIES: this
    // EFFECTS: adds a given label with the provided message to the JPanel
    private void addGivenLabel(String msg) {
        JLabel msgLabel = new JLabel(msg);
        placeCenteredAlongYAxis(msgLabel);
    }

    // MODIFIES: this
    // EFFECTS: adds title of game to panel
    private void addGameHeader() {
        String p1 = game.getPlayerOne().getName();
        String p2 = game.getPlayerTwo().getName();

        String newHeader = "Playing game: " + p1 + " v.s. " + p2;

        addGivenLabel(newHeader);
    }

    // MODIFIES: this
    // EFFECTS: adds back button to panel
    private void addBackButton() {
        back = new JButton("Back to launcher");
        back.addActionListener(new GamePlayerPanelListener());
        back.setBounds(new Rectangle(25, 100));
        placeCenteredAlongYAxis(back);
    }

    // EFFECTS: returns corresponding string for piece at coordinate of ship board
    private String getPieceFromBoard(int row, int col, Board b) {
        if (row == 0 && col == 0) {
            return "";
        } else if (row == 0) {
            return (col - 1) + "";
        } else if (col == 0) {
            return (row - 1) + "";
        }

        GamePiece piece = b.getPieceAtCoord(new Coordinate(col - 1, row - 1));

        if (piece.equals(GamePiece.MISS)) {
            return "M";
        } else if (piece.equals(GamePiece.HIT)) {
            return "H";
        } else if (piece.equals(GamePiece.SHIP)) {
            return "S";
        } else {
            return "";
        }
    }

    // EFFECTS: creates a jpanel to displaly the current player's ship board
    private JPanel createShipBoardPanel(JPanel newPanel) {
        // JPanel newPanel = new JPanel();

        String playerName = game.getTurnPlayer().getName();
        newPanel.add(new JLabel(playerName + "'s Ship Board:"));

        JTable gameBoard = createBoardGrid(game.getTurnPlayer().getShipBoard());

        newPanel.add(gameBoard);

        return newPanel;
    }

    // EFFECTS: creates a jpanel to display the current player's attack board
    private JPanel addAttackBoardPanel(JPanel newPanel) {
        // JPanel newPanel = new JPanel();

        String playerName = game.getTurnPlayer().getName();
        newPanel.add(new JLabel(playerName + "'s Attack Board:"));

        JTable gameBoard = createBoardGrid(game.getTurnPlayer().getAttackBoard());

        newPanel.add(gameBoard);

        return newPanel;
    }

    // EFFECTS: creates a JTable to represent the values in the given board
    private JTable createBoardGrid(Board b) {
        // CITATION (source: https://docs.oracle.com/javase/7/docs/api/javax/swing/JTable.html)
        //  The code for tableModel was templated/copied from the documentation above
        TableModel tableModel = new AbstractTableModel() {
            public int getColumnCount() { 
                return 11; 
            }

            public int getRowCount() { 
                return 11;
            }

            public Object getValueAt(int row, int col) {
                return getPieceFromBoard(row, col, b); 
            }
        };

        JTable gameBoard = new JTable(tableModel);
        for (int i = 0; i < Board.MAX_BOARD_SIZE + 1; i++) {
            gameBoard.getColumnModel().getColumn(i).setPreferredWidth(DEFAULT_GRID_SQUARE_SIZE);
        }
        gameBoard.setRowHeight(DEFAULT_GRID_SQUARE_SIZE);
        gameBoard.setGridColor(Color.black);
        gameBoard.setShowGrid(true);
        return gameBoard;
    }

    // MODIFIES: this
    // EFFECTS: creates panels for player boards and adds to panel
    private void drawPlayerBoards() {
        JPanel container = new JPanel();

        createShipBoardPanel(container);
        addAttackBoardPanel(container);

        container.setBounds(new Rectangle(200, 75));

        this.add(container);
    }

    // MODIFIES: this
    // EFFECTS: adds panel displaying which ships have been sunk so far by the current player
    private void showShipsSunkSoFar() {
        ArrayList<Ship> sunkShips = game.getOpposingPlayer().getShipsSunk();

        String currentPlayerName = game.getTurnPlayer().getName();
        String opposingPlayerName = game.getOpposingPlayer().getName();

        if (sunkShips.isEmpty()) {
            addGivenLabel(currentPlayerName + " has sunk none of " + opposingPlayerName + "'s ships!");
            return;
        }
        addGivenLabel(currentPlayerName + " has sunken " + opposingPlayerName + "'s ...");

        for (Ship s : sunkShips) {
            addGivenLabel("- " + s.getName());
        }
    }

    // MODIFIES: this
    // EFFECTS: adds input field and submit button for user to send an attack on their turn
    private void addAttackInputField() {
        JPanel container = new JPanel();

        attackXInputField = new JTextField(2);
        JPanel subX = getAttackInputSubContainer("x: ", attackXInputField);
        attackYInputField = new JTextField(2);
        JPanel subY = getAttackInputSubContainer("y: ", attackYInputField);

        submitAttack = new JButton("Attack");

        submitAttack.addActionListener(new GamePlayerPanelListener());

        container.add(subX);
        container.add(subY);
        container.add(submitAttack);
        container.add(attackFeedbackLabel);

        this.add(container);
    }

    // EFFECTS: produces the text field for the user to input the x coordinate of their intended attack
    private JPanel getAttackInputSubContainer(String msg, JTextField tf) {
        JPanel subContainer = new JPanel();
        subContainer.add(new JLabel(msg));
        tf.addActionListener(new GamePlayerPanelListener());
        subContainer.add(tf);
        return subContainer;
    }

    // MODIFIES: this
    // EFFECTS: adds information for current player to play turn to panel
    private void initiateTurn() {
        removeAll();
        addBackButton();
        addGameHeader();
        addTurnIndicator();
        drawPlayerBoards();
        showShipsSunkSoFar();
        addAttackInputField();
        refresh();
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

    // MODIFIES: this
    // EFFECTS: sends attack to opposing player
    private boolean handleAttack() throws AlreadyAttackedException, EmptyAttackException {
        String inputXString = attackXInputField.getText();
        String inputYString = attackYInputField.getText();

        if (inputXString.equals("") || inputYString.equals("")) {
            throw new EmptyAttackException();
        }

        int coordX = Integer.valueOf(attackXInputField.getText());
        int coordY = Integer.valueOf(attackYInputField.getText());
        Coordinate attackCoord = new Coordinate(coordX, coordY);

        String attackBoardPieceAtCoord = game.getTurnPlayer().getAttackBoard().getPieceAtCoord(attackCoord).toString();

        if (!attackBoardPieceAtCoord.equals("EMPTY")) {
            throw new AlreadyAttackedException(attackBoardPieceAtCoord);
        }

        return game.playTurn(attackCoord);
    }

    // MODIFIES: this
    // EFFECTS: adds header stating that the game is over, and who the winning player is
    private void addGameOverLabel() {
        addGivenLabel(game.getWinStatus());
    }

    // MODIFIES: this
    // EFFECTS: adds components to panel to show game over screen
    private void initiateGameOver() {
        removeAll();
        addBackButton();
        addGameHeader();
        addGameOverLabel();
    }

    // MODIFIES: this
    // EFFECTS: handles logic of processing an attack; updating panel and logging in game model
    private void processAttack() {
        attackFeedbackLabel = new JLabel("");
        try {
            Boolean turnHitQM = handleAttack();
            removeAll();
            if (turnHitQM) {
                attackFeedbackLabel = new JLabel("Hit!");
                if (game.isOver()) {
                    initiateGameOver();
                } else {
                    initiateTurn();
                }
            } else {
                setupPanel();
                addAlert("Last Turn Was a MISS!");
            }
        } catch (AlreadyAttackedException ex) {
            addAlert("Already attacked this coord! (" + ex.getMessage() + ")");
        } catch (EmptyAttackException ex) {
            addAlert("Enter coordinates...");
        }
        refresh();
    }
    
    private class GamePlayerPanelListener implements ActionListener {

        // MODIFIES: this
        // EFFECTS: handles button events
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource().equals(back)) {
                removeSelf();
                parentPlayer.setLauncherTo(new GameLauncherPanel(parentPlayer));
                // parentPlayer.refresh();
                return;
            } else if (e.getSource().equals(next)) {
                initiateTurn();
            } else if (e.getSource().equals(submitAttack)) {
                processAttack();
            }
        }
    }
}
