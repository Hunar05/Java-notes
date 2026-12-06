// Chapter 05 pratice set :- 

//Q1 Write a program to print the following pattern :- 
/*

****
***
**
*

*/

//Ans 01

/*public class CODING {
public static void main(String[] args) {
 for(int i = 4;i>=1;i--){
  for(int j = 1;j<=i;j++){
    System.out.print("*");
  }
  System.out.println();
 }   
}  
}*/

//Q2 Write a program to sum first n even numbers using while loop ?

//Ans 02
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the even number upto which you wanted to add :-  ");
   int n = sc.nextInt();
   int i = 0;
   int sum = 0;
   while (i <=n ) {
    System.out.println(i);
    sum +=i; 
    i+=2;
   } 
   System.out.println("The sum of"+ n +"even numbers is :- "+sum);
}  
}*/

//Q3 Write a program to print multiplication table of a given number n ?

//Ans 03
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number of which you want to print multiplication table");
 int n = sc.nextInt();
 for(int i = 0;i<=10;i++){
  System.out.println(n +"x"+ i + "=" + n*i);
 }   
}
}*/

//Q4 Write a program to print multiplayer table of 10 in reverse order ?

//Ans 04
/* 
public class CODING {
public static void main(String[] args) {
int n =10;
for(int i = 10 ;i>=0;i--){
  System.out.println(n + "x" + i + "=" + i*n);
}   
}
}*/

//Q5 Write a program to find factorial of a given number using for loops ?

//Ans 05
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number of which you want to find factorial :- ");
 int n = sc.nextInt();
 int factorial = 1;
 for(int i = 1;i<=n;i++){
  System.out.println(i);
  factorial *=i;
 }
 System.out.println(factorial);
}  
}*/

//Q6 Repeat 5 using while loop ?

//Ans 06 

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number of which you want to find factorial :- ");
 int n = sc.nextInt();
 int factorial = 1;
 int i= 1;
 while(i<=n){
  System.out.println(i);
  factorial *= i ;
  i++;
}
System.out.println(factorial);
}
}*/

//Q7 Repeat 1 using for/while loop ? 

//Ans 07
/* 
public class CODING {
public static void main(String[] args) {
int i = 4;
  while (i>=1) {
  int j = 1;
  while (j<=i) {
    System.out.print("*");
    j++;
  }
  i--;
  System.out.println();
}  
}  
}*/

//Q8 What can be done using one type of loop can also be done using the other two types of loop - True or false ? 

//Ans 08 :- True  
 
//Q9 Write a program to calculate the sum of the numbers occuring in the multiplayer table of 8 ?  

//Ans 09 
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number upto which you want to sum the multiplications of 8 :-  ");
 int n = sc.nextInt();
 int sum =0;
 for(int i = 8;i<=8*n;i=i+8){
  System.out.println(i);
   sum += i;
 }
System.out.println("The sum of"+ n + "numbers of multiplication of 8 is :- " + sum);
}  
}*/

//Q10 A do while loop is excuted :- 
/*
1)At least once 
2)At least twice 
3)At most once  
*/

//Ans 10 :- At least once 

//Q11 Repeat 2 using for loop ? 

//Ans 11 :- 
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the first even number upto which you want to add :- ");
 int n = sc.nextInt();
 int sum = 0;
 for(int i = 0;i<=n;i=i+2){
  System.out.println(i);
  sum += i;
 }
 System.out.println("The sum of first "+ n +" even Numbers is "+sum);
}  
}*/
