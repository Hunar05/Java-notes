//Chapter 9 :- Access Modifers and constructor

//Access modifers :- Specifier where a property/method is accessible There are four type of access modifiers in java.
/*
 (1) private 
 (2) Default 
 (3) protected
 (4) public  
 */

//Getters and setters :- 

//Getter ----> Returns the value [accessors]
//Setters ----> set/update the value [mutators]
/*
 Example :-
 
 Public class Employee {
 priate int id;
 private string name;

 public sting getname(){
 return name;
 }

 public void set name(){
 this.name = "Your-name"; 
 }

 public void setname(string n){
 this.name = n;
 }

 }
 */

 //Quick quize :- use these getter and setters from the main metthod.
/* 
 class Employee{
  private int id;
  private String Name;
  
  public int getid(){
  return id;
  }

  public void setid(int  i){
    this.id = i;
  }

  public String getName(){
  return Name;
  }

  public void setName(String n){
    this.Name = n; 
  }
}

public class CODING {
public static void main(String[] args) {
    Employee Hunar = new Employee();
   // Hunar.id = 525; ---> Throws an error due to private access modifier 
   // Hunar.Name = "Hunar verma"; ---> Throws an error due to private access modifier 
   Hunar.setid(525);
   System.out.println(Hunar.getid());
   Hunar.setName("Hunar verma");
   System.out.println(Hunar.getName());
  }  
}
*/

//Quick quize :- 
/* 
import java.util.Scanner;
 class Circle {
private float radius;
private double area;
private double perimeter; 

public float getradius(){
  return radius;
}
public void setradius(float n ){
if(n >0){
this.radius = n;
}
else{
  System.out.println("Radius can't be negative or zero");
}

}
public double getarea(){
   area = radius*Math.PI*2;
   return area ;
  }
public double getperimeters(){
  perimeter = Math.PI*radius;
  return perimeter;
}
}
public class CODING {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 String choice ;
 do {
  Circle c1 = new Circle();
  System.out.println("Enter the radius of circle :- ");
  float inputradius = sc.nextFloat();
  c1.setradius(inputradius);
  System.out.println(c1.getradius());
  System.out.println("Area :- " +c1.getarea());
  System.out.println( "Perimeter :- " + c1.getperimeters()); 
 
  System.out.println("Do you want to calculate for another circle :- (yes/No)");
  choice = sc.next(); 
 } while (choice.equalsIgnoreCase("yes"));
 System.out.println("Programs end here .... ");
} 
}*/

//Exercise 02 solution by code with Harry :- 
/* 
import java.util.Random;
import java.util.Scanner; 
public class CODING {
public static void main(String[] args) {
 
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter 0 for rock, 1 for paper,2 for sissor ");
  int userinput = sc.nextInt();

  Random random = new Random();
  int computerinput = random.nextInt(1,3);
 
  if(userinput == computerinput){
    System.out.println("Draw");
  }
  else if (userinput == 0 && computerinput ==2 || userinput == 1 && computerinput == 0 || userinput == 2 && computerinput == 1 ){
    System.out.println("You won!");
  }
  else{
    System.out.println("Computer won!");
  }
}
}*/

/*Constructors in java  :-  A member function used to initialize an object while creating it.

Employee harry = new Employee();
harry setname("Harry bhai");

In order to write our own constructor. we define a method with same name same as class name.

public Employee(){
name = "Your name";
}
*/

// EX:- 
/* 
class Employee{
  private int id;
  private String name;

  public Employee(){
   id = 45;
   name = "Hunar verma";
  }
  public int getid(){
   return id; 
  }
 public String getname(){
  return name;
 }
}

public class CODING {
public static void main(String[] args) {
 Employee Hunar = new Employee();
 System.out.println(Hunar.getid());
 System.out.println(Hunar.getname());   
}  
}*/

//Constructor over loading in java :- 
/*
 Constructor can be overloaded just like other methods in java. we can overload the employee constructor like below 
 
 public Employee (string n){
 name n ;
 }

 Note :- (1) Constructor can take parameters without being overloaded 

 (2)There can be more than two overloaded constructors 
 */

 //EX:- 
/* 
 class Employee{
  private int id;
  private String name;

  public Employee(){
   id = 45;
   name = "Hunar verma";
  }
  
  public Employee(int i, String myname){
   id = i;
   name = myname;
  }

  public Employee(int n){
   id = n;
   name = "Leekhit chandrakar";
  }

 public Employee(String naam){
   id = 10;
   name = naam;
  }

  public int getid(){
   return id; 
  }
 public String getname(){
  return name;
 }
}

public class CODING {
public static void main(String[] args) {
 Employee Hunar = new Employee();
 Employee Harry = new Employee(18,"Harry");
 Employee lee = new Employee(7);
 Employee om = new Employee("Om Chandrakar");
 System.out.println(Hunar.getid());
 System.out.println(Hunar.getname());   
 System.out.println(Harry.getid());
 System.out.println(Harry.getname());
 System.out.println(lee.getid());
 System.out.println(lee.getname());
 System.out.println(om.getid());
 System.out.println(om.getname());
}  
}*/

//Exercise 3 :- 
/*import java.util.Random;
import java.util.Scanner;
class Game{
  private int n ;
  private int input;
  private int guess= 0;

  public Game(){
  Random random = new Random();
  n = random.nextInt(1,10); 
  }

  public void takeuserinput(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number you want to guess :- ");
    input = sc.nextInt();
  }
 
  public boolean  iscorrectnumber(){
    guess ++;

    if(n == input){
      return true;
    }
    else{
      return false;
    }
  }
  public int getinput(){
    System.out.print("The number entered by you :- ");
    return input;
  }
  public int noofguesses(){
   System.out.print("Chances used by you :- ");  
    return guess;
  }
  public int getrandom(){
    System.out.print("The number entered by Computer :- ");
    return n;
  }
  public void hint(){
  if(input > n ){
    System.out.println("The number entered by you is greater than the answer");
  }
  else if(input < n){
System.out.println("The number entered by you is smaller than the answer");
  }
  }
}
public class CODING {
public static void main(String[] args) {
    Game G1 = new Game();
    boolean b1;
    do {
    G1.takeuserinput();  
    b1 = G1.iscorrectnumber();
    G1.hint();
    } while (b1 == false);
   System.out.println(G1.getinput());
   System.out.println(G1.getrandom());  
   System.out.println(G1.noofguesses());
  }  
}*/

//Quick quiz :- Overload the employee constructor to initialize the salary to rs 10,000
/* 
class Employee {
 
 private int salary;
 
 public Employee(){
  salary = 10000;
 }
 
 public Employee(int s){
 salary = s;
 }

 public void display (){
  System.out.println("Salary :- "+ salary);
 }
}
public class CODING {
public static void main(String[] args) {
 
  Employee e1 = new Employee();
  Employee e2 = new Employee(200000);

  e1.display();
  e2.display();
}
}*/
