package ui.panels;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;

import ui.BattleShipPlayer;

public abstract class FullScreenYCenteredPanel extends JPanel {
    protected static final int WINDOW_WIDTH = 400;
    protected static final int WINDOW_HEIGHT = 300;

    protected BattleShipPlayer parentPlayer;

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
        System.out.println("test");
        parentPlayer.remove(this);
    }

    // MODIFIES: this
    // EFFECTS: repaints and revalidates this jpanel
    protected void refresh() {
        repaint();
        revalidate();
    }

    // EFFECTS: performs necessary tasks to setup panel (i.e. adds defining components)
    protected abstract void setupPanel();
}
