//Chapter 10 - Inheritance :- 

/*
 Inheritance is used to borrow properties and methods from an existing class
 
 phone ---> smartphone

 superclass ---> subclass [subclass extends superclass]
 */

 //Declaring inheritance in java :- Inheritance in java is declared using extends keyword.
 /*
  superclass ---> subclass ==>[Subclass extends the superclass]
  
 more example :- 
 (1)vechicle ---> car
 (2)Animal ---> dog 
 (3)Animal ---> cat
 (4)Vehical ---> truck 
 
 When a class inherits from a superclass, it inherits parts of superclass methods and fields java doesn't support multiple inheritance ie two classes cannot be superclasses for a subclass 

 code Example :- 
 Inheritance in java is declared using extend keyword 

 public class Dog extend Animal{ --> Inheritance Dog from Animal class
 //code
 }
*/

//Ex:- 
/* 
class Employee{
  public int id;
  public  String name;

  public void setid(int i){
  id = i;
  }
  
  public void setname(String n){
    name = n;
  }

  public int getid(){
    return id;
  }

  public String getname(){
    return name;
  }
}
class Salary extends Employee{
  int salary;

  public void setsalary(int s){
    salary = s;
  }

  public int getsalary(){
    return salary;
  }
}
public class CODING {
public static void main(String[] args) {
 
  Employee e1 = new Employee();
  e1.setid(45);
 System.out.println(e1.getid());
  e1.setname("Lee");
  System.out.println(e1.getname());
 
  Salary s1 = new Salary();
   s1.setid(50);
 System.out.println(s1.getid());
  s1.setname("Hunar");
  System.out.println(s1.getname());
  s1.setsalary(45000);
  System.out.println(s1.getsalary());
} 
}
*/

//Quick quiz :- Create a class Animal and derive another class Dog from it .
/*class Animal {
  String name;
  String sound;
  public void  setname(String n ){
    this.name = n;
  }

  public void setsound(String s){
    this.sound = s;
  }

  public void display(){
    System.out.println("NAME :- "+ name);
    System.out.println("SOUND :- "+ sound);
  }

  public String getname(){
  return name;
  }

  public String getsound(){
    return sound;
  }
}
class dog extends Animal {

}
public class CODING {
public static void main(String[] args) {
 
  Animal a1 = new Animal();
  a1.setname("Tiger");
  a1.setsound("Roar");
  System.out.println(a1.getname());
  System.out.println(a1.getsound());  
  
  dog d1 = new dog();
  d1.setname("DOG");
  d1.setsound("Bark");
  System.out.println(d1.getname());
  System.out.println(d1.getsound());
}
}*/

//Constructors in inheritance :-
/*
  When a derived class is executed from the base class, the constructors of the base class  is executed first followed by the constructors of the derived class.

  For the following Inheritance hierarchy, the constructor are executed in the order (1)-->(2)-->(3)

  c1 --> parent                       
   |                                      //Constructor executed in top to bottom order 
  c2 --> child                                   
   |
  c3 --> Grand child             
 */

//Constructor during Constructor overloading :-
/* 
When there are multiple constructor in the parent class, the constructor without any parameters is called from the child class. 

If we want to call the constructor with parameters from the parent class, we can use super keyword

super(a,b); ---> Calls the constructor from the parent class which takes 2 variable.
*/
 
//Ex:- 
/* 
class parent{

  public parent(){
    System.out.println("I am parent constructor");
  }

  public parent(int x){
    System.out.println("I am overloaded constructor with value x :- "+ x);
  }
}
class child extends  parent{
 
  public child(){
    System.out.println("I am child constructor ");
  }

  public child(int x,int y){
    super(x);
    System.out.println("I am deriverd overloaded child class with value y :- "+y);
  }
}

class grandchild extends child{
 
  public grandchild(){
    System.out.println("I am grand child constructor ");
  }

  public grandchild(int x , int y, int z){
    super(x, y);
    System.out.println("I am derived overloaded grand child with value z :-  "+z);
  }
} 
public class CODING {
public static void main(String[] args) {
   // parent p1 = new parent();
   // parent p2 = new parent(5);
   // child c1 = new child();
   // child c2 = new child(5, 10);
   // grandchild gc1 = new grandchild();
   // grandchild gc2 = new grandchild(5, 10, 15);
  }
}*/

//This keyword :- This is a way for us to reference an object of the class which is being created/referenced 
/*
 this.area = 2 --> This is a reference to current object 
 */

//Super keyword :- A reference variable used to refer immediate parent class object 
/*
(1) Can be used to refer immediate parent class instance variable 

(2) Can be used to invoke parent class methods

(3) can be used to invoke parent class Constructors 
 */

//Ex:-
/* 
class  Deepak {
 int x;

  public Deepak(int a){
    System.out.println("deepak yadav"+a);
  }

  public void setx(int x){
   this.x = x;
  }

  public int getx(){
    return x;
  }
}
class Hunar extends Deepak {
 public Hunar(int c){
  super(c);
  System.out.println("Hunar verma"+c);
 }
}
public class CODING {
public static void main(String[] args) {
 
  //Deepak d1 = new Deepak();
  Hunar H1 = new Hunar(5);
  H1.setx(5);
  System.out.println(H1.getx());
}
}*/

// Method overriding :- If the child class implements the same method presents in the parent class again, it is know as metohd overriding ---> Redefining method of superclass!(in sub class)

//When an object of subclass is created and the override method is called, the method which has been implemented in the subclass is called and its code is executed 

//Ex:- 
/*class A{

  public void method1(){
    System.out.println("This is method 1");
  }

  public void method2(){
    System.out.println("This is method 2 from class A");
  }  
}
class B extends A{
 
  @Override
  public void method2(){
    System.out.println("This is method 2 from Class B");
  }
}
public class CODING {
public static void main(String[] args) {
    A a1 = new A();
    a1.method1();
    a1.method2();
    B b1 = new B();
    b1.method1();
    b1.method2();
}
}*/

//Dynamic method dispatch :- 
/*
 Consider the following inheritance hierarchy 
 
 SUPER ----> method 1
       ----> method 2 (1)

  SUB -----> method 2 (override) (2)     
      -----> method 3



  Scenario 1 ---> Super obj = new sub() --> Allowed
                  obj.method 2() --> (2) is called (method of object)
                  obj.method 3() --> Not Allowed
                  
                  
  Scenario 2 ---> sub obj = new super() --> Not Allowed                
  
  This is known as Dynamic method dispatch and is used to achive run time polymorphism in java
*/

//EX:- 
/* 
class phone{

  public void time(){
    System.out.println("10:00 Am");
  }

  public void ring(){
    System.out.println("Ringing ....");
  }
}
class smartphone extends phone{

  public void ring(){
    System.out.println("Ringing smartphone ....");
  }

  public void music(){
    System.out.println("playing music ....");
  }
}
public class CODING {
public static void main(String[] args) {
  
// smartphone obj = new phone(); ---> Not Allowed 
  phone obj = new smartphone();
  obj.time();
  obj.ring();
  //obj.music(); --->  Not Allowed

}
}*/
