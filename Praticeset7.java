//CHAPTER 07 - pratice set :- 

//Q1 Write a java method to print multiplication table of a number n ? 

//Ans 01:- 

/*import java.util.Scanner;
public class CODING {
public static void multiplication_table(int n,int i){
  if(i <= 10){
  System.out.println(n+"x"+i+"=" + (n*i));
  multiplication_table(n, i+1);
  };

}
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);  
  System.out.println("Enter the number of which multiplication table you want :- ");
  int x = sc.nextInt();
  multiplication_table(x,1);
} 
}*/

//Q2 Write a program using function to print the following pattern ?
/*

*
**
***
****

*/

//Ans 02:- 

/*import java.util.Scanner;
public class CODING {
public static void starpattern(int n){
  for(int i =0;i<=n;i++){ 
    for(int j=1;j<=i;j++){
      System.out.print("*");
    }
    System.out.println();
  }
}
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);  
    System.out.println("Enter the number up to which you want to print star :- ");
    int number = sc.nextInt();
    starpattern(number);
  }
}*/

//Q3 Write a recursive function to calculate sum of first n natural numbers ? 

//Ans 03:-

/*import java.util.Scanner;
public class CODING {
public static int sum(int n){
 int result; 
 if (n == 0){
  result = 0;
 }
 else if (n == 1){
  result = 1;
 }
 else{
  result = n + sum(n-1);
 }
 return result;
}
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number upto which you want to add:- "); 
    int n = sc.nextInt();
     int result = sum(n);
     System.out.println(result);
  }
}*/

//Q4 Write a function to print the following pattern ?
/*

****
***
**
*

*/

//Ans 04 :-

/*import java.util.Scanner;
public class CODING {
public static void reversepattern(int n){
  for(int i = n;i>=0;i--){
    for(int j = 1;j<=i;j++){
      System.out.print("*");
    }
    System.out.println();
  }
}
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the number up to which you want to print star :-");
      int n = sc.nextInt();
      reversepattern(n);
  }
}*/

//Q5 Write a function to print nth term of fibonacci series using recurison ?

//Ans 05:- 

/*import java.util.Scanner;
public class CODING {
public static int fibonacci(int n){
  int result;
  if(n == 0){
  result = 0;
  }
  else if(n == 1){
    result = 1;
  }
  else{
    result = fibonacci(n-1) + fibonacci(n-2);
  }
  return result;
}
  public static void main(String[] args) {
      Scanner Sc = new Scanner(System.in);
      System.out.println("Enter the number upto which you want to find the fibonacci number : - ");
      int n = Sc.nextInt();
      System.out.println(fibonacci(n));
  }
}*/

//Q6 Write a function to find average of a set of numbers passed as arguments ?

//Ans 06:-

/*import java.util.Scanner;
public class CODING {
public static int average(int ...arr){
 int sum =0;
 for(int element :arr){
  sum += element;
 }
 System.out.println("The average is :- ");
 return sum/arr.length;
}
  public static void main(String[] args) {
    Scanner Sc = new Scanner(System.in);
    System.out.println("Enter the size of an array :- ");
    int n = Sc.nextInt();  
    int[] array = new int [n];
    for(int i = 0;i<n;i++){
      System.out.println("Enter the "+i+"th term of an array :- ");
     int member = Sc.nextInt();
     array[i] = member;
    }
    System.out.println(average(array));
  }
}*/

//Q7 Repeat 4 using reccursion 

//Ans 07:-

/*import java.util.Scanner;
public class CODING {
public static void starpatter(int number,int star){
  if(star>=number){
    for(int i = 1;i<=number;i++){
      System.out.print("*");
    }
    System.out.println();
   starpatter(number+1,star);
  
  }
}
  public static void main(String[] args) {
      Scanner SC = new Scanner(System.in);
      System.out.println("Enter the number of star you want to print :- ");
      int n = SC.nextInt();
      starpatter(1,n);
  }
}*/

//Q8 Repeat 2 using Reccursion 

//Ans 08:-

/*  
import java.util.Scanner;
public class CODING {
public static void reversestarpattern(int n){
if(n>0){
  for(int i = 0;i<n;i++){
    System.out.print("*");
  }
  System.out.println();
  reversestarpattern(n-1);
}
}
public static void main(String[] args) {
   Scanner SC = new Scanner(System.in);
      System.out.println("Enter the number of star you want to print :- ");
      int n = SC.nextInt();
      reversestarpattern(n);   
  }
}*/

//Q9 Write a function to convert celsius temperature into fahrenheit ? 

//Ans 09:-

/*import java.util.Scanner;
public class CODING {
public static float temperature(float n){
float temperature ;
 temperature = (n*9/5.0f)+32.0f;
return temperature;
}
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the temperature in celsius which you want to convert to fahrenheit :- ");
  float n = sc.nextFloat();
 System.err.println(temperature(n));
}  
}*/

//Q10 Repeat 3 using iterative approach ? 

//Ans 10:-
 
/*import java.util.Scanner;
public class CODING {
public static int sum(int n){
  int sum = 0;
  for(int i = 0;i<=n;i++){
   sum +=i;
  }
  return sum;
}
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number upto which you want to add :- ");
       int n = sc.nextInt();
       System.out.println(sum(n));
  }
}*/
