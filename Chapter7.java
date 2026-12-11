// Chapter07 : - Methods in java

/*
 some times our program grows in size and we want to separate  the logic of main method to other methods.
 
 For instance - If we are calculating average of a number pairs 5 times, we can use methods to avoids repeating the logic. 
 */

//Syntax of method:- A method is a function written inside a class since java is an object oriented language, we need to write the method inside some class
/*
data type name (){
// method body
}
Folling method returns sum of two numbers 

int my sum(inta,intb){
int c = a+b;
return c;   ------> return value
}
*/ 

//Ex:- 
/*public class CODING {
static int mysum(int a,int b){
  int c = a+b;
  return c;
}
public static void main(String[] args) {
   int x = 50;
   int y = 50;
   int c =mysum(x, y); 
  System.out.println(c);  
}
}*/
/* 
public class CODING {
static int logic(int x,int y){
  int z;
  if(x>y){
  z = x+y;
  }
  else{
    z = x*y;
  }
  return z;
}
  public static void main(String[] args) {
      int a = 100;
      int b = 50;
      int c =logic(a, b);
      int a1 = 50;
      int b1 = 100;
      int c1 =logic(a1, b1);
      System.out.println(c);
      System.out.println(c1);
  }
}*/

//Calling a method :- A method can be called by creating an object of the class in which the method exists followed by the method call:
/*
 calc obj = new calc(); -------> object creation 
    obj.MySum(a,b); ------> method call upon an object  
 */

//The values from the method call(a and b) are copied to the a and b of the function my sum() thus even if we modify the values a and b inside the method, the values in the main method will not change.

//Ex:- 
/* 
public class CODING {
  int logic(int x,int y){
    int z;
    if(x>y){
    z = x+y;
    }
    else{
      z = x*y;
    }
    return z;
  }
    public static void main(String[] args) {
        int a = 100;
        int b = 50;
        CODING obj = new CODING();
        int c =obj.logic(a, b);
        int a1 = 50;
        int b1 = 100;
        int c1 =obj.logic(a1, b1);
        System.out.println(c);
        System.out.println(c1);
    }
  }*/
 /* 
  public class CODING {
    static int logic(int x,int y){
      int z;
      if(x>y){
      z = x+y;
      }
      else{
        z = x*y;
      }
      x =900;
      return z;
    }
      public static void main(String[] args) {
          int a = 100;
          int b = 50;
          int c =logic(a, b);
          int a1 = 50;
          int b1 = 100;
          int c1 =logic(a1, b1);
          System.out.println(a);
          System.out.println(c);
          System.out.println(c1);
      }
    }*/

//VOID return type :- when we don't want our method to return anything, we use void as the return type.

//Ex:- 
/* 
public class CODING {
static void telljoke(){
  System.out.println("I invented the new word playgarsm");
}
  public static void main(String[] args) {
      telljoke();
  }
}*/

//Static Keyword :- Static keyword is used to associate a method of a given class with the class rather than the object. static method in a class is shared by all the objects.

/*
 Process of method invocation in java :- 
 Conside the method sum;
 int sum(inta,intb)
 {
 return a+b;
 } 
 The method is called like this:
 calc obj = new calc();
 c =obj.sum(2,3)

 The values 2 and 3 are copied to a and b and then a+b = 2+3 = 5 is returned in c which is an integer
 */

//Note :- In case of Array,the reference is passed.same is the case for object to methods

//Ex:- 
/* 
import java.util.Arrays;
public class CODING {
static void change(int a){
  a = 98;
}
static void change2(int [] arr){
  arr[0] = 10;
}
 public static void main(String[] args) {
     //Case 1 changing the integer :- 
     int x =5;
     change(x);
     System.out.println(x);

     //Case2 changing the array :- 
     int[] array = {5,20,30,40,50};
     change2(array);
     System.out.println(Arrays.toString(array));
 } 
}
*/

