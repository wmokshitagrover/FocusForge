package edu.focusforge.ui;

import edu.focusforge.database.DatabaseManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * FocusForge's redesigned application shell.
 * Existing feature panels are preserved and displayed inside a modern sidebar layout.
 */
public class MainFrame extends JFrame {
    private final Color BG;
    private final Color SIDEBAR;
    private final Color CARD;
    private final Color MUTED;
    private final Color TEXT;
    private final Color ACCENT;
    private TrayIcon distractionTrayIcon;
    private long lastDistractionNoticeAt = 0L;

    private final DatabaseManager db; private final int userId; private FocusCockpitPanel focusPanel; private boolean[] uiPrefs;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    private final Map<String, JButton> navigation = new LinkedHashMap<>();
    private JLabel pageTitle;
    private JPanel sidebarPanel, workspacePanel;
    private DashboardPanel dashboardPanel; private PlannerPanel plannerPanel; private AnalyticsPanel analyticsPanel; private HistoryPanel historyPanel;

    public MainFrame(DatabaseManager db) throws Exception {
        this.db=db;
        setTitle("FocusForge v1.5 | Your productivity workspace");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 640));
        setSize(1240, 820);
        setLocationRelativeTo(null);

        int userId = db.ensureUser("Student"); this.userId=userId;
        uiPrefs=db.getUiPreferences(userId); ThemeManager.configure(db.getActiveTheme(userId),uiPrefs[0],uiPrefs[1]);
        BG=ThemeManager.bg(); SIDEBAR=ThemeManager.sidebar(); CARD=ThemeManager.card();
        MUTED=ThemeManager.muted(); TEXT=ThemeManager.text(); ACCENT=ThemeManager.accent();
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        sidebarPanel = buildSidebar();
        workspacePanel = new ApplicationBackgroundPanel(new BorderLayout(0, 18));
        workspacePanel.setBackground(BG);
        workspacePanel.setBorder(new EmptyBorder(24, 28, 24, 28));
        workspacePanel.add(buildHeader(), BorderLayout.NORTH);

        content.setOpaque(false);
        dashboardPanel = new DashboardPanel(db, userId, this::showPage);
        plannerPanel = new PlannerPanel(db, userId);
        analyticsPanel = new AnalyticsPanel(db, userId);
        historyPanel = new HistoryPanel(db, userId);
        content.add(dashboardPanel, "Dashboard");
        focusPanel=new FocusCockpitPanel(db, userId, () -> { dashboardPanel.load(); plannerPanel.load(); analyticsPanel.load(); historyPanel.load(); });
        plannerPanel.setOnCoursesChanged(focusPanel::refreshCoursesAndTasks);
        content.add(focusPanel, "Focus Timer");
        content.add(plannerPanel, "Courses & Tasks");
        content.add(analyticsPanel, "Analytics");
        content.add(historyPanel, "History & Themes");
        workspacePanel.add(content, BorderLayout.CENTER);

        add(sidebarPanel, BorderLayout.WEST);
        add(workspacePanel, BorderLayout.CENTER);
        showPage("Dashboard");
        ThemeManager.restyleTree(this);
        getContentPane().setBackground(ThemeManager.bg());
        HoverEffects.install(this);
        java.awt.event.WindowFocusListener distractionFocusListener = new java.awt.event.WindowAdapter(){
            public void windowLostFocus(java.awt.event.WindowEvent e){ handleFocusLost(e); }
        };
        addWindowFocusListener(distractionFocusListener);
        focusPanel.addMiniWidgetFocusListener(distractionFocusListener);
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(SIDEBAR);
        side.setPreferredSize(new Dimension(246, 0));
        side.setMinimumSize(new Dimension(246, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(28, 17, 22, 17));

        JPanel brand = new JPanel(new BorderLayout(8,0));
        brand.setOpaque(false);
        JLabel mark = new JLabel("◈");
        mark.setFont(new Font("SansSerif", Font.BOLD, 21));
        mark.setForeground(ACCENT);
        JLabel logo = new JLabel("FOCUS FORGE");
        logo.setFont(new Font("SansSerif", Font.BOLD, 16));
        logo.setForeground(TEXT);
        logo.setMinimumSize(new Dimension(0,24));
        logo.setToolTipText("FOCUS FORGE");
        brand.add(mark,BorderLayout.WEST);
        brand.add(logo,BorderLayout.CENTER);
        brand.setMaximumSize(new Dimension(Integer.MAX_VALUE,30));
        brand.setMinimumSize(new Dimension(188,30));
        logo.setPreferredSize(new Dimension(132,24));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(brand);
        JLabel tagline = new JLabel("DEEP WORK, MADE SIMPLE");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 9));
        tagline.setForeground(MUTED);
        tagline.setBorder(new EmptyBorder(7, 0, 30, 0));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(tagline);

        addSectionLabel(side, "WORKSPACE");
        addNav(side, "Dashboard", "⌂");
        addNav(side, "Focus Timer", "◷");
        addNav(side, "Courses & Tasks", "▤");
        addNav(side, "Analytics", "▥");

        side.add(Box.createVerticalStrut(24));
        addSectionLabel(side, "YOUR PROGRESS");
        addNav(side, "History & Themes", "✦");

        side.add(Box.createVerticalGlue());
        JPanel profile = new JPanel(new BorderLayout(9, 0));
        profile.setBackground(ThemeManager.card());
        profile.putClientProperty("focusforge.cardSurface", Boolean.TRUE);
        profile.setBorder(new EmptyBorder(11, 10, 11, 10));
        JLabel avatar = new JLabel("S", SwingConstants.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(65, 126, 83));
        avatar.setForeground(Color.WHITE);
        avatar.setFont(new Font("SansSerif", Font.BOLD, 15));
        avatar.setPreferredSize(new Dimension(34, 34));
        JPanel profileLabels = new JPanel();
        profileLabels.setOpaque(false);
        profileLabels.setLayout(new BoxLayout(profileLabels, BoxLayout.Y_AXIS));
        JLabel name = new JLabel("Student");
        name.setForeground(ThemeManager.text());
        name.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel account = new JLabel("FocusForge account");
        account.setForeground(ThemeManager.muted());
        account.setFont(new Font("SansSerif", Font.PLAIN, 10));
        profileLabels.add(name);
        profileLabels.add(Box.createVerticalStrut(3));
        profileLabels.add(account);
        profile.add(avatar, BorderLayout.WEST);
        profile.add(profileLabels, BorderLayout.CENTER);
        profile.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        side.add(profile);
        return side;
    }

    private void addSectionLabel(JPanel side, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(107, 114, 128));
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setBorder(new EmptyBorder(0, 10, 9, 0));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(label);
    }

    private void addNav(JPanel side, String page, String icon) {
        JButton button = new JButton(icon + "  " + page);
        button.setToolTipText(page);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        button.setForeground(MUTED);
        button.setBackground(SIDEBAR);
        button.setBorder(new EmptyBorder(12, 12, 12, 8));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.putClientProperty("focusforge.nav", Boolean.TRUE);
        button.putClientProperty("focusforge.hoverNormal", SIDEBAR);
        button.putClientProperty("focusforge.hoverText", MUTED);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(e -> showPage(page));
        navigation.put(page, button);
        side.add(button);
        side.add(Box.createVerticalStrut(4));
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        pageTitle = new JLabel("Dashboard");
        pageTitle.setForeground(TEXT);
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 25));
        JLabel subtitle = new JLabel("Plan your work. Protect your focus. Track your progress.");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.add(pageTitle);
        labels.add(Box.createVerticalStrut(5));
        labels.add(subtitle);
        header.add(labels, BorderLayout.WEST);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        JLabel date = new JLabel(java.time.LocalDate.now().toString());
        date.setForeground(MUTED);
        date.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JButton settings = new JButton("⚙");
        settings.setToolTipText("Settings");
        settings.setFont(new Font("SansSerif", Font.BOLD, 17));
        settings.setPreferredSize(new Dimension(38, 36));
        settings.setMargin(new Insets(0, 0, 0, 0));
        settings.addActionListener(e -> showSettings(settings));
        right.add(date);
        right.add(settings);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    private void showSettings(Component anchor) {
        JPopupMenu menu=new JPopupMenu();
        JCheckBoxMenuItem dark=new JCheckBoxMenuItem("Dark mode",uiPrefs[0]);
        JCheckBoxMenuItem minimal=new JCheckBoxMenuItem("Minimalistic mode",uiPrefs[1]);
        JCheckBoxMenuItem notifications=new JCheckBoxMenuItem("Distraction notifications",uiPrefs[2]);
        JCheckBoxMenuItem buzzer=new JCheckBoxMenuItem("Buzzer when switching apps",uiPrefs[3]);
        JMenuItem testNotification = new JMenuItem("Test notification");
        testNotification.addActionListener(e -> showDistractionNotification());
        menu.add(dark);menu.add(minimal);menu.addSeparator();menu.add(notifications);menu.add(buzzer);menu.addSeparator();menu.add(testNotification);
        menu.setBackground(ThemeManager.card()); menu.setForeground(ThemeManager.text());
        for (Component item : menu.getComponents()) if (item instanceof JMenuItem mi) {
            mi.setBackground(ThemeManager.card()); mi.setForeground(ThemeManager.text());
        }
        Runnable save=()->{uiPrefs=new boolean[]{dark.isSelected(),minimal.isSelected(),notifications.isSelected(),buzzer.isSelected()};try{db.saveUiPreferences(userId,uiPrefs[0],uiPrefs[1],uiPrefs[2],uiPrefs[3]);ThemeManager.configure(db.getActiveTheme(userId),uiPrefs[0],uiPrefs[1]);ThemeManager.restyleTree(this);getContentPane().setBackground(ThemeManager.bg());sidebarPanel.setBackground(ThemeManager.sidebar());workspacePanel.setBackground(ThemeManager.bg());content.setBackground(ThemeManager.bg());showPage(pageTitle.getText());HoverEffects.install(this);repaint();}catch(Exception ex){JOptionPane.showMessageDialog(this,"Could not save settings: "+ex.getMessage());}};
        dark.addActionListener(e->save.run());minimal.addActionListener(e->save.run());notifications.addActionListener(e->save.run());buzzer.addActionListener(e->save.run());
        menu.show(anchor,0,anchor.getHeight());
    }

    private boolean isFocusForgeWindow(Window window) {
        if (window == null) return false;
        if (window == this || window instanceof FloatingMiniWidget) return true;
        Window owner = SwingUtilities.getWindowAncestor(window);
        return owner == this || window.getOwner() == this;
    }

    private void handleFocusLost(java.awt.event.WindowEvent focusEvent){
        if (focusPanel == null || !focusPanel.isSessionActive()) return;
        Window destination = focusEvent == null ? null : focusEvent.getOppositeWindow();
        if (isFocusForgeWindow(destination)) return;
        // Use the actual opposite window from WINDOW_LOST_FOCUS. KeyboardFocusManager
        // can briefly continue reporting FocusForge as active on macOS during app switches.
        javax.swing.Timer settle = new javax.swing.Timer(350, event -> {
            if (focusPanel == null || !focusPanel.isSessionActive()) return;
            if (destination != null && isFocusForgeWindow(destination)) return;
            long now = System.currentTimeMillis();
            if (now - lastDistractionNoticeAt < 15000) return;
            lastDistractionNoticeAt = now;
            if (uiPrefs[3]) playFocusForgeBuzzer();
            if (uiPrefs[2]) showDistractionNotification();
        });
        settle.setRepeats(false);
        settle.start();
    }

    private void playFocusForgeBuzzer() {
        try (java.io.InputStream resource = getClass().getResourceAsStream("/sounds/focusforge-buzzer.wav")) {
            if (resource == null) { Toolkit.getDefaultToolkit().beep(); return; }
            javax.sound.sampled.AudioInputStream audio = javax.sound.sampled.AudioSystem.getAudioInputStream(resource);
            javax.sound.sampled.Clip clip = javax.sound.sampled.AudioSystem.getClip();
            clip.open(audio);
            clip.addLineListener(event -> {
                if (event.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.start();
        } catch (Exception audioError) {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    private void showSessionCompleteNotification() {
        final String title = "FOCUS FORGE 🌱";
        final String message = "Congratulations! You completed your focus session. Take a moment to celebrate your progress.";
        boolean nativeDelivered = false;
        try {
            if (System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("mac")) {
                String escaped = message.replace("\\", "\\\\").replace("\"", "\\\"");
                String script = "display notification \"" + escaped
                        + "\" with title \"FOCUS FORGE 🌱\" subtitle \"SESSION COMPLETE!\" sound name \"Glass\"";
                Process process = new ProcessBuilder("/usr/bin/osascript", "-e", script)
                        .redirectErrorStream(true).start();
                nativeDelivered = process.waitFor(3, java.util.concurrent.TimeUnit.SECONDS)
                        && process.exitValue() == 0;
                if (!nativeDelivered) process.destroyForcibly();
            } else if (SystemTray.isSupported()) {
                SystemTray tray = SystemTray.getSystemTray();
                if (distractionTrayIcon == null) {
                    java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(24, 24, java.awt.image.BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = image.createGraphics();
                    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g.setColor(ThemeManager.accent()); g.fillOval(2, 2, 20, 20);
                    g.setColor(Color.WHITE); g.setFont(new Font("SansSerif", Font.BOLD, 13)); g.drawString("F", 9, 17); g.dispose();
                    distractionTrayIcon = new TrayIcon(image, "Focus Forge");
                    distractionTrayIcon.setImageAutoSize(true); tray.add(distractionTrayIcon);
                }
                distractionTrayIcon.displayMessage(title, "SESSION COMPLETE! " + message, TrayIcon.MessageType.INFO);
                nativeDelivered = true;
            }
        } catch (Exception ex) {
            System.err.println("FocusForge completion notification delivery failed: " + ex.getMessage());
        }
        if (System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("mac") || !nativeDelivered) {
            showInAppToast(title + " — SESSION COMPLETE!", message);
        }
    }

    public void showCompletionAlert() { showSessionCompleteNotification(); }

    private void showDistractionNotification() {
        final String title = "FOCUS FORGE 🌱";
        final String message = "Your goals aren't going to achieve themselves. Your focus session is still running!";
        boolean nativeDelivered = false;
        try {
            if (System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("mac")) {
                String escaped = message.replace("\\", "\\\\").replace("\"", "\\\"");
                String script = "display notification \"" + escaped
                        + "\" with title \"FOCUS FORGE 🌱\" subtitle \"COME BACK!\" sound name \"Glass\"";
                Process process = new ProcessBuilder("/usr/bin/osascript", "-e", script)
                        .redirectErrorStream(true).start();
                nativeDelivered = process.waitFor(3, java.util.concurrent.TimeUnit.SECONDS)
                        && process.exitValue() == 0;
                if (!nativeDelivered) process.destroyForcibly();
            } else if (SystemTray.isSupported()) {
                SystemTray tray = SystemTray.getSystemTray();
                if (distractionTrayIcon == null) {
                    java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(24, 24, java.awt.image.BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = image.createGraphics();
                    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g.setColor(ThemeManager.accent()); g.fillOval(2, 2, 20, 20);
                    g.setColor(Color.WHITE); g.setFont(new Font("SansSerif", Font.BOLD, 13)); g.drawString("F", 9, 17); g.dispose();
                    distractionTrayIcon = new TrayIcon(image, "Focus Forge");
                    distractionTrayIcon.setImageAutoSize(true); tray.add(distractionTrayIcon);
                }
                distractionTrayIcon.displayMessage(title, "COME BACK! " + message, TrayIcon.MessageType.WARNING);
                nativeDelivered = true;
            }
        } catch (Exception ex) {
            System.err.println("FocusForge notification delivery failed: " + ex.getMessage());
        }
        // Keep a visible fallback even when macOS Notification Center blocks osascript
        // notifications (for example, before the user has allowed notifications).
        if (System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("mac")) {
            // macOS can report a successful osascript exit even when Notification
            // Center suppresses delivery. The always-on-top FocusForge toast keeps
            // the user visibly informed; the native notification is still attempted.
            showInAppToast(title + " — COME BACK!", message);
        } else if (!nativeDelivered) {
            showInAppToast(title + " — COME BACK!", message);
        }
    }

    private void showInAppToast(String title, String message) {
        SwingUtilities.invokeLater(() -> {
            JWindow toast = new JWindow(this);
            JPanel panel = new GradientPanel(new BorderLayout(8, 5));
            panel.setBorder(new EmptyBorder(13, 17, 13, 17));
            JLabel heading = new JLabel(title);
            heading.setForeground(Color.WHITE);
            heading.setFont(new Font("SansSerif", Font.BOLD, 15));
            JLabel body = new JLabel("<html><div style='width:260px;color:#FFFFFF'>" + message + "</div></html>");
            body.setForeground(Color.WHITE);
            panel.add(heading, BorderLayout.NORTH);
            panel.add(body, BorderLayout.CENTER);
            toast.setContentPane(panel);
            toast.pack();
            toast.setAlwaysOnTop(true);
            toast.setLocationRelativeTo(this);
            toast.setLocation(toast.getX() + Math.max(0, getWidth()/2 - toast.getWidth()/2),
                    toast.getY() + Math.max(0, getHeight()/2 - toast.getHeight()/2));
            toast.setVisible(true);
            javax.swing.Timer close = new javax.swing.Timer(4500, e -> { toast.dispose(); ((javax.swing.Timer)e.getSource()).stop(); });
            close.setRepeats(false);
            close.start();
        });
    }

    private void showPage(String page) {
        if ("Dashboard".equals(page)) dashboardPanel.load();
        if ("Courses & Tasks".equals(page)) plannerPanel.load();
        if ("Analytics".equals(page)) analyticsPanel.load();
        if ("History & Themes".equals(page)) historyPanel.load();
        cardLayout.show(content, page);
        pageTitle.setText(page);
        navigation.forEach((name, button) -> {
            boolean selected = name.equals(page);
            button.setBackground(selected ? ThemeManager.highlight() : ThemeManager.sidebar());
            button.setForeground(selected ? ThemeManager.accent() : ThemeManager.muted());
            button.putClientProperty("focusforge.hoverNormal", selected ? ThemeManager.highlight() : ThemeManager.sidebar());
            button.putClientProperty("focusforge.hoverText", selected ? ThemeManager.accent() : ThemeManager.muted());
        });
    }

    private static class DashboardPanel extends JPanel {
        private final DatabaseManager db; private final int userId;
        private final JPanel body = new JPanel(new GridLayout(2,2,14,14));
        private final JLabel sessionsValue=new JLabel(),minutesValue=new JLabel(),coinsValue=new JLabel(),tasksValue=new JLabel();
        private int statCardIndex=0;
        DashboardPanel(DatabaseManager db,int userId,java.util.function.Consumer<String> navigate){
            this.db=db;this.userId=userId;setOpaque(true);setBackground(ThemeManager.surface(0));putClientProperty("focusforge.surfaceIndex",0);setBorder(BorderFactory.createEmptyBorder(12,12,12,12));setLayout(new BorderLayout(0,16));
            JPanel welcome=new JPanel(new BorderLayout(16,0));welcome.setOpaque(true);welcome.setBackground(ThemeManager.surface(0));welcome.putClientProperty("focusforge.surfaceIndex",0);welcome.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ThemeManager.highlight(),1,true),new EmptyBorder(18,22,18,22)));
            JPanel welcomeCopy=new JPanel();welcomeCopy.setOpaque(false);welcomeCopy.setLayout(new BoxLayout(welcomeCopy,BoxLayout.Y_AXIS));
            JLabel welcomeEyebrow=new JLabel("YOUR PERSONAL STUDY SPACE");welcomeEyebrow.setForeground(ThemeManager.text());welcomeEyebrow.setFont(new Font("SansSerif",Font.BOLD,11));
            JLabel welcomeHeadline=new JLabel("Make today count.");welcomeHeadline.setForeground(ThemeManager.text());welcomeHeadline.setFont(new Font("SansSerif",Font.BOLD,20));
            welcomeCopy.add(welcomeEyebrow);welcomeCopy.add(Box.createVerticalStrut(5));welcomeCopy.add(welcomeHeadline);welcome.add(welcomeCopy,BorderLayout.CENTER);
            JButton focus=new JButton("Start focusing →");focus.addActionListener(e->navigate.accept("Focus Timer"));
            JPanel actions=new JPanel(new FlowLayout(FlowLayout.RIGHT));actions.setOpaque(false);JButton refresh=new JButton("Refresh"),clear=new JButton("Clear All History");actions.add(refresh);actions.add(clear);actions.add(focus);welcome.add(actions,BorderLayout.EAST);add(welcome,BorderLayout.NORTH);
            body.setOpaque(false);body.add(statCard("COMPLETED SESSIONS",sessionsValue));body.add(statCard("FOCUS MINUTES",minutesValue));body.add(statCard("FOCUS COINS",coinsValue));body.add(statCard("TASKS IN PLANNER",tasksValue));add(body,BorderLayout.CENTER);
            JPanel bottom=new JPanel(new GridLayout(1,2,14,0));bottom.setOpaque(false);bottom.add(actionCard("Focus session","Start a Pomodoro, Deep Focus or Study Sprint.","Open Focus Timer",()->navigate.accept("Focus Timer")));bottom.add(actionCard("Plan your workload","Organise courses, deadlines and study tasks.","Open planner",()->navigate.accept("Courses & Tasks")));add(bottom,BorderLayout.SOUTH);
            refresh.addActionListener(e->load());clear.addActionListener(e->{if(JOptionPane.showConfirmDialog(this,"Delete all historical focus-session records? Courses, tasks, lifetime XP and coins will be preserved.","Confirm clear all history",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)try{db.clearSessionHistory(userId);load();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}});
            load();
        }
        private JPanel statCard(String name,JLabel value){
            JPanel p=new GradientPanel(new BorderLayout(0,8),statCardIndex++);
            p.setBorder(new EmptyBorder(18,20,18,20));
            JLabel l=new JLabel(name);l.setForeground(Color.WHITE);l.setFont(new Font("SansSerif",Font.BOLD,10));
            value.setForeground(Color.WHITE);value.setFont(new Font("SansSerif",Font.BOLD,30));
            p.add(l,BorderLayout.NORTH);p.add(value,BorderLayout.CENTER);return p;
        }
        private JPanel actionCard(String title,String desc,String text,Runnable action){JPanel p=new JPanel(new BorderLayout(0,8));p.setBackground(ThemeManager.card());p.putClientProperty("focusforge.cardSurface",Boolean.TRUE);p.setBorder(new EmptyBorder(15,18,15,18));JLabel h=new JLabel(title);h.setForeground(ThemeManager.text());JLabel d=new JLabel(desc);d.setForeground(ThemeManager.muted());JButton b=new JButton(text);b.addActionListener(e->action.run());p.add(h,BorderLayout.NORTH);p.add(d,BorderLayout.CENTER);p.add(b,BorderLayout.SOUTH);return p;}
        void load(){try{var rows=db.getSessionRows(userId);int mins=0;for(String[] r:rows)mins+=Integer.parseInt(r[3])/60;sessionsValue.setText(String.valueOf(rows.size()));minutesValue.setText(String.valueOf(mins));coinsValue.setText(String.valueOf(db.getCoins(userId)));tasksValue.setText(String.valueOf(db.getTaskRows(userId).size()));revalidate();repaint();}catch(Exception e){sessionsValue.setText("—");}}
    }
}
