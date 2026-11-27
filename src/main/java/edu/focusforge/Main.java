package edu.focusforge;

import com.formdev.flatlaf.FlatDarkLaf;
import edu.focusforge.database.DatabaseManager;
import edu.focusforge.ui.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { FlatDarkLaf.setup(); } catch (Exception ignored) {}
            try {
                DatabaseManager db = new DatabaseManager();
                db.initialize();
                int userId = db.ensureUser("Student");
                boolean[] prefs=db.getUiPreferences(userId);
                edu.focusforge.ui.ThemeManager.configure(db.getActiveTheme(userId),prefs[0],prefs[1]);
                new MainFrame(db).setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Could not start FocusForge: " + ex.getMessage(),
                        "Startup error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }
}
