package com.cjw.gomoku.model;

//Board负责棋盘管理，包括：棋盘数据、显示棋盘、落子、移除棋子、判断五连

public class Board {

    private final int[][] grid;             //final：以后不能让grid指向另一个数组，但数组内部的数据仍然可以修改
    public Board() {                       //即使无参，构造方法后面也必须带圆括号
        grid=new int [15][15];
    }

    //画棋盘
    public void display() {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                if (grid[i][j] == 0) {
                    System.out.print(" . ");//黑棋
                } else if (grid[i][j] == 1) {
                    System.out.print(" X ");
                } else {
                    System.out.print(" O ");//白棋
                }
            }
            System.out.println();
        }
    }

    //落子
    public boolean placeStone(int row, int col, int stone) {   //row：行，col：列，stone：棋子类型
        if(row>=0 && row<=14 && col>=0 && col<=14 && grid[row][col]==0 && (stone==1||stone==2)) {
            grid[row][col]=stone;
            return true;
        }
        return false;
    }

    //悔棋
    public void removeStone(int row, int col) {
        grid[row][col] = 0;
    }

    //判断获胜
    public boolean checkWin(int row, int col, int stone) {
        int count = 1;
        for (int i=0; col-1-i>=0; i++) {
            if (grid[row][col-1-i] == stone) count++;
            else break;
        }
        for (int i=0; col+1+i<15; i++) {
            if (grid[row][col+1+i] == stone) count++;
            else break;

        }
        if (count >= 5) return true;

        count = 1;
        for (int i=0; row-1-i>=0; i++) {
            if (grid[row-1-i][col] == stone) count++;
            else break;
        }
        for (int i=0; row+1+i<15; i++) {
            if (grid[row+1+i][col] == stone) count++;
            else break;
        }
        if (count >= 5) return true;

        count = 1;
        for (int i=0; row-1-i>=0 && col-1-i>=0; i++) {
            if (grid[row-1-i][col-1-i] == stone) count++;
            else break;
        }
        for (int i=0; row+1+i<15 && col+1+i<15; i++) {
            if (grid[row+1+i][col+1+i] == stone) count++;
            else break;
        }
        if (count >= 5) return true;

        count = 1;
        for (int i=0; row-1-i>=0 && col+1+i<15; i++) {
            if (grid[row-1-i][col+1+i] == stone) count++;
            else break;
        }
        for (int i=0; row+1+i<15 && col-1-i>=0; i++) {
            if (grid[row+1+i][col-1-i] == stone) count++;
            else break;
        }
        if (count >= 5) return true;
        return false;
    }

    //判断和棋
    public boolean isFull() {
        for(int i=0;i<15;i++) {
            for(int j=0;j<15;j++) {
                if(grid[i][j]==0) {
                    return false;
                }
            }
        }
        return true;
    }

    //清空棋盘
    public void clear() {
        for(int i=0;i<15;i++) {
            for(int j=0;j<15;j++) {
                grid[i][j]=0;
            }
        }
    }

}
