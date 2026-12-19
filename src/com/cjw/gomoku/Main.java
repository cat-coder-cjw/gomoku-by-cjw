package com.cjw.gomoku;

import com.cjw.gomoku.model.Player;
import com.cjw.gomoku.model.Game;
import com.cjw.gomoku.util.InputUtil;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//Main是程序入口，负责：启动游戏、组织流程、接收用户操作、判断什么时候退出

public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("小明",1);
        Player player2 = new Player("小红",2);

        Game game = new Game(player1,player2);
        game.showPlayers();

        while(!game.isGameOver()) {
            game.showCurrentPlayer();                //光showCurrentPlayer（）不行，game才能调用该方法

            String rowInput = InputUtil.readLine();

            if(rowInput.equals("-1")) {
                System.out.println("游戏结束！");
                return;
            }

            if(rowInput.equals("undo")) {
                if(game.undo()) {
                    System.out.println("悔棋成功！");
                }
                game.showBoard();
                continue;
            }

            if(rowInput.equals("restart")) {
                game.restart();
                System.out.println("游戏已重新开始！");
                game.showBoard();
                continue;
            }

            int row = InputUtil.readInt(rowInput);
            int col = InputUtil.readInt(InputUtil.readLine());

            game.placeStone(row,col);
            game.showBoard();

        }
    }
}