package tictac;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Board board = new Board(3);  // create 3x3 board

        board.initPlayers(sc);       // read names + symbols
        board.startGame(sc);         // start game

        sc.close();
    }
}
