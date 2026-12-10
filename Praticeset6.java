//Chapter 06 - pratice set:- 

//Q1 Create an array of 5 floats and calcluate thier sum ?

//Ans 01
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
 float [] array = new float[5];
 int sum =0;
 for (int i =0;i<array.length;i++){
  System.out.println("Enter the "+i+"th element of array ");
  float n = sc.nextFloat();
  array[i] = n;
  sum +=array[i];
 } 
 for(int i = 0;i<array.length;i++){
  System.out.println(array[i]);
 }
 System.out.println("The sum of 5 numbers given array is :- "+ sum);
}
}*/

//Q2 Write a program to find out whether a given integer is present in an array or not ? 

//Ans 02
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the size of array :- ");
   int n = sc.nextInt();
   int array [] = new int[n];
   for (int i =0;i<array.length;i++){
    System.out.println("Enter the "+i+"the element of array ");
    int element = sc.nextInt();
    array[i] = element;
   }  
   System.out.println("The array entered by you :- ");
   for(int i = 0;i<array.length;i++){
    System.out.println(array[i]);
   } 
   System.out.println("Enter the number you want to check in :- ");
   int check = sc.nextInt();
   boolean found = false;
   for (int i = 0;i<array.length;i++){
    if(check == array[i]){
      found = true;
      break;
    }
   }
   System.out.println(found);
}  
}*/

//Q3 Calculate the average marks form an array containing marks of all student in physics using for-each loop ?

//Ans 03:-
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc =  new Scanner(System.in);
 System.out.println("Enter the size of array :- ");
 int n = sc.nextInt();
 float [] array = new float[n];
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an aaray :-");
     float element = sc.nextFloat();
     array[i] = element;
 }
 float sum = 0;
 System.out.println("The marks enter by the you:- "); 
 for(float display:array){
  System.out.print(display);
  System.out.println(" ");
   sum += display; 
 }
 System.out.println("The average marks of physics :- "+ sum/n);
}  
}*/

//Q4 Create a program to add two matrices of size 2x3 ? 

//Ans 04:-
/*  
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new  Scanner(System.in);
 System.out.println("Enter the elemrnt of first matrix :- ");
 int[][] matrix1 = new int[2][3];
 for (int i = 0; i < matrix1.length; i++) {
     for(int j = 0;j< matrix1[i].length;j++){
     System.out.println("Entter the "+ i + j +"th element of 1st array");
      int element1 = sc.nextInt();
     matrix1[i][j] = element1;
     }
 }
 System.out.println("The 1st matrix entered by you");
 for(int[] row:matrix1){
  for(int display1:row){
  System.out.print(display1 + " " );
  } 
  System.out.println(" ");
}

 System.out.println("Enter the elemrnt of second matrix :- ");
 int[][] matrix2 = new int[2][3];
 for (int i = 0; i < matrix1.length; i++) {
     for(int j = 0;j< matrix1[i].length;j++){
     System.out.println("Entter the "+ i + j +"th element of 2nd array");
      int element2 = sc.nextInt();
     matrix2[i][j] = element2;
     }
  }

  System.out.println("The 2nd matrix entered by you");
  for(int[] row:matrix2){
   for(int display2:row){
   System.out.print(display2 + " " );
   } 
   System.out.println(" ");
 }

 int rows = matrix1.length;
 int column =matrix1[0].length;
 int[][] sum = new int[rows][column];

 for(int i =0;i<rows;i++){
  for(int j =0;j<column;j++){
    sum [i][j] = matrix1[i][j] + matrix2[i][j];
  }
 }
 System.out.println("The sum of the Two matrices are:- ");
 for(int[] display3:sum){
  for(int display4: display3){
    System.out.print(display4 + " ");
  }
  System.out.println();
 }
}  
}*/

//Q5 Write a java program to reverse an array ? 

//Ans 05 :-
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the size of array:-");
 int n = sc.nextInt();
 int [] array = new int[n];   
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an array :- ");
   int store = sc.nextInt();
   array[i] = store;
 }

 for(int j = array.length-1;j>=0;j--){
  System.out.print(array[j] + " ");
 }

}
}*/

//Q6 Write a java program to find the maximum element in an array ?

