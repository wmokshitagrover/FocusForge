package edu.focusforge.ui;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/** Shared theme-aware table styling for planner and history screens. */
public final class ThemeTableStyle {
    private ThemeTableStyle() {}
    public static void apply(JTable table, JScrollPane scroll) {
        table.setFillsViewportHeight(true);
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(ThemeManager.highlight());
        table.setBackground(ThemeManager.card());
        table.setForeground(ThemeManager.text());
        table.setSelectionBackground(ThemeManager.highlight());
        table.setSelectionForeground(ThemeManager.text());
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setOpaque(true);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t,Object value,boolean selected,boolean focused,int row,int col) {
                super.getTableCellRendererComponent(t,value,selected,focused,row,col);
                Color stripe;
                if (ThemeManager.isDarkMode()) stripe = (row % 2 == 0) ? new Color(22,57,40) : new Color(28,68,47);
                else stripe = (row % 2 == 0) ? new Color(226,240,222) : new Color(237,247,233);
                setBackground(selected ? ThemeManager.highlight() : stripe);
                setForeground(ThemeManager.text());
                setBorder(BorderFactory.createEmptyBorder(0,8,0,8));
                return this;
            }
        });
        JTableHeader header=table.getTableHeader();
        header.setBackground(ThemeManager.sidebar());
        header.setForeground(ThemeManager.text());
        header.setFont(header.getFont().deriveFont(Font.BOLD));
        header.setBorder(BorderFactory.createMatteBorder(0,0,1,0,ThemeManager.highlight()));
        scroll.setBorder(BorderFactory.createLineBorder(ThemeManager.highlight()));
        scroll.getViewport().setBackground(ThemeManager.card());
    }
}
