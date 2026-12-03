//Chapter 04 :- Pratice set 

//Q1 What will be the output of this program :- 
/*
int a = 10;
if(a = 11){
    System.out.println("I am 11")
}
else{
    System.out.println("I am not 11");
    }
*/

//Ans 01 

/*public class CODING {
public static void main(String[] args) {
    int a =10;
    if (a = 11) {
      System.out.println("I am 11");
    }
    else{
      System.out.println("I am not 11");
    }
//This question will throw error because we can't use assign operators in if-else condition
}
}*/

//Q2 Write a program to find out whether a student is pass or fail; if it require total 40% and at least 33% in each subject to pass. Assume 3 subjects and take marks as an input from users ?

//Ans 02

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Scanner sc =new Scanner(System.in);
System.out.println("Enter your marks in physics :- ");
double physics = sc.nextDouble(); 
System.out.println("Enter your marks in chemistry :- ");
double chemistry = sc.nextDouble();
System.out.println("Enter your marks in maths :- ");
double maths = sc.nextDouble();
double result = ((physics+chemistry+maths)/300.0)*100;
System.out.println("Your total result is :- ");
System.out.println(result);  
if (physics >= 33) {
  System.out.println("You are pass in physics");
}
else{
  System.out.println("You are failed in physics");
}
if (chemistry>= 33){
  System.out.println("You are pass in chemistry");
}
else{
  System.out.println("You are failed in chemistry"); 
}
if (maths >= 33){
  System.out.println("You are pass in maths");
}  
else{
  System.out.println("You are failed in maths");
}
if(result >= 40 && physics>= 33 && chemistry >= 33 && maths >= 33 ){
  System.out.println("You are over all passed the exam");
 }
 else {
 System.out.println("You are failed in overall exam ");
 }
}  
}*/

//Q3 calculate income tax paid by an employee to the government as per the slabs mentioned below :- 
/*

          income slab              Tax 
          2.5L - 5.0L              5%
          5.0L - 10.0L             20%
          Above 10.0L              30%

 Note that there is no tax below 2.5L. Take input amount from the user.         

*/

//Ans 03 

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter your income");
double income = sc.nextDouble(); 
double tax ;
if(income < 250000 ){
  System.out.println("You don't need to pay tax :- ");
}
else if(income >= 250000 && income < 500000){
  tax = income*0.05;
  System.out.println("you need to pay "+tax+" Tax ");
}
else if (income >= 500000 && income <1000000){
  tax = income*0.20;
  System.out.println("You need to pay "+tax+" Tax");
}
else if (income >= 1000000){
  tax = income*0.30;
  System.out.println("You need to pay "+tax+" Tax");
}
}  
}*/

//Q4 Write a java program to find out the day of the week given the number [1 for monday,2 for tuesday and so on !] 

//Ans 04

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number to find out the day of the week:-");
 int day = sc.nextInt(); 

 String result = switch (day) {
   case 1 -> "Monday";
   case 2 -> "Tuesday";
   case 3-> "Wednesday";
   case 4 -> "Thursday";
   case 5 -> "Friday";
   case 6 -> "Saturday";
   case 7 -> "Sunday";
   default -> "Invalid";
 };
 System.out.println(result); 
}  
}*/

//Q5 Write a java program to find whether a year entered by the user is a leap year or not ? 

//Ans 05

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the year you want to check that is this a leap year or not :-");
 int year = sc.nextInt();
 if((year%100 != 0) || (year%400 == 0 && year%4 == 0) ){
  System.out.println("Year is leap year");
 }
 else{
  System.out.println("Year is not a leap year");
 }
}  
}*/

//Q6 Write a program to find out the type of website from the url ?
/*
        .com -> Commercial website
        .org -> Orginization website 
        .in  -> Indian website 
*/

//Ans 06

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the url to check the type of website :- ");
String check = sc.next();

String result = switch (check) {
  case ".com" -> "Commercial website";
  case ".org" -> "Organization website";
  case ".in" -> "Indian website";
  default -> "Invalid";
};  
 System.out.println(result); 
}  
}*/