//Method over loading :- Two or more methods can have same name but different parameters.such method are called overloading methods
/*
 void foo()
 void foo(int a)        --------> overloaded function foo
 int foo(int a,int b) 

 method overloading cannot be performed by changing the return type of methods
 */

//Ex:- 
/* 
public class CODING {
static void foo(){
  System.out.println("Good mornig");
}
static void foo(int a){
  System.out.println("Good morning "+ a);
}
static void foo(int a , int b){
  System.out.println("Good morning "+ a + b);
}

//static int foo(int a,int b){
//   System.out.println("Good morning "+ a + b);    -------> This can't be done.(This will throw an error because two function has same name, we can't just overload the method by changing void to int or by adding return type).
//}

public static void main(String[] args) { 
   foo();
  foo(500);
  foo(500, 1000);
}
}*/

//Variable Arguments(varargs):- A function with vararg can be created in java using the following syntax:
/*
 public static void foo(int ...arr)
 {
  //arr is avaliable here as int[]arr
 } 
  foo can be called with zero or more arguments like this:
  foo(7) f(7,8,9) f(1,2,7,8,9)

  we can also create function bar like this 

  public static void bar (int a, int ... arr)   -------> At least one integer is required now
  {
  //code
  }
  bar can be called as bar(1),bar(1,2),bar(1,7,9,11) etc.
 */


 //EX:- 
/*  
public class CODING {

 public static int sum(int...arr){
 int result = 0;
  for(int element : arr){
 result +=element;
 }
 return result;
}
  public static void main(String[] args) {
      System.out.println("The sum of 0 element is "+ sum());
      System.out.println("The sum of 5 and 4 is :- " + sum(5,4));
      System.out.println("The sum of 5,4 and 3 is :- " + sum(5,4,3));
      System.out.println("The sum of 5,4,3 and 2 is :- " + sum(5,4,3,2));
      System.out.println("The sum of 5,4,3,2 and 1 is :- " + sum(5,4,3,2,1));
  }
}*/
/* 
public class CODING {

 public static int sum(int x,int...arr){
 int result = x;
  for(int element : arr){
 result +=element;
 }
 return result;
}
  public static void main(String[] args) {
      System.out.println("The sum of 0 element is "+ sum(5));
      System.out.println("The sum of 5 and 4 is :- " + sum(5,4));
      System.out.println("The sum of 5,4 and 3 is :- " + sum(5,4,3));
      System.out.println("The sum of 5,4,3 and 2 is :- " + sum(5,4,3,2));
      System.out.println("The sum of 5,4,3,2 and 1 is :- " + sum(5,4,3,2,1));
  }
}*/

//Recursion :- A function in java can call itself such a calling of function by itself is callled recursion
/*
 # EXAMPLE :- factorial of a number.
 
 factorial(n) = n*factorial(n-1) (where n should be greater than or equal to 1)
 */

 //Quick quize :- Write a program to calculate (recursion must be used) factorial of a number in java?
/* 
public class CODING {
public static int factorial_recursion(int n){
 int factorial;
  if(n==0||n==1){
  factorial = 1;
 }
 else{
  factorial = n*factorial_recursion(n-1);
 }
 return factorial;
}

public static int factorial_iteration(int n){
int result = 1;
  for(int i = n;i>=1;i--){
  result *= i ; 
}
return result;
}
  public static void main(String[] args) {
      System.out.println("Factorial using recursion :- " + factorial_recursion(8));
      System.out.println("Factorial using iteration :- "+ factorial_iteration(8));
    }
} */
/* 
public class CODING {
public static int fibonacci(int n){
  int result;
  if (n == 0){
    result = 0;
  }
  else if(n == 1){
   result = 1;
  }
  else{
    result = fibonacci(n-1)+fibonacci(n-2);
  }
  return result;
}
  public static void main(String[] args) {
      System.out.println("The fibonacci series for n term is :- "+ fibonacci(8));
  }
}
*/  
