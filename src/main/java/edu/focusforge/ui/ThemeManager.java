package edu.focusforge.ui;

import javax.swing.*;
import java.awt.*;

/** Shared Forest-inspired palette, with optional dark and minimal presentation modes. */
public final class ThemeManager {
    private static String themeId = "forest";
    private static boolean darkMode;
    private static boolean minimalistic;
    private static Color bg, sidebar, card, text, accent, muted, highlight, accent2, backgroundStart, backgroundEnd, panelGradientStart, panelGradientEnd;
    private ThemeManager() {}

    public static void configure(String id, boolean dark, boolean minimal) {
        themeId = id == null ? "forest" : id;
        darkMode = dark;
        minimalistic = minimal;
        apply(themeId);
    }
    public static boolean isDarkMode(){ return darkMode; }
    public static boolean isMinimalistic(){ return minimalistic; }
    public static Color bg(){return bg;} public static Color sidebar(){return sidebar;}
    public static Color card(){return card;} public static Color text(){return text;}
    public static Color accent(){return accent;} public static Color muted(){return muted;}
    public static Color highlight(){return highlight;} public static Color accent2(){return accent2;}
    public static Color backgroundStart(){return backgroundStart;} public static Color backgroundEnd(){return backgroundEnd;}
    /** Distinct per-screen work surfaces, intentionally separated from the workspace gradient. */
    public static Color surface(int screen) {
        if (darkMode) {
            Color[] surfaces = { new Color(20,53,40), new Color(22,61,45), new Color(25,57,45), new Color(28,64,48), new Color(21,56,43) };
            return surfaces[Math.floorMod(screen, surfaces.length)];
        }
        Color[] surfaces = { new Color(246,252,242), new Color(235,247,237), new Color(241,249,239), new Color(232,245,235), new Color(248,251,239) };
        return surfaces[Math.floorMod(screen, surfaces.length)];
    }
    public static Color panelGradientStart(){return panelGradientStart;} public static Color panelGradientEnd(){return panelGradientEnd;}

    public static Color[] statGradient(int index) {
        if (darkMode) {
            Color[][] pairs = {
                {new Color(39,112,73), new Color(22,75,52)},
                {new Color(48,125,79), new Color(27,87,58)},
                {new Color(55,135,88), new Color(31,96,63)},
                {new Color(43,105,76), new Color(22,69,52)}
            };
            return pairs[Math.floorMod(index, pairs.length)];
        }
        Color[][] pairs = {
            {new Color(91,157,103), new Color(42,112,70)},
            {new Color(112,169,112), new Color(53,126,78)},
            {new Color(77,149,99), new Color(35,105,69)},
            {new Color(101,160,113), new Color(45,116,75)}
        };
        return pairs[Math.floorMod(index, pairs.length)];
    }

    public static void apply(String id) {
        themeId = id == null ? "forest" : id;
        if (darkMode) {
            bg=new Color(14,34,26); backgroundStart=new Color(10,35,25); backgroundEnd=new Color(39,105,69); panelGradientStart=new Color(23,66,47); panelGradientEnd=new Color(34,91,59);
            sidebar=new Color(10,27,21); card=new Color(25,52,39);
            text=new Color(239,247,236); accent=new Color(91,166,105); accent2=new Color(35,112,69);
            muted=new Color(183,207,181); highlight=new Color(48,91,59);
         } else if ("meadow".equals(themeId)) {
            panelGradientStart=new Color(47,111,69); panelGradientEnd=new Color(75,143,88);
            bg=new Color(237,246,232); backgroundStart=new Color(231,242,224); backgroundEnd=new Color(170,211,178); sidebar=new Color(215,234,208);card=new Color(250,255,247);
            text=new Color(36,72,46);accent=new Color(91,153,94);accent2=new Color(38,112,67);
            muted=new Color(91,122,94);highlight=new Color(205,232,202);
         } else if ("sunrise".equals(themeId)) {
            panelGradientStart=new Color(65,116,66); panelGradientEnd=new Color(106,151,81);
            bg=new Color(249,244,226); backgroundStart=new Color(247,242,220); backgroundEnd=new Color(174,204,151); sidebar=new Color(237,228,198);card=new Color(255,252,241);
            text=new Color(75,69,43);accent=new Color(112,153,82);accent2=new Color(53,119,71);
            muted=new Color(124,112,79);highlight=new Color(224,235,194);
         } else {
            panelGradientStart=new Color(43,105,65); panelGradientEnd=new Color(78,145,87);
            bg=new Color(232,243,226); backgroundStart=new Color(232,243,226); backgroundEnd=new Color(164,207,174); sidebar=new Color(222,237,218);card=new Color(255,255,251);
            text=new Color(31,67,48);accent=new Color(69,143,83);accent2=new Color(31,105,62);
            muted=new Color(82,113,87);highlight=new Color(205,231,204);
        }
        UIManager.put("Panel.background",bg); UIManager.put("OptionPane.background",bg);
        UIManager.put("OptionPane.messageForeground",text); UIManager.put("Button.background",accent);
        UIManager.put("Button.foreground",Color.WHITE); UIManager.put("TextField.background",card);
        UIManager.put("TextField.foreground",text); UIManager.put("ComboBox.background",card);
        UIManager.put("ComboBox.foreground",text); UIManager.put("Table.background",card);
        UIManager.put("Table.foreground",text); UIManager.put("Label.foreground",text);
        UIManager.put("ScrollPane.background",bg);
        UIManager.put("TableHeader.background", sidebar); UIManager.put("TableHeader.foreground", text);
        UIManager.put("Table.selectionBackground", highlight); UIManager.put("Table.selectionForeground", text);
        UIManager.put("ComboBox.buttonArrowColor", text); UIManager.put("ComboBox.buttonBackground", card);
        UIManager.put("ComboBox.selectionBackground", highlight); UIManager.put("ComboBox.selectionForeground", text);
        UIManager.put("PopupMenu.background", card); UIManager.put("MenuItem.background", card);
        UIManager.put("MenuItem.foreground", text); UIManager.put("MenuItem.selectionBackground", highlight);
        UIManager.put("MenuItem.selectionForeground", text); UIManager.put("CheckBoxMenuItem.background", card);
        UIManager.put("CheckBoxMenuItem.foreground", text);
        UIManager.put("Component.arc", minimalistic ? 5 : 14);
        UIManager.put("Button.arc", minimalistic ? 5 : 14);
    }

