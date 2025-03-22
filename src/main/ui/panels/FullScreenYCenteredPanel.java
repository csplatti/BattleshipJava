package ui.panels;

import java.awt.Component;

import javax.swing.JComponent;
import javax.swing.JPanel;

public abstract class FullScreenYCenteredPanel extends JPanel {

    public FullScreenYCenteredPanel() {
        super();
    }

    // MODIFIES: this, c
    // EFFECTS: places component c on this panel along the central vertical axis
    private void placeCenteredAlongYAxis(JComponent c) {
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.add(c);
    }
}
