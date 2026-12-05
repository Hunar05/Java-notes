//Chapter 05 :- loops control instruction 

/*
Sometimes we want our programs to execute a few set of instruction over and over again for example - print 1 to 1000,print multiplication table of 7 ,etc.

loops make it easy for us to tell the computer that given set of instruction need to be executed repeatedly  
*/

//types of loops :- Primarily, there are three types of loops in java:
/*
(1) While loop
(2)do-while loop
(3)for loop

we will look into these one by one.
*/

//While loops :- 
/*
while (boolean condition)
{
//Statement --> This keep executing as long as the condition is true 
} 

If the condition never become false,the while loop keeps getting executed. such a loop is known as an infinite loop.
*/

//Ex:- 

/*public class CODING {
public static void main(String[] args) {
  System.out.println(1);
  System.out.println(2);
  System.out.println(3);

  System.out.println("Using loops:-");
  int i = 1;
  while (i<=3) {
    System.out.println(i);
    i =i+1;
  }

  while (true) { 
     System.out.println("I am an infinite loop!"); 
  }
}  
}*/

//Quick quize :- Write a program to print natural numbers from 100 to 200.

/*public class CODING {
public static void main(String[] args) {
  int i = 100;
  while(i <= 200){
  System.out.println(i);
  i = i+1;
  }  
}  
}*/

//do-while loops:- This loop is similar to a while loop except the fact that it is guranteed to execute at least once.
/*
 do{
 //code
 } while(condition);
*/

//While --> Checks the condition and executes the code.
//do-while --> Executes the code and then checks the condition.

//Ex:-

/*public class CODING {
public static void main(String[] args) {
    int a = 10;
    while (a<5) {
      System.out.println(a);
      a++;
    }


   int b =10;
   do{
    System.out.println(b);
    b++;
   }while(b<5);
}  
}*/

//Quick quize :- write a program to print first n natural number used do-while loop.

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number upto you want to print :- ");
    int n = sc.nextInt();
    int i = 1;
    do { 
        System.out.println(i);
        i++;
    } while (i<=n);
}  
}*/

//For loops :- 
/*
 The syntax of a for loop looks like this: 
 
 for(initialize;check_bool_expression;update){
 //code;
 }

 A for llop is usually used to execute a piece of code for specific number of times 
 */

//Ex:- 

/*public class CODING {
public static void main(String[] args) {
    for(int i = 1;i<=10; i++ ){
      System.out.println(i);
    }
}  
}*/

//Quick quize :- write a program to print first n odd number using a for loop.

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);  
System.out.println("Enter the number upto which you want to print odd numbers");
int n = s.nextInt();    
for(int i = 1;i<=n;i = i+2 ){
  System.out.println(i);
}
}  
}*/

//Decrementing for loops :- 

/*
 for(i = 7; i!=0;i--){
  system.out.println(i);
 } 

 This for loop keeps running until i becomes 0 
*/

// EX:- 
/* 
public class CODING {
public static void main(String[] args) {
  for(int i = 10; i>=0;i--){
 System.out.println(i);
  }
}  
}*/

//Quick quiz :- Write a problem to print first n natural number in reverse order 

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
  Scanner s = new Scanner(System.in);
  System.out.println("Enter the number from which you need to print natural number in reverse order :-  ");
  int n = s.nextInt();
  for(int i = n;i!=0;i-- ){
  System.out.println(i);
  }  
}  
}*/

//Break statement :- The break statement is used to exit the loop irrespective of whether the condition is true or false. whenever a "break" is encountered inside the loop,the control is sent outside the loop 

/*public class CODING {
public static void main(String[] args) {
    for(int i = 0;i<=10;i++){
      System.out.println(i);
      if(i == 6){
        System.out.println("Breaking the loop");
        break;
      }
    }
}  
}*/

//Continue statement :- The continue statement is used to immidetly move to the next iteration of the loop. The control is taken to the next iteration thus skipping everything below the "control" inside the loop for that iteration.

/*public class CODING {
public static void main(String[] args) {

   for( int  i = 0;i<=10;i++){
    if (i == 4) {
      continue;
    }
    System.out.println(i);
  }
}  
}*/

/*
 In a nut shell ...
 1)Break statement completely exits the loop
 2)continue statement skips the particular iteration of the loop 
 */
