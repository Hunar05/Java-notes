//Exercise 2:- Rock,paper,scissors :- 

/* 
import java.util.Random;
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Random computer = new Random();
Scanner user = new Scanner(System.in);
while(true){
System.out.println("Enter 1 to start the game and 0 to end");
int game = user.nextInt();
switch(game){
  case 1 :
int i = 1;
int result = 0; 
while (i <= 3) {
  System.out.println("Enter 1 for rock , Enter 2 for paper , Enter 3 for scissor");
  int input = user.nextInt();
  int input1 = computer.nextInt(3,6);
  if (input == 1) {
    System.out.println("You have selected rock");
  }
  else if (input == 2){
    System.out.println("You have selected paper");
  }
  else if (input ==3){
    System.out.println("You have selected scissor");
  }
  else{
    System.out.println("Error");
  }
  if (input1 == 3) {
    System.out.println("computer have selected rock");
  }
  else if (input1 == 4){
    System.out.println("computer have selected paper");
  }
  else if (input1 ==5){
    System.out.println("computer have selected scissor");
  }
  if ((input == 1 && input1 == 5 )|| (input == 2 && input1 == 3) || (input == 3 && input1 == 4)) {
    System.out.println("Congrulation you won");
    result = result +1;
  }
  else if((input == 1 && input1 == 3 )|| (input == 2 && input1 == 4) || (input == 3 && input1 == 5)){
    System.out.println("It's Draw");
    result = result;
  }
  else{
    System.out.println("Sorry you lost");
    result = result -1;
  }
  i = i+1;
} 
if (result >= 1){
  System.out.println("Congrulation You won");
}
else if(result == 0 ){
  System.out.println("It's draw try again");
}
else{
  System.out.println("You lost");
}
case 2:
System.out.println("END");
}
}
}
}
*/

//Exercise 02 solution by code with Harry :- 

/* 
import java.util.Random;
import java.util.Scanner; 
public class CODING {
public static void main(String[] args) {
 
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter 0 for rock, 1 for paper,2 for sissor ");
  int userinput = sc.nextInt();

  Random random = new Random();
  int computerinput = random.nextInt(1,3);
 
  if(userinput == computerinput){
    System.out.println("Draw");
  }
  else if (userinput == 0 && computerinput ==2 || userinput == 1 && computerinput == 0 || userinput == 2 && computerinput == 1 ){
    System.out.println("You won!");
  }
  else{
    System.out.println("Computer won!");
  }
}
}*/