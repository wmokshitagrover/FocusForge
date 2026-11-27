package edu.focusforge.ui;
import edu.focusforge.database.DatabaseManager;import edu.focusforge.exception.SessionAlreadyActiveException;import edu.focusforge.model.*;import edu.focusforge.reward.RewardManager;
import javax.swing.*;import javax.swing.border.EmptyBorder;import java.awt.*;

public class FocusCockpitPanel extends JPanel {
 private static final Color CARD=ThemeManager.card(),TEXT=ThemeManager.text(),MUTED=ThemeManager.muted(),ACCENT=ThemeManager.accent(),DARK=ThemeManager.accent();
 private final DatabaseManager db;private final int uid;private final Runnable onDataChanged;private WorkSession session;private Integer selectedTaskId;private String selectedTaskTitle="",activeCourseTag="General";
 private final JLabel timer=new JLabel("25:00",SwingConstants.CENTER),status=new JLabel("Ready when you are",SwingConstants.CENTER);private final JComboBox<String> type=new JComboBox<>(new String[]{"Pomodoro","Deep Focus","Study Sprint"}),course=new JComboBox<>(),task=new JComboBox<>();
 private boolean loadingSelectors;private final JTextField customMinutes=new JTextField("30",5);private final javax.swing.Timer swingTimer,autoRefreshTimer;private final FloatingMiniWidget mini=new FloatingMiniWidget();
 public FocusCockpitPanel(DatabaseManager db,int uid){this(db,uid,()->{});}public FocusCockpitPanel(DatabaseManager db,int uid,Runnable callback){this.db=db;this.uid=uid;this.onDataChanged=callback;setOpaque(true);setBackground(ThemeManager.surface(1));putClientProperty("focusforge.surfaceIndex",1);setBorder(new EmptyBorder(12,12,12,12));setLayout(new BorderLayout(0,16));
 JPanel setup=card(new BorderLayout(8,8));setup.setBorder(new EmptyBorder(14,16,14,16));JPanel fields=new JPanel(new FlowLayout(FlowLayout.LEFT,9,6));fields.setOpaque(false);fields.add(label("Session",TEXT));fields.add(type);fields.add(label("Course",TEXT));fields.add(course);fields.add(label("Task Title",TEXT));fields.add(task);fields.add(label("Custom minutes",TEXT));customMinutes.setPreferredSize(new Dimension(64, type.getPreferredSize().height));fields.add(customMinutes);JButton refresh=new JButton("↻ Refresh Courses & Tasks");
 refresh.setToolTipText("Reload courses and pending tasks from the database");
 refresh.setFont(new Font("SansSerif",Font.BOLD,12));
 refresh.setMargin(new Insets(7,12,7,12));
 refresh.setOpaque(true);refresh.setContentAreaFilled(true);refresh.setFocusPainted(false);
 refresh.setBackground(ThemeManager.accent());refresh.setForeground(Color.WHITE);
 refresh.setBorder(BorderFactory.createCompoundBorder(
     BorderFactory.createLineBorder(ThemeManager.accent().darker(),1,true),
     BorderFactory.createEmptyBorder(5,9,5,9)));
 fields.add(refresh);
 JLabel descriptions=label("<html><b>Pomodoro:</b> 25-minute focus block with a short break afterward. &nbsp; <b>Deep Focus:</b> longer uninterrupted focus. &nbsp; <b>Study Sprint:</b> choose your own duration.</html>",MUTED);setup.add(fields,BorderLayout.CENTER);setup.add(descriptions,BorderLayout.SOUTH);
 JPanel center=new GradientPanel(new BorderLayout(0,12));center.setBorder(new EmptyBorder(28,20,25,20));timer.setFont(new Font("SansSerif",Font.BOLD,76));timer.setForeground(Color.WHITE);center.add(timer,BorderLayout.CENTER);JPanel controls=new JPanel(new FlowLayout());controls.setOpaque(false);JButton start=button("Start",ACCENT),pause=button("Pause",new Color(92,133,99)),resume=button("Resume",new Color(92,133,99)),cancel=button("Cancel",new Color(151,91,76));for(JButton b:new JButton[]{start,pause,resume,cancel})controls.add(b);status.setForeground(Color.WHITE);JPanel south=new JPanel(new BorderLayout());south.setOpaque(false);south.add(status,BorderLayout.NORTH);south.add(controls,BorderLayout.CENTER);center.add(south,BorderLayout.SOUTH);add(setup,BorderLayout.NORTH);add(center,BorderLayout.CENTER);
 loadCourses();course.addActionListener(e->{if(!loadingSelectors)loadTasks(null);});refresh.addActionListener(e->{
 try {
   loadCourses();
   status.setText("Courses and pending tasks refreshed. Automatic refresh is active.");
   JOptionPane.showMessageDialog(this,"Courses and pending tasks have been refreshed successfully.","Refresh complete",JOptionPane.INFORMATION_MESSAGE);
 } catch(Exception ex) {
   status.setText("Refresh failed: "+ex.getMessage());
   JOptionPane.showMessageDialog(this,"Could not refresh courses and tasks: "+ex.getMessage(),"Refresh failed",JOptionPane.WARNING_MESSAGE);
 }
 });swingTimer=new javax.swing.Timer(1000,e->tick());swingTimer.start();autoRefreshTimer=new javax.swing.Timer(5000,e->{if(!course.isPopupVisible()&&!task.isPopupVisible()){try{loadCourses();}catch(Exception ex){status.setText("Automatic refresh failed: "+ex.getMessage());}}});autoRefreshTimer.start();start.addActionListener(e->start());pause.addActionListener(e->pause());resume.addActionListener(e->{if(session!=null){session.resume();status.setText("Session resumed");}});cancel.addActionListener(e->cancel());}
 private JPanel card(LayoutManager l){JPanel p=new JPanel(l);p.setBackground(ThemeManager.card());p.putClientProperty("focusforge.cardSurface",Boolean.TRUE);return p;}private JLabel label(String s,Color c){JLabel l=new JLabel(s);l.setForeground(c);l.setFont(new Font("SansSerif",Font.PLAIN,12));return l;}private JButton button(String s,Color c){JButton b=new JButton(s);b.setBackground(c);b.setForeground(Color.WHITE);return b;}
 public boolean isSessionActive(){return session!=null&&session.isActive();}
 public void addMiniWidgetFocusListener(java.awt.event.WindowFocusListener listener){mini.addWindowFocusListener(listener);}
 public void refreshCoursesAndTasks(){loadCourses();}
 private void loadCourses(){
   String previousCourse=(String)course.getSelectedItem();
   String previousTask=(String)task.getSelectedItem();
   loadingSelectors=true;
   try {
     course.removeAllItems();
     try {
       int serial=1;
       for(String[] c:db.getCourseRows(uid))course.addItem(serial++ + "::" + c[0] + "::" + c[1]);
     }
     catch(Exception ex) { throw new IllegalStateException("Unable to load courses: "+ex.getMessage(),ex); }
     course.addItem("CUSTOM");
     if("CUSTOM".equals(previousCourse)) course.setSelectedItem("CUSTOM");
     else if(previousCourse!=null) {
       String previousId=selectorDatabaseId(previousCourse);
       for(int i=0;i<course.getItemCount();i++) {
         String item=course.getItemAt(i);
         if(!item.equals("CUSTOM")&&selectorDatabaseId(item).equals(previousId)) { course.setSelectedIndex(i); break; }
       }
     }
     if(course.getSelectedIndex()<0)course.setSelectedIndex(0);
   } finally { loadingSelectors=false; }
   loadTasks(previousTask);
 }
 private void loadTasks(String preferredTask){
   task.removeAllItems();
   String selected=(String)course.getSelectedItem();
   if(selected!=null&&!selected.equals("CUSTOM")){
     String id=selectorDatabaseId(selected);
     try {
       int serial=1;
       for(String[] t:db.getTaskRows(uid))
         if(t[6].equals(id)&&"0".equals(t[5]))task.addItem(serial++ + "::" + t[0] + "::" + t[2]);
     } catch(Exception ex) { throw new IllegalStateException("Unable to load tasks: "+ex.getMessage(),ex); }
   }
   task.addItem("CUSTOM");
   if("CUSTOM".equals(preferredTask)) task.setSelectedItem("CUSTOM");
   else if(preferredTask!=null) {
     String previousId=selectorDatabaseId(preferredTask);
     for(int i=0;i<task.getItemCount();i++) {
       String item=task.getItemAt(i);
       if(!item.equals("CUSTOM")&&selectorDatabaseId(item).equals(previousId)) { task.setSelectedIndex(i); break; }
     }
   }
   if(task.getSelectedIndex()<0)task.setSelectedIndex(0);
 }
 private String selectorDatabaseId(String item){String[] parts=item.split("::",3);return parts.length==3?parts[1]:parts[0];}
 private void start(){try{if(session!=null&&session.isActive())throw new SessionAlreadyActiveException("A session is already running.");String c=(String)course.getSelectedItem(),t=(String)task.getSelectedItem();String courseName=c==null?"General":c.equals("CUSTOM")?JOptionPane.showInputDialog(this,"Enter course name:"):c.split("::",3)[2];if(courseName==null||courseName.isBlank())return;selectedTaskId=null;selectedTaskTitle="";if(t!=null&&!t.equals("CUSTOM")){String[] p=t.split("::",3);selectedTaskId=Integer.valueOf(p.length==3?p[1]:p[0]);selectedTaskTitle=p.length==3?p[2]:p[1];}else if(t!=null){String v=JOptionPane.showInputDialog(this,"Enter task title:");if(v==null||v.isBlank())return;selectedTaskTitle=v;}activeCourseTag=courseName;session=switch(type.getSelectedIndex()){case 0->new PomodoroCycle();case 1->new DeepFocusBlock();default->new StudySprint(Integer.parseInt(customMinutes.getText().trim()),courseName,selectedTaskTitle);};session.start();status.setText("Session running • "+session.getSessionType()+" • "+courseName);mini.setVisible(true);updateDisplay();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Cannot start",JOptionPane.WARNING_MESSAGE);}}
 private void pause(){try{if(session==null)throw new IllegalStateException("Start a session first.");session.pause();status.setText("Session paused");}catch(Exception e){JOptionPane.showMessageDialog(this,e.getMessage());}}
 private void cancel(){if(session==null||!session.isActive())return;session.stop();mini.setVisible(false);status.setText("Session cancelled • Task remains pending");session=null;timer.setText("25:00");}
 private void tick(){if(session==null||!session.isActive()||session.isPaused())return;session.tick();updateDisplay();if(!session.isActive()&&session.getRemainingSeconds()==0)complete();}
 private void complete(){try{db.saveSession(uid,session,activeCourseTag,selectedTaskId,selectedTaskTitle);new RewardManager(db,uid).award(session);if(selectedTaskId!=null)db.markTaskComplete(selectedTaskId);db.unlockEligibleBadges(uid);Toolkit.getDefaultToolkit().beep();new javax.swing.Timer(350,e->{Toolkit.getDefaultToolkit().beep();((javax.swing.Timer)e.getSource()).stop();}).start();status.setText("Session completed • Task updated • Rewards awarded");java.awt.Window owner=SwingUtilities.getWindowAncestor(this);if(owner instanceof MainFrame frame)frame.showCompletionAlert();onDataChanged.run();loadCourses();}catch(Exception e){status.setText("Session finished; saving failed: "+e.getMessage());}mini.setVisible(false);}
 private void updateDisplay(){if(session==null)return;int s=session.getRemainingSeconds();timer.setText(String.format("%02d:%02d",s/60,s%60));mini.setTime(s);}
}
