package com.cjw.gomoku.model;

//Player负责玩家信息（姓名和棋子类型）

public class Player {
    private String name;
    private int stone;

    public Player(String name, int stone) {
        this.name=name;
        this.stone=stone;
    }

    public String getName() {
        return name;
    }

    public int getStone() {
        return stone;
    }
}
