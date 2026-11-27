package edu.focusforge.ui;

import javax.swing.*;
import java.awt.*;

/** Full-workspace gradient that leaves child text in the active theme's normal colors. */
public class ApplicationBackgroundPanel extends JPanel {
    public ApplicationBackgroundPanel(LayoutManager layout) { super(layout); setOpaque(false); }
    @Override protected void paintComponent(Graphics g) {
        ThemeManager.paintGradient(g, this);
        super.paintComponent(g);
    }
}
