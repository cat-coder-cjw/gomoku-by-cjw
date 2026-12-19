package com.cjw.gomoku.model;

import java.util.ArrayList;

//Game负责游戏管理，包括：当前玩家、落子流程、切换玩家、胜负判断、悔棋历史

public class Game {
    private Board board = new Board();
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private boolean gameOver = false;
    private ArrayList<int[]> moveHistory = new ArrayList<>();

    public Game(Player player1, Player player2) {
        currentPlayer=player1;
        this.player1=player1;
        this.player2=player2;
    }

    public void showPlayers() {
        System.out.println("姓名："+player1.getName()+"棋子类型："+player1.getStone());
        System.out.println("姓名："+player2.getName()+"棋子类型："+player2.getStone());
    }

    public void showBoard() {
        board.display();
    }

    //交换当前玩家
    public void switchPlayer() {
        if(currentPlayer==player1) {
            currentPlayer=player2;
        } else {
            currentPlayer=player1;
        }
    }

    //提示当前玩家落子
    public void showCurrentPlayer() {
        System.out.println("当前玩家："+currentPlayer.getName()+"，棋子类型："+currentPlayer.getStone()+"，请落子");
    }

    //提示落子情况
    public boolean placeStone(int row, int col) {
        boolean success=board.placeStone(row,col,currentPlayer.getStone());
        if(success) {
            System.out.println("当前玩家落子成功！");
            moveHistory.add(new int[]{row,col,currentPlayer.getStone()});
            if(board.checkWin(row,col,currentPlayer.getStone())) {
                gameOver=true;
                System.out.println("当前玩家："+currentPlayer.getName()+"获胜！游戏结束");
                return true;
            }
            if(board.isFull()) {
                System.out.println("平局！游戏结束！");
                gameOver = true;
                return true;
            }
            switchPlayer();
            return true;
        }
        System.out.println("当前玩家落子失败！");
        return false;
    }

    //判断是否可以悔棋
    public boolean undo() {
        if(moveHistory.isEmpty()) {
            System.out.println("没有可以悔棋的记录！");
            return false;
        }
        int times_1= moveHistory.size()-1;
        int [] lastMove=moveHistory.get(times_1);
        if(lastMove[2]==player1.getStone()) {
            currentPlayer=player1;
        } else {
            currentPlayer=player2;
        }
        board.removeStone(lastMove[0],lastMove[1]);
        moveHistory.remove(times_1);//从历史记录中删除最后一次落子记录，否则下次悔棋时还会再次取到同一条记录
        gameOver=false;
        return true;
    }

    //判断获胜（真正的判断在Board中，这里只是读取结果）
    public boolean isGameOver() {
        return gameOver;
    }

    public void restart() {
        board.clear();
        moveHistory.clear();    //清理记录
        currentPlayer = player1;
        gameOver = false;
    }
}
