Gomoku - Java 五子棋

一个使用 Java 编写的命令行五子棋项目，支持双人对战、落子校验、胜负判断、悔棋和重新开始。

1. 项目介绍

本项目使用 Java 21 开发，通过面向对象编程实现基本的五子棋游戏。

棋盘大小为 15 × 15，支持两名玩家轮流落子。横向、纵向或斜向连续五颗同色棋子即可获胜。

2. 项目功能

* 15 × 15 棋盘显示
* 黑白双方轮流落子
* 检查坐标是否越界
* 检查当前位置是否已经有棋子
* 检查落子是否合法
* 自动判断横向、纵向和两个斜向的五连胜利
* 检查棋盘是否已满，判断和棋
* 支持悔棋
* 支持游戏进行中重新开始
* 支持游戏结束后重新开始
* 支持输入 -1 退出游戏
* 处理非数字输入异常

3. 项目结构

gomoku-by-cjw
└── src
└── com.cjw.gomoku
├── Main.java
├── model
│   ├── Board.java
│   ├── Game.java
│   └── Player.java
└── util
└── InputUtil.java

类的职责

类	主要职责
Main	程序入口，负责组织游戏流程和接收用户指令
Board	管理棋盘数据、显示棋盘、落子、悔棋和胜负判断
Game	管理游戏状态、当前玩家、落子流程、悔棋历史和重新开始
Player	保存玩家姓名和棋子类型
InputUtil	负责读取用户输入和处理数字转换异常

4. 运行环境

* JDK 21
* IntelliJ IDEA
* Windows

5. 运行方法

方法一：使用 IntelliJ IDEA

1. 克隆或下载本项目。
2. 使用 IntelliJ IDEA 打开项目。
3. 配置 JDK 21。
4. 找到 Main.java。
5. 运行 main() 方法。

方法二：使用命令行

在项目根目录执行：

javac -encoding UTF-8 -d out src/com/cjw/gomoku/Main.java src/com/cjw/gomoku/model/*.java src/com/cjw/gomoku/util/*.java

编译成功后执行：

java -cp out com.cjw.gomoku.Main

6. 游戏操作

输入	功能
输入行号和列号	落子，坐标范围为 0～14
undo	撤销最近一次成功落子
restart	重新开始游戏
-1	退出游戏

7. 开发过程中的收获

通过本项目，我练习并巩固了以下 Java 知识：

* 类与对象、构造方法和 this
* 封装、成员变量和 getter 方法
* 方法的定义、调用、参数和返回值
* 对象之间的组合与调用关系
* 一维数组和二维数组
* ArrayList 集合及其常用方法
* while、for、if 等流程控制
* boolean 返回值和提前返回
* try-catch 异常处理
* Java 包结构和类的职责划分
* Git 基本操作和渐进式提交

8. 开发心得

开发过程中，我逐步将游戏拆分为不同的类，让每个类负责相对独立的功能。

在实现悔棋功能时，使用 ArrayList<int[]> 保存每一步落子记录，并通过历史记录恢复当前玩家和棋盘状态。

在实现重新开始功能时，使用两层 while 循环分别管理单局游戏和多局游戏的流程。

这个项目让我进一步理解了面向对象编程，也让我体会到将一个完整程序拆分成多个职责清晰的类的重要性。

⸻

项目名称： Gomoku by CJW
开发语言： Java
JDK 版本： 21