    public static void restyleTree(Component root) { restyleTree(root,false); }
    private static void restyleTree(Component root, boolean onGradient) {
        boolean gradient = onGradient || root instanceof GradientPanel;
        if (root instanceof JPanel p) {
            if (p.getClientProperty("focusforge.surfaceIndex") instanceof Number index) {
                p.setBackground(surface(index.intValue()));
            } else if (Boolean.TRUE.equals(p.getClientProperty("focusforge.cardSurface"))) {
                p.setBackground(card);
            }
        }
        if (root instanceof JLabel l) l.setForeground(gradient ? Color.WHITE : text);
        if (root instanceof AbstractButton b) {
            boolean keepCustomStyle = Boolean.TRUE.equals(b.getClientProperty("focusforge.keepThemeStyle"));
            Color customBackground = keepCustomStyle && b.getClientProperty("focusforge.hoverNormal") instanceof Color c ? c : null;
            Color customForeground = keepCustomStyle && b.getClientProperty("focusforge.hoverText") instanceof Color c ? c : null;
            if (b.getClientProperty("focusforge.nav") != null) {
                b.setBackground(sidebar);
                b.setForeground(text);
            } else if (customBackground != null) {
                b.setBackground(customBackground);
                b.setForeground(customForeground == null ? text : customForeground);
            } else {
                b.setBackground(accent);
                b.setForeground(Color.WHITE);
            }
            b.putClientProperty("focusforge.hoverNormal", b.getBackground());
            b.putClientProperty("focusforge.hoverText", b.getForeground());
            b.setBorder(minimalistic ? BorderFactory.createEmptyBorder(6,9,6,9) : UIManager.getBorder("Button.border"));
        }
        if (root instanceof JTextField t) { t.setBackground(card); t.setForeground(text); }
        if (root instanceof JComboBox<?> c) {
            c.setBackground(card); c.setForeground(text);
            c.setRenderer(new DefaultListCellRenderer() {
                @Override public Component getListCellRendererComponent(JList<?> list,Object value,int index,boolean selected,boolean focus) {
                    super.getListCellRendererComponent(list,value,index,selected,focus);
                    setBackground(selected ? highlight : card); setForeground(text); setBorder(BorderFactory.createEmptyBorder(5,8,5,8)); return this;
                }
            });
        }
        if (root instanceof JTable t) {
            t.setBackground(card); t.setForeground(text); t.setGridColor(highlight);
            t.setSelectionBackground(highlight); t.setSelectionForeground(text);
            if (t.getTableHeader() != null) {
                t.getTableHeader().setBackground(sidebar); t.getTableHeader().setForeground(text);
                t.getTableHeader().setBorder(BorderFactory.createMatteBorder(0,0,1,0,highlight));
            }
        }
        if (root instanceof JViewport v) v.setBackground(card);
        if (root instanceof JScrollPane sp) sp.setBorder(BorderFactory.createLineBorder(highlight));
        if (root instanceof Container c) for (Component child:c.getComponents()) restyleTree(child,gradient);
    }

    public static void paintGradient(Graphics g, JComponent c) { paintGradient(g,c,backgroundStart,backgroundEnd); }
    public static void paintGradient(Graphics g, JComponent c, Color first, Color second) {
        Graphics2D g2=(Graphics2D)g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(new GradientPaint(0,0,first,Math.max(1,c.getWidth()),Math.max(1,c.getHeight()),second));
        int arc=minimalistic?8:22;
        g2.fillRoundRect(0,0,c.getWidth(),c.getHeight(),arc,arc);
        g2.dispose();
    }
}
