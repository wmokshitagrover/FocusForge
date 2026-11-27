package edu.focusforge.reward;

import edu.focusforge.database.DatabaseManager;
import edu.focusforge.exception.InsufficientCoinsException;
import edu.focusforge.model.WorkSession;
import java.sql.SQLException;

public class RewardManager {
    private final DatabaseManager db;
    private final int userId;
    public RewardManager(DatabaseManager db,int userId){this.db=db;this.userId=userId;}
    public void award(WorkSession session) throws SQLException {
        db.updateRewards(userId,session.calculateXP(),session.calculateCoins());
    }
    public void purchaseTheme(int cost) throws SQLException, InsufficientCoinsException {
        int coins=db.getCoins(userId);
        if(cost<0 || coins<cost) throw new InsufficientCoinsException("Not enough Focus Coins.");
        db.updateRewards(userId,0,-cost);
    }
}
