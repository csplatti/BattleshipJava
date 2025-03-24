package ui.gui.panels;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;

import ui.gui.BattleShipPlayer;

public abstract class FullScreenYCenteredPanel extends JPanel {
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 1000;

    protected BattleShipPlayer parentPlayer;

    // EFFECTS: adds given BattleShipPlayer as player, sets dimensions, and sets layout to BoxLayout.Y_AXIS
    public FullScreenYCenteredPanel(BattleShipPlayer parentPlayer) {
        super();
        this.parentPlayer = parentPlayer;
        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    // MODIFIES: this, c
    // EFFECTS: places component c on this panel along the central vertical axis
    protected void placeCenteredAlongYAxis(JComponent c) {
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.add(c);
        refresh();
    }

    // MODIFIES: parentPlayer
    // EFFECTS: removes self from parentPlayer
    protected void removeSelf() {
        parentPlayer.remove(this);
    }

    // MODIFIES: this
    // EFFECTS: repaints and revalidates this jpanel
    protected void refresh() {
        repaint();
        revalidate();
    }

    // EFFECTS: performs necessary tasks to setup panel (i.e. adds defining
    // components)
    protected abstract void setupPanel();
}
