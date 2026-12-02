//Chapter 04 :- Conditionals in java 

/*
Sometimes we want to watch comedy videos on youtube if the day is sunday.

sometimes,we order junk food if it is our friend's birthday in the hostel.

you might want to buy an umbrella if its ranning and you have money.

you order the meal if aloo or your faviourite bhindi is listed on the menu.

All these are decision which depends on a certain conditions being met.In java, we can execute instructions on a condition being met.
*/

//Decision making instructions in java:- 
/*
---> If-Else statement  
---> Switch statement 
 */

//If-Else statement :- The syntax of an if-else statement in c looks like that of c++ and javascript. java has a similar syntax too.It looks like:
/*
if (condition-to-be-checked){
 statement-if-condition-true;
}
else{
 statement-if-condition-false;
}
*/ 

//Ex:- 

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter your age:- ");
  int age = sc.nextInt();
  if (age >= 18) {
    System.out.println("Yes boy you can drive!");
  }
  else{
    System.out.println("No boy you cannot drive yet!");
  }
}  
}*/

/*public class CODING {
public static void main(String[] args) {
  int a =29;
  if(a>18){
    System.out.println("You can drive");
  }  
 // Note that the else block is optional
}  
}*/

//Relational operators in java :- relational operators are used to evaluate conditions(true or false) inside the if statements. some examples of relational operators are: 
/*
==,>=,<=,>,<,!=

Note :- '=' is used for assignment where as '==' is used for equality check.

the condition can be either true or false
*/

//Logical operators :- &&,|| and ! are the bmost commonly used logical operators in java.
/*
These are read as :- 

&& --> AND
|| --> OR
! --> NOT                           
*/

/* 

Y --> True
N--> false 

(1)AND operators :- Evaluate to true if both the conditions are true.

Y&&Y = Y
Y&&N = N
N&&Y = N
N&&N = N

(2)OR operators :- Evaluates to true when at least one of the conditions is true.

Y||Y = Y
Y||N = Y
N||Y = Y
N||N = N

(3)NOT operators :- Negates the given logic(true becomes false and false becomes true)

!Y = N
!N = Y
*/

//Ex:-
/* 
public class CODING {
public static void main(String[] args) {

boolean a = true;
boolean b = false;  
//AND operators :- 

if(a&&b){
  System.out.println("Y");  
}
else{
  System.out.println("N");
}

//OR operators :- 

if (a||b) {
  System.out.println("Y");
}
else{
  System.out.println("N");
}

//NOT operators :- 

System.out.print("Not(a) is ");
System.out.println(!a);
System.out.print("Not(b) is ");
System.out.println(!b);
}  
}
*/

//Else if clause :- Instead of using multiple if statement,we can also use else if along with if thus following an if-else-if ladder. using such kind of logic reduces indents.last else is executed only if all the conditions fail.
/*

Syntax:- 

if(condition){
   statement;
}
else if{
  statement;
}
else{
  statement;
}
*/ 

//Ex:- 
/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 System.out.println("Enter Your age :- ");
 Scanner sc = new Scanner(System.in);
 int age = sc.nextInt();
 if (age>56) {
  System.out.println("You are experienced!");
 }
 else if(age>46){
  System.out.println("You are semi-experienced");
}
else if (age>36){
  System.out.println("You are semi-semi-experienced");
}
else{
  System.out.println("You are not experienced");
}
}  
}*/

//Switch case control instructions :- switch-case is used when we have to make a choice between number of alternatives for a given variables.

/*

Syntax:- 

switch(var){
case C1:   
  code;
  break;
case C2:
  code;
  break;
case C3:
  code;
  break;
default:
  code      
}
  
var can be an integers,characters or string in java.

A switch can occur within another but in practice this is rarely done 
*/

//Ex:-
/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter Team name :- ");
String  Team = sc.next();
switch(Team){
case "csk":
  System.out.println("5 trophies");
  break;
case "mi":
  System.out.println("5 trophies");
  break;
case "kkr":
  System.out.println("3 trophies");
  break;
case "srh":
  System.out.println("1 trophy");
  break;
case "rr":
  System.out.println("1trophy");
  break;
case "Gt":
  System.out.println("1trophy");
  break;
case "dc":
  System.out.println("1trophy");
  break;
default:
  System.out.println("wrong");              
}
System.out.println("Thanks for using my code ");
}  
}*/

//Enhanced switch :- In java,enhanced switch is a feature introduced in java14(as a preview) and later finalized in java 17,making switch expression more powerful and concise, it simplifies the syntax, makes the code more readable, and avoids common pitfalls like fall-through
/*
Key features of enhanced switch : -

(1)switch as a Expression :- You can use switch as both a statement and an expression, allowing it to return a value.

int day = 5;
string result = switch(day){
case 1,2,3,4,5 -> "weekday";
case 6,7 -> "weekend";
default -> "Invalid";
};
system.out.println(result);

(2)Arrow(->) syntax:-Eliminates the need for break statements to prevent fall-through 

switch(day){
case 1,2,3,4,5 -> system.out.println("weekday");
case 6,7 -> system.out.println("weekend");
default -> system.out.println("Invalid day"); 
}

(3)Multiple lables per case : -You can group multiple cases together in a single line.

string type = switch (day){
case 1,2,3,4,5 -> "weekend";
case 6,7 -> "Holiday";
default -> "unknown";
};

(4)Yield keyword :- Used to return a value from a case in a switch expression

int numbers = 2;
string result = switch(number){
case 1 -> "one";
case 2 ->{
 yield "Two";
}
case 3 -> "Three";
default -> "Unknown"; 
};
system.out.println(result);

(5)improved Null Handling :- The enhanced switch can handle null values explicitly

string value = null;
string result = Switch(value){
case null -> "Null value";
case "Hello" -> "Greeting";
default-> "Default case";
};
system.out.println(result);

Benefits :- 

(1) reduces boilerplate code

(2) Avoids fall-through bugs

(3)Makes switch statements more versatile.

(4)Enhances readability and maintainability.
*/

//Ex:- 
/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int day = sc.nextInt();

   String result =  switch(day){
    case 1,2,3,4,5 -> "weekday";
    case 6,7 -> "Weekend";
    default -> "Invalid day";
  };
  System.out.println(result);
}  
}*/
