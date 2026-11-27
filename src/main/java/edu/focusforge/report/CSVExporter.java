package edu.focusforge.report;

import edu.focusforge.database.DatabaseManager;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CSVExporter {
    private final DatabaseManager db;
    public CSVExporter(DatabaseManager db){this.db=db;}
    public void exportSessions(int userId,File file) throws Exception {
        List<String[]> rows=db.getSessionRows(userId);
        try(BufferedWriter w=new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file),StandardCharsets.UTF_8))){
            w.write("Session Type,Course,Duration Minutes,Elapsed Seconds,Efficiency,Completed At,Task Title");w.newLine();
            for(String[] row:rows){
                for(int i=0;i<row.length;i++){
                    if(i>0)w.write(",");
                    String value = row[i] == null ? "" : row[i].replace("\"", "\"\"");
                    w.write("\"" + value + "\"");
                }w.newLine();
            }
        }
    }
}