//Ans 06:- 
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the size of array:-");
 int n = sc.nextInt();
 int [] array = new int[n];   
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an array :- ");
   int store = sc.nextInt();
   array[i] = store;
 }
 System.out.println("The array enter by you is :- ");
 for(int j = 0;j<array.length;j++){
  System.out.print(array[j] + " ");
 }
 System.out.println();
 int maximum = 0;
 for(int k =0;k<array.length;k++){
  if ( array[k] >=  maximum ){
    maximum = array[k];
  }
 }
 System.out.println("The maximum element:- " + maximum);
}
}*/

//Q7 Write a java program to find the minimum element in a java array ?

//Ans07:- 

/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the size of array:-");
 int n = sc.nextInt();
 int [] array = new int[n];   
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an array :- ");
   int store = sc.nextInt();
   array[i] = store;
 }
 System.out.println("The array enter by you is :- ");
 for(int j = 0;j<array.length;j++){
  System.out.print(array[j] + " ");
 }
 System.out.println();
 
 System.out.println();
 int maximum = 0;
 for(int k =0;k<array.length;k++){
  if ( array[k] >=  maximum ){
    maximum = array[k];
  }
 }

 int minimum = maximum;
 for(int k =0;k<array.length;k++){
  if (  array[k]  <=  minimum  ){
    minimum = array[k];
  }
 }
 System.out.println("The minimum element:- " + minimum);
}
}*/

//Q8 Write a java program to find whether an array is sorted or not ? 

//Ans 08 :- 
/* 
import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the size of array:-");
 int n = sc.nextInt();
 int [] array = new int[n];   
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an array :- ");
   int store = sc.nextInt();
   array[i] = store;
 }
 System.out.println("The array enter by you is :- ");
 for(int j = 0;j<array.length;j++){
  System.out.print(array[j] + " ");
 }
 System.out.println();
 boolean check = true;
  System.out.println("Enter 1 to check the array is sorted in accending order and 2 to check the array is sorted in decending order :- ");
   int choice = sc.nextInt(); 
     if (choice == 1) {
      for (int i = 0; i < array.length-1; i++) {
        if(array[i]>array[i+1]){
          check = false;
        }
      }
     }
    else if (choice == 2){
      for (int i = 0; i < array.length-1; i++) {
        if(array[i]<array[i+1]){
          check = false;
        }
      }
    }
    else{
      System.out.println("Error");
    }
 System.out.println(check);
}
}*/

//Some important points:- 
/*import java.util.Scanner;
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the size of array:-");
 int n = sc.nextInt();
 int [] array = new int[n];   
 for (int i = 0; i < n; i++) {
     System.out.println("Enter the "+i+" th element of an array :- ");
   int store = sc.nextInt();
   array[i] = store;
 }
 System.out.println("The array enter by you is :- ");
 for(int j = 0;j<array.length;j++){
  System.out.print(array[j] + " ");
 }
 System.out.println();
// reversing the array :- 
int l = n;
int half = Math.floorDiv(l, 2);
int temp;

for (int i = 0; i < half; i++) {
    temp = array[i];
     array[i] = array[l-i-1] ;
    array[l-i-1] = temp;
}
for(int element:array){
  System.out.print(element + " ");
}
}
}*/

//Integer.MAX_VALUE :- Integer.MAX_VALUE is a constant defined in Integer class,It has value of 2,147,483,647(which is the maimum value for 32-bit signed integer)

//Integer.MIN_VALUE :- Integer.MIN_VALUE is the representation of smallest possible value that a variable of type int can hold in java,it has the value of -2,147,478,648(which is the minimum value for a 32-bit signed integer)

//Sorting Array in java :- 

//Accending order:-
/* 
import java.util.Arrays;
public class CODING {
public static void main(String[] args) {
 
  int [] number = {5,2,8,1,3};
  Arrays.sort(number);
  System.out.println("Sorrted array :" + Arrays.toString(number));
}  
}*/

//Decending order:- 
/* 
import java.util.Arrays;
import java.util.Collections;
public class CODING {
public static void main(String[] args) {
 Integer[] numbers = {5,2,8,1,3};
 Arrays.sort(numbers,Collections.reverseOrder());
 
 System.out.println("Sorted in descending order:"+ Arrays.toString(numbers));
}
}*/
