package tictac;

import java.util.*;

public class Board {

  char[][] grid;
  int n;

  Board(int n){
    this.n = n;
    grid = new char[n][n];
    for(int i=0; i<n; i++){
      Arrays.fill(grid[i],' ');
    }
    System.out.println("Board has been initialized with dimensions "+n+"x"+n);
  }

  Queue<Player> order = new LinkedList<>();
  boolean winner = false;

  // Player setup
  void initPlayers(Scanner sc){
    System.out.println("Player 1 details:");
    String p1; char sym1;
    p1 = sc.next();
    sym1 = sc.next().charAt(0);
    Player player1 = new Player(p1, sym1);

    System.out.println("Player 2 details:");
    String p2; char sym2;
    p2 = sc.next();
    sym2 = sc.next().charAt(0);
    Player player2 = new Player(p2, sym2);

    order.add(player1);
    order.add(player2);
  }

  // Print board
  void printGrid(){
    for(int i=0;i<n;i++){
      System.out.print("| ");
      for(int j=0;j<n;j++){
        System.out.print(grid[i][j]);
        System.out.print(" | ");
      }
      System.out.println();
    }
  }

  // Check if valid move
  boolean checkValid(int x, int y){
    if(grid[x][y] == ' ') return true;
    return false;
  }

  // Game Loop
  void startGame(Scanner sc){

    while(!winner){

      printGrid();

      Player currentPlayer = order.peek();
      System.out.println(currentPlayer.name + "'s turn (" + currentPlayer.symbol + ")");
      System.out.println("Enter x y position:");

      int x = sc.nextInt();
      int y = sc.nextInt();

      order.poll(); // remove current player from queue

      // invalid move
      if(!checkValid(x,y)){
        System.out.println("Invalid move! Try again.");
        order.add(currentPlayer);
        continue;
      }

      // place symbol
      grid[x][y] = currentPlayer.symbol;

      // check row, col, diagonals
      boolean row=true, col=true, diagonalleft=true, diagonalright=true;

      for(int i=0;i<n;i++) if(grid[i][y] != currentPlayer.symbol) row=false;
      for(int i=0;i<n;i++) if(grid[x][i] != currentPlayer.symbol) col=false;

      for(int i=0;i<n;i++) if(grid[i][i] != currentPlayer.symbol) diagonalleft=false;
      for(int i=0;i<n;i++) if(grid[n-1-i][i] != currentPlayer.symbol) diagonalright=false;

      // Win condition
      if(row || col || diagonalleft || diagonalright){
        printGrid();
        System.out.println(currentPlayer.name + " wins!");
        winner = true;
        break;
      }

      // If no winner, push back current player
      order.add(currentPlayer);
    }
  }
}
