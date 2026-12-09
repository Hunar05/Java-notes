//Chapter 06 :-

/*
 Array is a collection of similar types of data 
 
 use case :- storing marks of student 

 int[] marks = new int[5] ==> [datatype[array name];]

        [marks] ==> [][][][][] ------> 5x4 = 20       
 */

//Accessing Array Elements :- 
/*
 Array elements can be accessed as follows 
 marks[0] = 100
 marks[1] = 70
    .
    .
    .
    .
 marks[4] = 98
 
 so in a nut shell,this is how array works:

(1)int[] marks; ----> Declaration
   marks = new int[5]; ---> memory Allocation

(2)int[] marks = new int[5]; -----> Declaration mremory Allocation!

(3)int[] marks = {100,70,80,71,98} ----> declaration + initilize!

Array indices starts from 0 and goes till(n-1) where n is the size of the array
 */

 //Ex:- 

//method 01:-
/* 
 public class CODING {
 public static void main(String[] args) {
  int [] array ;
  array = new int[5];
  array [0] = 10;
  array [1] = 20;
  array [2] = 30;
  array [3] = 40;
  array [4] = 50;
  
  System.out.println(array[0]);
  System.out.println(array[1]);
  System.out.println(array[2]);
  System.out.println(array[3]);
  System.out.println(array[4]);
 }
 }*/

//method 02 :-
/* 
public class CODING {
  public static void main(String[] args) {
   int [] array = new int[5];
   array [0] = 60;
   array [1] = 70;
   array [2] = 80;
   array [3] = 90;
   array [4] = 100;
   
   System.out.println(array[0]);
   System.out.println(array[1]);
   System.out.println(array[2]);
   System.out.println(array[3]);
   System.out.println(array[4]);
  }
  }*/

//Method 03 :- 
/* 
public class CODING {
public static void main(String[] args) {
   int[] array = {100,200,300,400,500};

   System.out.println(array[0]);
   System.out.println(array[1]);
   System.out.println(array[2]);
   System.out.println(array[3]);
   System.out.println(array[4]);
}  
}*/

//Array length :- Array have a length property which gives the length of the array 

//Ex:- 
/* 
public class CODING {
  public static void main(String[] args) {
     int[] array = {100,200,300,400,500};
  
     System.out.println(array[0]);
     System.out.println(array[1]);
     System.out.println(array[2]);
     System.out.println(array[3]);
     System.out.println(array[4]);

     System.out.println(array.length);
  }  
  }*/ 

// Displaying an array :- An array can be displayed using a for loop:
/*
 for(int i = 0;i<marks.length;i++)
 {
  sout(marks[i]); => Array Traversal
 } 
 */

//For-each loop in java :- Array elements can also be traversed as follows:
/*
for(int element: Arr){
 sout(element); => prints all the element
}
*/ 

//Ex:- 

//displaying the array (Naive way):- 
/*public class CODING {
  public static void main(String[] args) {
     int[] array = {100,200,300,400,500};
  
     System.out.println(array[0]);
     System.out.println(array[1]);
     System.out.println(array[2]);
     System.out.println(array[3]);
     System.out.println(array[4]);

     System.out.println(array.length);
  }  
  }*/

  //Displaying the array using for loop :- 
  /*public class CODING {
    public static void main(String[] args) {
       int[] array = {100,200,300,400,500};
       for(int i = 0;i<array.length;i++){
        System.out.println(array[i]);
       }
      }
    }*/

 // Displaying the array using for-each loop:- 
 /*public class CODING {
  public static void main(String[] args) {
     int[] array = {100,200,300,400,500};
     for(int element:array){
      System.out.println(element);
     }
    }
  }*/
  
//Quick quize :- write a java program to print the element of an array in reverse order 
/* 
public class CODING {
public static void main(String[] args) {
  int[] array = {100,200,300,400,500};
  for(int i = array.length - 1;i>=0;i--){
   System.out.println(array[i]);
  } 
}
}*/

//Multidimensional 2-D Array:- A 2-D array can be creted as follows :
/*
 int[][] flats = new int[2][3] 

we can add elements to this array as follows 
flats[0][0] = 100
flats[0][1] = 101
flats[0][2] = 102
  .
  .
  .
  .
  & so on!
 
 This 2-D array can be visualized as follows

          [0]    [1]    [2]
 [0]Row1  (0,0)  (0,1)  (0,2)
 [1]Rows2 (1,0)  (1,1)  (1,2)

 similarly a 3-D array can be operated as follows :- 

 string[][][] arr = new string[2][3][4];
 */

 //Ex:- 
/* 
 public class CODING {
 public static void main(String[] args) {
  int[] [] array = new int [2][3];
  array[0][0] = 101;
  array[0][1] = 102;
  array[0][2] = 103;
  array[1][0] = 201;
  array[1][1] = 202;
  array[1][2] = 203; 
  
  for(int i =0;i<array.length;i++ ){
    for(int j = 0;j<array[i].length;j++){
      System.out.print(array[i][j]);
      System.out.print(" ");
    }
    System.out.println();
  }
 }
 }*/

 //For 3-D array :- 
 /*public class CODING {
  public static void main(String[] args) {
   int[][][] array = new int [2][3][3];
   array[0][0][0] = 101;
   array[0][0][1] = 102;
   array[0][0][2] = 103;
   array[0][1][0] = 104;
   array[0][1][1] = 105;
   array[0][1][2] = 106;
   array[0][2][0] = 107;
   array[0][2][1] = 108;
   array[0][2][2] = 109;
   array[1][0][0] = 110;
   array[1][0][1] = 111;
   array[1][0][2] = 112;
   array[1][1][0] = 113;
   array[1][1][1] = 114;
   array[1][1][2] = 115;
   array[1][2][0] = 116;
   array[1][2][1] = 117;
   array[1][2][2] = 118;

   for(int i =0;i<array.length;i++ ){
     for(int j = 0;j<array[i].length;j++){
      for(int k = 0;k<array[i][j].length;k++){
       System.out.print(array[i][j][k]);
       System.out.print(" ");
      }
      System.out.println();
     }
     System.out.println();
   }
  }
}*/
