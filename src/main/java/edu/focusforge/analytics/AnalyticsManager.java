package edu.focusforge.analytics;
import edu.focusforge.database.DatabaseManager;
import java.sql.*;
import java.util.*;
public class AnalyticsManager {
 private final DatabaseManager db; public AnalyticsManager(DatabaseManager db){this.db=db;}
 public int getTotalSessions(int u)throws SQLException{return scalar(u,"SELECT COUNT(*) FROM sessions WHERE user_id=?");}
 public int getTotalFocusMinutes(int u)throws SQLException{return scalar(u,"SELECT COALESCE(SUM(elapsed_seconds),0)/60 FROM sessions WHERE user_id=?");}
 public int getCompletedTasks(int u)throws SQLException{return scalar(u,"SELECT COUNT(*) FROM tasks t JOIN courses c ON t.course_id=c.course_id WHERE c.user_id=? AND t.completed=1");}
 public int getTotalTasks(int u)throws SQLException{return scalar(u,"SELECT COUNT(*) FROM tasks t JOIN courses c ON t.course_id=c.course_id WHERE c.user_id=?");}
 private int scalar(int u,String q)throws SQLException{try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,u);try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):0;}}}
 public Map<String,Integer> getWeeklyMinutes(int u)throws SQLException{Map<String,Integer> m=new LinkedHashMap<>();String[] ds={"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};for(String d:ds)m.put(d,0);
 String q="SELECT strftime('%w',completed_at),COALESCE(SUM(elapsed_seconds),0)/60 FROM sessions WHERE user_id=? AND date(completed_at)>=date('now','-6 days') GROUP BY 1";
 try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,u);try(ResultSet r=p.executeQuery()){while(r.next()){int d=r.getInt(1);m.put(switch(d){case 1->"Mon";case 2->"Tue";case 3->"Wed";case 4->"Thu";case 5->"Fri";case 6->"Sat";default->"Sun";},r.getInt(2));}}}return m;}
 public Map<String,Integer> getCourseMinutes(int u)throws SQLException{Map<String,Integer> m=new LinkedHashMap<>();String q="SELECT COALESCE(course_tag,'Unassigned'),SUM(elapsed_seconds)/60 FROM sessions WHERE user_id=? GROUP BY course_tag ORDER BY 2 DESC";
 try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,u);try(ResultSet r=p.executeQuery()){while(r.next())m.put(r.getString(1),r.getInt(2));}}return m;}
 public Map<String,Integer> getDailyMinutes(int u)throws SQLException{Map<String,Integer> m=new LinkedHashMap<>();String q="SELECT date(completed_at),SUM(elapsed_seconds)/60 FROM sessions WHERE user_id=? AND date(completed_at)>=date('now','-13 days') GROUP BY date(completed_at) ORDER BY date(completed_at)";
 try(Connection c=db.connect();PreparedStatement p=c.prepareStatement(q)){p.setInt(1,u);try(ResultSet r=p.executeQuery()){while(r.next())m.put(r.getString(1),r.getInt(2));}}return m;}
}
