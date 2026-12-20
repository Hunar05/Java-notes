//Chapter 08 Introduction to oops 

// Object oriented programming tries to map code instruction with real world making the code short and easier to understand 

//Q What is donbject oriented programming ?

//Ans:- Solving a problem by creating object is one of the most popular approaches in programming this is called object oriented programming.

//Q What is DRY ?

//DRY  stand for - Do not repeat yourself ------> focuses on code reusability 

//Class :- A class is a blue print for creating objects.
/*
 class ---> object Instantiation ---> object  
*/

//Object :- An object is an instantation of a class when a class is defined a template(info) is defined. memory is allocated only after object instantiation 

//Q How to model a problem in oops?
/*
We identify the following :-

Noun ---> class ---> Employee
Adjective ----> Attributr -----> name,age,salary 
verb ----> methods ----> getsalary(),increment()
*/

//OOP Terminology :- 
/*
 (1)Abstraction ---> Hiding internal details[show only essential info!]
 
 (2)Encapsulation ---> The act of putting various components together (in a capsule)

 In java encapsulation simply means that the sensitive data can be hidden from the users 

 (3)Inheritance ---> The act of deriving new things from existing things 

 (4)polymorphism ---> one entity many forms 
*/

//Writing a custom class:- 
/*
 We can write a custom class as follows:

 public class Employee{
 int id;  ----> Attribute 1
 string name; ----> Attribute 2 
 }

 Any real world object = Properties + Behaviour 
 object in oops = Attribute + methods
*/

//A class with methods :- 
/*
 We can add methods to our class Employee as follows:
 
 Public class Employee{
 public int id;
 public string name;
 
 Public int get salary(){
  //code
 }
 Public void get Details(){
 //code
 } 
 };
*/

//Ex:- 
/*class Employee{
  int ID;
  int salary;
  String Name;
  public void printdetails(){
    System.out.println("My id is "+ ID);
    System.out.println("My name is "+ Name);
  } 
  public int salary(){
    return salary; 
  }
}

public class CODING {
public static void main(String[] args) {
 System.out.println("This is our custom class :- ");   
 Employee Hunar = new Employee();
 Employee Lee = new Employee();

 //Setting Atttributes for Hunar :-
 Hunar.ID = 25;
 Hunar.Name = "HUNAR VERMA";
 Hunar.salary = 25;
 
 //Setting Attributes for Lee :- 
 Lee.ID = 26;
 Lee.Name = "LEEKHIT CHANDRAKAR ";
 Lee.salary = 25;
 
 //Printing the Attributes :- 
 Hunar.printdetails();
 Lee.printdetails();
 int salary1 = Hunar.salary();
 int salary2 = Lee.salary();
 System.out.println(salary1);
 System.out.println(salary2);
 System.out.println(Hunar.ID);
 System.out.println(Lee.ID);
}  
}*/
