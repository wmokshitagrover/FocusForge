package edu.focusforge.ui;

import javax.swing.*;
import java.awt.*;

/** Optional always-on-top mini timer window; call showWidget from the Focus Cockpit. */
public class FloatingMiniWidget extends JFrame {
    private final JLabel timeLabel=new JLabel("25:00",SwingConstants.CENTER);
    public FloatingMiniWidget(){
        setTitle("FocusForge Mini");setAlwaysOnTop(true);setSize(180,90);setLocationByPlatform(true);getContentPane().setBackground(ThemeManager.accent());timeLabel.setForeground(ThemeManager.bg());setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);
        timeLabel.setFont(new Font("SansSerif",Font.BOLD,28));add(timeLabel);
    }
    public void setTime(int seconds){timeLabel.setText(String.format("%02d:%02d",seconds/60,seconds%60));}
}
