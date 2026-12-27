//Chapter 10 - Pratice set :-

//Q1 Create a class circle and use inheritance to create another class cylinder from it ?

//Ans 01:- 

/* 
import java.util.Scanner;
class Circle{
 
  double radius;
  Scanner sc = new Scanner(System.in);

  public void setradius(){
    System.out.print("Enter the radius :- ");
    radius = sc.nextDouble();
  }

  public double getradius(){
    System.out.print("Radius :- ");
    return radius;
  }
}
class Cylinder extends Circle{
  
  double height;
 
  public void setheight(){
    System.out.print("Enter the Height :- ");
    height = sc.nextDouble();
  }

  public double getheight(){
    System.out.print("Height :- ");
    return height;
  }
}
public class CODING {
public static void main(String[] args) {
  int choice;

  Scanner s = new Scanner(System.in);


  do{
  System.out.println("Enter 1 to put input for circle and 2 to put input for cylinder and 3 for Exit :- ");
  choice = s.nextInt();

  switch(choice) {
  case 1:
  System.out.println("Enter the data for circle :- ");
    Circle c1 = new Circle();
  c1.setradius();
  System.out.println(c1.getradius());
  break;

  case 2:
  System.out.println("Enter the data for Cylinder :- ");
  Cylinder c2 = new Cylinder();
  c2.setradius();
  c2.setheight();
  System.out.println(c2.getradius());
  System.out.println(c2.getheight());
  break; 
  
  case 3:
 System.out.println("Exit .... ");
 break;
 
 default:
 System.out.println("Invalid choice :- ");
}
}while(choice != 3);
}
}*/

//Q2 Create a class Rectangle and use inheritance to create another class cupoid . Try to keep it as close to realworld scenerio as possible ? 

//Ans 02 :- 

/* 
import java.util.Scanner;
class Rectangle{

  double length;
  double breadth;
 Scanner sc = new Scanner(System.in);

  public void setlength(double l){
   if(l>0){
    length = l;
   }
   else{
    System.out.println("Sorry! length can't be zero or negative integer ");
   }
  }
 
  public void setbreadth(double b){
  if(b>0){
    breadth = b;
   }
   else{
    System.out.println("Sorry! breadth can't be zero or negative integer ");
   }

  }

  public double getlength(){
    System.out.print("Length :- ");
    return length;
  }

  public double getbreadth(){
    System.out.print("breadth :- ");
    return breadth;
  }
}
class Cuboid extends Rectangle{

  double height;

  public void setheight(double h){
   if(h>0){
   height = h;
   } 
   else{
    System.out.println("Sorry height can't be negative or zero");
   } 
  }

  public double getheight(){
    System.out.print("Height :- ");
    return height; 
  }
}
public class CODING {
public static void main(String[] args) {
 
  Rectangle r1 = new Rectangle();
  Cuboid c1 = new Cuboid();
  int choice;
  double l1;
  double b1;
  double h1; 
  Scanner s = new Scanner(System.in);
 do{
  System.out.println("Enter 1 for input data for Rectangle and 2 for Input data forr Cuboid and 3 for Exit ");
  choice = s.nextInt();

  switch(choice){
  case 1:
  System.out.println("Data for rectangle :- ");
  System.out.print("Enter the length for rectangle :- ");
  l1 = s.nextDouble();
  System.out.print("Enter the breadth of rectangle :- ");
  b1 = s.nextDouble();
  if(l1 >b1){
  r1.setlength(l1);
  r1.setbreadth(b1);
}
  else if (b1>l1) {
    System.out.println("Length can't be smaller than breadth");
    break;
  }
 System.err.println("Display :- ");
  System.out.println(r1.getlength());
  System.out.println(r1.getbreadth());
  break;
  case 2:
  System.out.println("Data for cuboid :- ");
  System.out.print("Enter the length for cuboid :- ");
  l1 = s.nextDouble();
  System.out.print("Enter the breadth of cuboid :- ");
  b1 = s.nextDouble();
  if(l1 >b1){
  c1.setlength(l1);
  c1.setbreadth(b1);
}
  else if (b1>l1) {
    System.out.println("Length can't be smaller than breadth");
    break;
  }
  System.out.print("Enter the height of cuboid :- ");
  h1 = s.nextDouble();
  c1.setheight(h1);
  System.out.println("Display :- ");
  System.out.println(c1.getlength());
  System.out.println(c1.getbreadth());
  System.out.println(c1.getheight());
  break;
  case 3:
  System.out.println("Exit...."); 
  break;
  default:
  System.out.println("Invalid");
}
 }while(choice != 3);
}  
}*/

//Q3 Create methods for area and volume in (1) ?

//Ans 03:- 

