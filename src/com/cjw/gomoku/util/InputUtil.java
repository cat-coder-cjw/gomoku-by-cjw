package com.cjw.gomoku.util;

import java.util.Scanner;

//InputUtil负责读取用户输入、处理输入格式

public class InputUtil {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readLine() {
        String line = SCANNER.nextLine();
        return line.trim();
    }

    public static int readInt(String input) {
        while(true) {

            try {
                return Integer.parseInt(input);
            } catch(NumberFormatException e) {
                System.out.println("输入格式错误，请输入数字！");
                input = readLine();
            }
        }
    }
}
