package tictac;

public class Player {
  char symbol;
  String name;
  Player(String name,char symbol){
    this.symbol=symbol;
    this.name=name;
    System.out.println("Player "+name+" has been created and it has chosen the symbol "+symbol);
  }
}