/* 
import java.util.Scanner;
class Circle{
 
  double radius;
  double area;
  double volume;
  Scanner sc = new Scanner(System.in);

  public void setradius(){
    System.out.print("Enter the radius :- ");
    radius = sc.nextDouble();
  }

  public void setarea(){
    area = 2*Math.PI*radius;
  }

  public double getradius(){
    System.out.print("Radius :- ");
    return radius;
  }

  public double getarea(){
    System.out.println("Area :- ");
    return area;
  }
}
class Cylinder extends Circle{
  
  double height;
  double volume;
  public void setheight(){
    System.out.print("Enter the Height :- ");
    height = sc.nextDouble();
  }

 public void setvolume(){
  volume = Math.PI*radius*radius*height;
 }

 public void setsurfacearea(){
  area = 2*Math.PI*radius*radius*height+2*Math.PI*radius*height;
}

 public double getsurfacearea(){
  return area;
 }

 public double getvolume(){
  return volume;
 }

  public double getheight(){
    System.out.print("Height :- ");
    return height;
  }

}
public class CODING {
public static void main(String[] args) {
  int choice;

  Scanner s = new Scanner(System.in);


  do{
  System.out.println("Enter 1 to put input for circle and 2 to put input for cylinder and 3 for Exit :- ");
  choice = s.nextInt();

  switch(choice) {
  case 1:
  System.out.println("Enter the data for circle :- ");
    Circle c1 = new Circle();
  c1.setradius();
  c1.setarea();
  System.out.println(c1.getradius());
  System.out.println(c1.getarea());
  break;

  case 2:
  System.out.println("Enter the data for Cylinder :- ");
  Cylinder c2 = new Cylinder();
  c2.setradius();
  c2.setheight();
  c2.setsurfacearea();
  c2.setvolume();
  System.out.println(c2.getradius());
  System.out.println(c2.getheight());
  System.out.println(c2.getsurfacearea());
  System.out.println(c2.getvolume());
  break; 
  
  case 3:
 System.out.println("Exit .... ");
 break;
 
 default:
 System.out.println("Invalid choice :- ");
}
}while(choice != 3);
}
}*/

//Q4 Create methods for area & volume in (2) Also Create getter and setter ? 

//Ans 04:- 

/* 
import java.util.Scanner;
class Rectangle{

  double length;
  double breadth;
  double area;
 Scanner sc = new Scanner(System.in);

  public void setlength(double l){
   if(l>0){
    length = l;
   }
   else{
    System.out.println("Sorry! length can't be zero or negative integer ");
   }
  }
 
  public void setbreadth(double b){
  if(b>0){
    breadth = b;
   }
   else{
    System.out.println("Sorry! breadth can't be zero or negative integer ");
   }

  }

  public void setarea(){
    area = length*breadth;
  }

  public double getlength(){
    System.out.print("Length :- ");
    return length;
  }

  public double getbreadth(){
    System.out.print("breadth :- ");
    return breadth;
  }

  public double getarea(){
    System.out.print("Area :- ");
    return area;
  }
}
class Cuboid extends Rectangle{

  double height;
  double volume;
  public void setheight(double h){
   if(h>0){
   height = h;
   } 
   else{
    System.out.println("Sorry height can't be negative or zero");
   } 
  }

  public void setsurfacearea(){
    area = length*breadth+breadth*height+length*height;
  }

  public void setvolume(){
    volume = length*breadth*height;
  }
  
  public double getsurfacearea(){
    System.out.print("Area :- ");
    return area;
  }

  public double getvolume(){
    System.out.print("Volume :- ");
    return volume;
  }

  public double getheight(){
    System.out.print("Height :- ");
    return height; 
  }

}
public class CODING {
public static void main(String[] args) {
 
  Rectangle r1 = new Rectangle();
  Cuboid c1 = new Cuboid();
  int choice;
  double l1;
  double b1;
  double h1; 
  Scanner s = new Scanner(System.in);
 do{
  System.out.println("Enter 1 for input data for Rectangle and 2 for Input data forr Cuboid and 3 for Exit ");
  choice = s.nextInt();

  switch(choice){
  case 1:
  System.out.println("Data for rectangle :- ");
  System.out.print("Enter the length for rectangle :- ");
  l1 = s.nextDouble();
  System.out.print("Enter the breadth of rectangle :- ");
  b1 = s.nextDouble();
  if(l1 >b1){
  r1.setlength(l1);
  r1.setbreadth(b1);
}
  else if (b1>l1) {
    System.out.println("Length can't be smaller than breadth");
    break;
  }
  r1.setarea();
 System.err.println("Display :- ");
  System.out.println(r1.getlength());
  System.out.println(r1.getbreadth());
  System.out.println(r1.getarea());
  break;
  case 2:
  System.out.println("Data for cuboid :- ");
  System.out.print("Enter the length for cuboid :- ");
  l1 = s.nextDouble();
  System.out.print("Enter the breadth of cuboid :- ");
  b1 = s.nextDouble();
  if(l1 >b1){
  c1.setlength(l1);
  c1.setbreadth(b1);
}
  else if (b1>l1) {
    System.out.println("Length can't be smaller than breadth");
    break;
  }
  System.out.print("Enter the height of cuboid :- ");
  h1 = s.nextDouble();
  c1.setheight(h1);
  c1.setsurfacearea();
  c1.setvolume();
  System.out.println("Display :- ");
  System.out.println(c1.getlength());
  System.out.println(c1.getbreadth());
  System.out.println(c1.getheight());
  System.out.println(c1.getsurfacearea());
  System.out.println(c1.getvolume());
  break;
  case 3:
  System.out.println("Exit...."); 
  break;
  default:
  System.out.println("Invalid");
}
 }while(choice != 3);
}  
}*/

//Q5 What is the order of constructor execution for the following inheritance hierarchy : 
/*

    Base 
    
    Derived 1
    
    Derived 2 

    Derived obj = new Derived();
    which constructor(s) will be executed 8 in what order ?
    
*/ 

//Ans 05:- 

//The order of execution of constructors will be :- Base --> Derived1 --> Derived
