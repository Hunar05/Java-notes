//Chapter 8 pratice set :- 

//Q1 Create a class Employee with following properties and methoods :- 
/*
--> Salary (Property) (int)
--> getSalary (method returning int)
--> name (property) (String)
--> getName (Method returning String)
--> setName (method changing name)
*/

//Ans 01:-

/* 
import java.util.Scanner;
class Employee{
  Scanner sc = new Scanner(System.in);
  int salary;
  String Name;
  public int getsalary(){
    return salary;
  }
  public void getname() {
      System.out.println(Name);
  }
  public void setName(){
    System.out.println("Enter the name you want to change :- ");
    String name = sc.next();
    System.out.println(name);
  }
}
public class CODING {
public static void main(String[] args) {
    Employee Hunar = new Employee();
    Hunar.salary = 25;
    Hunar.Name = "Hunar verma";
   System.out.println(Hunar.getsalary());
   Hunar.getname();
   Hunar.setName();
 
}  
}*/

//Q2 Create a class cellphone with methods to print "ringing..." , "Vibrating..." etc ?

//Ans 02 :- 

/*class Cellphone{
String ringing;
String vibrating;

public void getringing(){
  System.out.println("Ringing ...");
}

public void getvibrating(){
  System.out.println("Vibrating ...");
}

}
public class CODING {
public static void main(String[] args) {
 
  Cellphone samsung = new Cellphone();
  samsung.getringing();
  samsung.getvibrating();
} 
}*/

//Q3 Create a class square with a method to initialize its side , calculate area , perimeter etc ?

//Ans 03:- 

/*import java.util.Scanner;
class Square{
  Scanner sc = new Scanner(System.in);
  int side;
  int area;
  int parimeters;

  public void getside(){
  System.out.println("Enter the side of square : -");
    side = sc.nextInt(); 
  }
  public void getarea(){
     area = side*side;
  }
  public void parameters(){
    parimeters = 4*side;
  }
  public void details(){
    System.out.println("Side :- "+ side);
    System.out.println("area :- "+ area);
    System.out.println("parimeters :- "+ parimeters);    
  }
}
public class CODING {
public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
 String choice;
 do {

 Square s1 = new Square();
  s1.getside();
  s1.getarea();
  s1.parameters();
  s1.details();  
  
   System.out.print("Do you want to calculate another square? (yes/no): ");
   choice = s.next().toLowerCase();
   } while (choice.equals("yes")); 

   System.out.println("Programs end here ....");
  }  
}*/

//Q4 Create a class Rectangle 8 repeat 3 ?

//Ans 04 :- 

/*import java.util.Scanner;
class rectangle{
  Scanner sc = new Scanner(System.in);
  int length;
  int breadth;
  int area;
  int parimeters;

  public void getlength(){
  System.out.println("Enter the length of rectangle : -");
    length = sc.nextInt(); 
  }
public void getbreadth(){
  System.out.println("Enter the breadth of rectangle : -");
    breadth = sc.nextInt(); 
  }


  public void getarea(){
     area = length*breadth;
  }
  public void parameters(){
    parimeters = (length+breadth) + 2;
  }
  public void details(){
    System.out.println("length :- "+ length);
    System.out.println("Breadth :- "+ breadth);
    System.out.println("area :- "+ area);
    System.out.println("parimeters :- "+ parimeters);    
  }
}
public class CODING {
public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
 String choice;
 do {

 rectangle s1 = new rectangle();
  s1.getlength();
  s1.getbreadth();
  s1.getarea();
  s1.parameters();
  s1.details();  
  
   System.out.print("Do you want to calculate another square? (yes/no): ");
   choice = s.next().toLowerCase();
   } while (choice.equals("yes")); 

   System.out.println("Programs end here ....");
  }  
}*/

//Q5 Create a class TommyVercitti for Rockstar games capable of hitting(print hitting...), Running , firing etc ?

//Ans 05 :-

/* 
class Tommyvecetti{

 public void gethit(){  
  System.out.println("hitting...");
  }
 public void getrun(){
  System.out.println("running...");
 }
 public void getfire(){
  System.out.println("Firing...");
 }
}
public class CODING {
public static void main(String[] args) {
  Tommyvecetti player = new Tommyvecetti();
  player.gethit();
  player.getrun();
  player.getfire();   
} 
}*/

//Q6 Repeat 4 for a circle ? 

//Ans 06:- 
/* 
import java.util.Scanner;
class circle{
  Scanner sc = new Scanner(System.in);
  float radius;
  double area;
  double parimeters;

  public void getside(){
  System.out.println("Enter the radius of circle : -");
    radius = sc.nextFloat(); 
  }
  public void getarea(){
     area = Math.PI*radius*radius;
  }
  public void parameters(){
    parimeters = 2*Math.PI*radius;
  }
  public void details(){
    System.out.println("radius :- "+ radius);
    System.out.println("area :- "+ area);
    System.out.println("parimeters :- "+ parimeters);    
  }
}
public class CODING {
public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
 String choice;
 do {

 circle s1 = new circle();
  s1.getside();
  s1.getarea();
  s1.parameters();
  s1.details();  
  
   System.out.print("Do you want to calculate another square? (yes/no): ");
   choice = s.next().toLowerCase();
   } while (choice.equals("yes")); 

   System.out.println("Programs end here ....");
  }  
}*/
