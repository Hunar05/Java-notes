//Chapter 09 - pratice set :-

//Q1 Create a class Cylinder and use getter and setter to set it radius and height ? 

//Ans 01 

/* 
import java.util.Scanner;
class Cylinder{

  private double radius;
  private double height;

  public void setradius(double r){
   if(r>0 ){
    this.radius = r;
   }
   else{
    System.out.println("ERROR :- radius can't be zero or negative. ");
   }  
  }
  
   public void setheight(double h){
   if(h>0){  
    this.height = h;
   }
   else{
     System.out.println("ERROR :- height can't be zero or negative. ");
   }
  }
  
  public void getradius(){
   System.out.println("Radius :- "+ radius);
  }
 
  public void getheight(){
    System.out.println("Height :- "+ height);
  }
}
public class CODING {
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String choice ;
  do { 
    Cylinder c1 = new Cylinder();
    System.out.println("Enter the radius of cylinder :- ");
    double r1 = sc.nextDouble();
    c1.setradius(r1);
    
    System.out.println("Enter the height of cylinder :- ");
    double h1 = sc.nextDouble();
    c1.setheight(h1);
    
    c1.getradius();
    c1.getheight();

    System.out.println("Do you want to do it for annother cylinder :- (yes/no)");
    choice = sc.next();
  } while (choice.equalsIgnoreCase("yes"));
 System.out.println("Your program ends here .....");

}  
}
*/

//Q2 Use (1) to Calculate surface area and volume of the Cylinder ?

//Ans02 :- 

/* 
import java.util.Scanner;
class Cylinder{

  private double radius;
  private double height;
  private double surfacearea;
  private double volume;

  public void setradius(double r){
   if(r>0 ){
    this.radius = r;
   }
   else{
    System.out.println("ERROR :- radius can't be zero or negative. ");
   }  
  }
  
   public void setheight(double h){
   if(h>0){  
    this.height = h;
   }
   else{
     System.out.println("ERROR :- height can't be zero or negative. ");
   }
  }
  
  public void setsurfacearea(){
    surfacearea = 2*Math.PI*radius*radius + 2*Math.PI*radius*height;
  }

  public void setvolume(){
   volume = Math.PI * radius * radius * height;
  }

  public void getradius(){
   System.out.println("Radius :- "+ radius);
  }
 
  public void getheight(){
    System.out.println("Height :- "+ height);
  }
  
  public void display2(){
    System.out.println("Surface area :- "+ surfacearea);
    System.out.println("Volume :- "+ volume);
  }

}
public class CODING {
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String choice ;
  do { 
    Cylinder c1 = new Cylinder();
    System.out.println("Enter the radius of cylinder :- ");
    double r1 = sc.nextDouble();
    c1.setradius(r1);
    
    System.out.println("Enter the height of cylinder :- ");
    double h1 = sc.nextDouble();
    c1.setheight(h1);

    c1.setsurfacearea();
    c1.setvolume();
    
    c1.getradius();
    c1.getheight();
    c1.display2();

    System.out.println("Do you want to do it for annother cylinder :- (yes/no)");
    choice = sc.next();
  } while (choice.equalsIgnoreCase("yes"));
 System.out.println("Your program ends here .....");

}  
}*/

//Q3 Use a constructor and repeat (1) ?

//Ans 03 :- 

/*
import java.util.Scanner;
class Cylinder{
  private double radius;
  private double height;

  public Cylinder(double r, double h){
  radius = r;
  height = h;
  }

  public double getradius(){
   System.out.print("Radius :- ");
    return radius;
  }

  public double getheight(){
    System.out.print("Height :- ");
    return height;
  }
}
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 String choice ;
 double r1;
 double h1;
  do {
 System.out.println("Enter the radius of cylinder :- ");
 r1 = sc.nextDouble();
 if(r1<=0){
  System.out.println("Sorry radius can't be zero or negative :- ");
  break;
 }

 System.out.println("Enter the height of cylinder :- ");
 h1 = sc.nextDouble();
if(h1<=0){
  System.out.println("Sorry height can't be zero or negative :- ");
  break;
 }

Cylinder c1 = new Cylinder(r1, h1);
 
System.out.println(c1.getradius());
System.out.println(c1.getheight()); 

System.out.println("Do you want to do it for another Cylinde :- (Yes/no)");
choice = sc.next();
}while (choice.equalsIgnoreCase("yes"));
 
System.out.println("Your programs end here.... ");
}
}
*/

//Q4 Overload a constructor used to initialize a rectangle of length 4 and breadth 5 for using custom parameters 

//Ans 04:- 

/* 
class Rectangle{
  private int length;
  private int breadth;

  public Rectangle(){
   length = 4;
   breadth = 5;
  }

  public Rectangle(int l, int b){
   length = l;
   breadth = b; 
  }

  public void Display(){
    System.out.println("Length :- "+ length);
    System.out.println("Breadth :- "+ breadth);
  }

}
public class CODING {
public static void main(String[] args) {
 
 Rectangle r1 = new Rectangle();
 Rectangle r2 = new Rectangle(8, 9);
 
 r1.Display();
 r2.Display();

}
}*/

//Q5 Repeat (1) for a sphere ?

//Ans 05 :- 

/* 
import java.util.Scanner;
class sphere{

  private double radius;
  private double height;

  public void setradius(double r){
   if(r>0 ){
    this.radius = r;
   }
   else{
    System.out.println("ERROR :- radius can't be zero or negative. ");
   }  
  }
  
   public void setheight(double h){
   if(h>0){  
    this.height = h;
   }
   else{
     System.out.println("ERROR :- height can't be zero or negative. ");
   }
  }
  
  public void getradius(){
   System.out.println("Radius :- "+ radius);
  }
 
  public void getheight(){
    System.out.println("Height :- "+ height);
  }
}
public class CODING {
public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String choice ;
  do { 
    sphere c1 = new sphere();
    System.out.println("Enter the radius of sphere :- ");
    double r1 = sc.nextDouble();
    c1.setradius(r1);
    
    System.out.println("Enter the height of sphere :- ");
    double h1 = sc.nextDouble();
    c1.setheight(h1);
    
    c1.getradius();
    c1.getheight();

    System.out.println("Do you want to do it for annother sphere :- (yes/no)");
    choice = sc.next();
  } while (choice.equalsIgnoreCase("yes"));
 System.out.println("Your program ends here .....");

}  
}*/
