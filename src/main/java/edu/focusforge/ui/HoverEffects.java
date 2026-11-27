package edu.focusforge.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/** Lightweight Swing hover transitions that preserve readable text in every state. */
public final class HoverEffects {
    private HoverEffects() {}
    public static void install(Component root) {
        if (root instanceof AbstractButton button && !Boolean.TRUE.equals(button.getClientProperty("focusforge.hover"))) {
            button.putClientProperty("focusforge.hover", Boolean.TRUE);
            Color normal = button.getBackground();
            Color normalText = button.getForeground();
            button.putClientProperty("focusforge.hoverNormal", normal);
            button.putClientProperty("focusforge.hoverText", normalText);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            button.addMouseListener(new MouseAdapter(){
                private Timer animation;
                private void animate(Color target){
                    if(animation!=null) animation.stop();
                    Color from=button.getBackground();
                    final int[] step={0};
                    animation=new Timer(16,e->{
                        step[0]++; float t=Math.min(1f,step[0]/8f);
                        button.setBackground(new Color(
                            (int)(from.getRed()+(target.getRed()-from.getRed())*t),
                            (int)(from.getGreen()+(target.getGreen()-from.getGreen())*t),
                            (int)(from.getBlue()+(target.getBlue()-from.getBlue())*t)));
                        if(t>=1) animation.stop();
                    });
                    animation.start();
                }
                public void mouseEntered(MouseEvent e){
                    button.setForeground(ThemeManager.isDarkMode()?Color.WHITE:ThemeManager.text());
                    animate(ThemeManager.highlight());
                }
                public void mouseExited(MouseEvent e){
                    Color restore=(Color)button.getClientProperty("focusforge.hoverNormal");
                    Color restoreText=(Color)button.getClientProperty("focusforge.hoverText");
                    button.setForeground(restoreText==null?normalText:restoreText);
                    animate(restore==null?normal:restore);
                }
            });
        }
        if(root instanceof Container c) for(Component child:c.getComponents()) install(child);
    }
}
