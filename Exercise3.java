//Exercise 3 :- Create a class game , which allows a user to play "Guess the Number"

//Game should have the following methods :- 
/*
1)Constructor to generate the random number.
2)takeUserInput() to take a user input of number
3)isCorrectNumber() to detect whether the number entered by the user is true 
4)getter and setter for noOfGusses 
use properties such as noOfGusses(int) , etc to get this task done !

*/

/*import java.util.Random;
import java.util.Scanner;
class Game{
  private int n ;
  private int input;
  private int guess= 0;

  public Game(){
  Random random = new Random();
  n = random.nextInt(1,10); 
  }

  public void takeuserinput(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number you want to guess :- ");
    input = sc.nextInt();
  }
 
  public boolean  iscorrectnumber(){
    guess ++;

    if(n == input){
      return true;
    }
    else{
      return false;
    }
  }
  public int getinput(){
    System.out.print("The number entered by you :- ");
    return input;
  }
  public int noofguesses(){
   System.out.print("Chances used by you :- ");  
    return guess;
  }
  public int getrandom(){
    System.out.print("The number entered by Computer :- ");
    return n;
  }
  public void hint(){
  if(input > n ){
    System.out.println("The number entered by you is greater than the answer");
  }
  else if(input < n){
System.out.println("The number entered by you is smaller than the answer");
  }
  }
}
public class CODING {
public static void main(String[] args) {
    Game G1 = new Game();
    boolean b1;
    do {
    G1.takeuserinput();  
    b1 = G1.iscorrectnumber();
    G1.hint();
    } while (b1 == false);
   System.out.println(G1.getinput());
   System.out.println(G1.getrandom());  
   System.out.println(G1.noofguesses());
  }  
}*/

//Exercise 03 solution by code with harry :- 

/* 
import java.util.Random;
import java.util.Scanner;

class Game{
  public int number;
  public int inputnumber;
  public int noofguesses;

  public int getnoofguesses(){
    return noofguesses;
  }

  public void setnoofguesses(int noofguesses){
    this.noofguesses = noofguesses;
  }

  Game(){
    Random rand = new Random();
    this.number = rand.nextInt(100);
  }

  void takeuserinput(){
    System.out.println("Guess the number :- ");
    Scanner sc = new Scanner(System.in);
    inputnumber = sc.nextInt();
  }

  boolean iscorrectnumber(){
    noofguesses++;
    if(inputnumber == number){
      System.out.format("Yes you gussed it right. it was %d\n You gussed it in %d attempts ", number,noofguesses);
     return true;
    }
    else if(inputnumber < number ){
      System.out.println("Too low...");
    } 
    else if(inputnumber > number ){
      System.out.println("Too High...");
    }
    return false;
  }
}
public class CODING {
public static void main(String[] args) {
    Game g = new Game();
    boolean b = false;
    while(!b){
      g.takeuserinput();
      b = g.iscorrectnumber();
      System.out.println(b);
    }
} 
}*/
