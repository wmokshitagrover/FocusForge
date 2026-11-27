package edu.focusforge.ui;

import edu.focusforge.analytics.AnalyticsManager;
import edu.focusforge.database.DatabaseManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;

public class AnalyticsPanel extends JPanel {
    private final AnalyticsManager analytics;
    private final int uid;
    private final JLabel summary = new JLabel();
    private final JPanel chart = new JPanel() {
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw((Graphics2D) g);
        }
    };
    private String report = "Weekly productivity";
    private final Map<String,JButton> filters = new LinkedHashMap<>();

    public AnalyticsPanel(DatabaseManager db, int uid) {
        analytics = new AnalyticsManager(db);
        this.uid = uid;
        setOpaque(true);
        setBackground(ThemeManager.surface(3));
        putClientProperty("focusforge.surfaceIndex", 3);
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        setLayout(new BorderLayout(10,12));

        JPanel top = new JPanel(new BorderLayout(12,0));
        top.setBorder(new EmptyBorder(14,18,14,18));
        top.setBackground(ThemeManager.card());
        top.putClientProperty("focusforge.cardSurface", Boolean.TRUE);
        summary.setForeground(ThemeManager.text());
        summary.setFont(new Font("SansSerif",Font.BOLD,14));
        top.add(summary,BorderLayout.CENTER);
        JButton refresh = new JButton("Refresh");
        top.add(refresh,BorderLayout.EAST);
        add(top,BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0,10));
        center.setOpaque(false);
        JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        filterRow.setOpaque(false);
        for(String name:new String[]{"Weekly productivity","Daily trend","Course-wise focus","Task statistics"}) {
            JButton b=new JButton(name);
            b.addActionListener(e->{report=name;updateFilterStyles();load();});
            filters.put(name,b);
            filterRow.add(b);
        }
        center.add(filterRow,BorderLayout.NORTH);
        chart.setOpaque(true);
        chart.setBackground(ThemeManager.card());
        chart.setBorder(new EmptyBorder(18,18,18,18));
        center.add(chart,BorderLayout.CENTER);
        add(center,BorderLayout.CENTER);
        refresh.addActionListener(e->load());
        updateFilterStyles();
        load();
    }

    private void updateFilterStyles(){
        filters.forEach((name,b)->{
            boolean selected=name.equals(report);
            b.setBackground(selected?ThemeManager.accent():ThemeManager.card());
            b.setForeground(selected?Color.WHITE:ThemeManager.text());
            b.putClientProperty("focusforge.hoverNormal",selected?ThemeManager.accent():ThemeManager.card());
            b.putClientProperty("focusforge.hoverText",selected?Color.WHITE:ThemeManager.text());
            b.putClientProperty("focusforge.keepThemeStyle", Boolean.TRUE);
        });
    }

    public void load(){
        try {
            summary.setText("Focus time: "+analytics.getTotalFocusMinutes(uid)+" min     •     Completed sessions: "+analytics.getTotalSessions(uid)+"     •     Tasks: "+analytics.getCompletedTasks(uid)+" / "+analytics.getTotalTasks(uid));
        } catch(Exception e) { summary.setText("Analytics unavailable: "+e.getMessage()); }
        chart.repaint();
    }

    private Map<String,Integer> data(){
        try {
            return switch(report){
                case "Daily trend" -> analytics.getDailyMinutes(uid);
                case "Course-wise focus" -> analytics.getCourseMinutes(uid);
                case "Task statistics" -> new LinkedHashMap<>(Map.of("Completed",analytics.getCompletedTasks(uid),"Pending",Math.max(0,analytics.getTotalTasks(uid)-analytics.getCompletedTasks(uid))));
                default -> analytics.getWeeklyMinutes(uid);
            };
        } catch(Exception e) { return Collections.emptyMap(); }
    }

    private void draw(Graphics2D original){
        Graphics2D g=(Graphics2D)original.create();
        int w=getWidth(),h=getHeight();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        Color base=ThemeManager.card();
        g.setPaint(new GradientPaint(0,0,base,w,Math.max(1,h),ThemeManager.isDarkMode()?new Color(31,66,47):new Color(239,248,235)));
        g.fillRoundRect(0,0,w,h,18,18);
        Map<String,Integer> values=data();
        if(values.isEmpty()){
            g.setColor(ThemeManager.muted());g.drawString("No session or task data yet.",30,42);g.dispose();return;
        }
        int max=Math.max(1,values.values().stream().mapToInt(Integer::intValue).max().orElse(1));
        int n=values.size();
        int plotWidth=Math.max(1,w-90),slot=Math.max(1,plotWidth/n),barWidth=Math.max(18,Math.min(54,slot/2));
        int i=0;
        for(var entry:values.entrySet()){
            int x=45+i*slot+(slot-barWidth)/2;
            int barHeight=(int)((h-115)*entry.getValue()/(double)max);
            int y=h-65-barHeight;
            g.setPaint(new GradientPaint(x,y,ThemeManager.accent(),x+barWidth,y+Math.max(1,barHeight),ThemeManager.accent2()));
            g.fillRoundRect(x,y,barWidth,barHeight,12,12);
            g.setColor(ThemeManager.text());
            g.setFont(new Font("SansSerif",Font.BOLD,11));
            g.drawString(String.valueOf(entry.getValue()),x,y-8);
            g.setFont(new Font("SansSerif",Font.PLAIN,10));
            String label=entry.getKey();
            FontMetrics fm=g.getFontMetrics();
            if(fm.stringWidth(label)>slot) label=label.substring(0,Math.min(label.length(),Math.max(3,slot/7)))+"…";
            g.drawString(label,x+barWidth/2-fm.stringWidth(label)/2,h-35);
            i++;
        }
        g.dispose();
    }
}
