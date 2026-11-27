package edu.focusforge.model;

public class User {
    private int userId;
    private String username;
    private int xp;
    private int coins;
    public User(int userId, String username, int xp, int coins) {
        this.userId=userId; this.username=username; this.xp=xp; this.coins=coins;
    }
    public int getUserId(){return userId;} public String getUsername(){return username;}
    public int getXp(){return xp;} public int getCoins(){return coins;}
    public void addXp(int value){xp+=Math.max(0,value);}
    public void addCoins(int value){coins+=Math.max(0,value);}
    public void spendCoins(int value) { if(value<0 || value>coins) throw new IllegalArgumentException("Insufficient coins"); coins-=value; }
}
