//Exercise 04 :- 
/*
You have to implement a Library using java class Library.
Method : issueBook, returnBook, showAvilableBooks 
Properties : Array to store the avilable books,
Array to store the issued books 
*/

/* 
import java.util.Scanner;
class Library{
  int n;
  String [] lib ;
   
  Scanner sc = new Scanner(System.in); 

   public void data(){
    System.out.print("Enter the storage of library :- ");
    n = sc.nextInt();
    sc.nextLine();
    lib = new String[n];
  }

  public void setstore(){
    System.out.print("Enter the book you want to store to the library : - ");
    for (int i = 0 ; i < lib.length  ; i++){
        System.out.format("Book %d:- ",i);
        lib[i] = sc.nextLine();
    }
  }

  

}
class Customer extends Library{

public void showavailablebook(){
  System.out.println("The Books avaliable here are :- ");
  for (int i = 0; i < lib.length ; i++) {
      System.out.println(lib[i]);
  }
  }

  public void issuebook(){
    System.out.println("Enter the book which you wanted to issue:- ");
    String booktoissue;
    booktoissue = sc.nextLine();
    boolean found = false;
    
    for (int i = 0; i < lib.length; i++) {
        if(lib[i] != null && lib[i].equalsIgnoreCase(booktoissue)){
        System.out.println("Book issued succesfully"+ booktoissue);
        lib[i] = null;
        found = true;
        break;
        }
    }
    if(!found){
      System.out.println("Sorry, the book is not available.");
    }
  }

  public void returnbook(){
    System.out.println("Enter the book you wanted to return :- ");
    String returnbook;
    returnbook = sc.nextLine();
    boolean returned = false;

    for(int i = 0; i < lib.length;i++){
      if(lib[i] == null){
        lib[i] = returnbook;
        System.out.println("Book returned succesfully :- " + returnbook);
        returned = true;
        break;
      }
    }
      if(!returned){
        System.out.println("Library is fully can not returned book at this moment ....");
      }

  }
}
public class CODING {
public static void main(String[] args) {
  Scanner s = new Scanner(System.in);
  Customer c1 = new Customer();
  c1.data();
  c1.setstore();

  int choice;
  System.out.println("Welcome to our library :- ");
  do{
    System.out.println("~ Library menu ~");
    System.out.println("Enter 1 to show avaliable book ");
    System.out.println("Enter 2 to issue book you want  ");
    System.out.println("Enter 3 to return book");
    System.out.println("Enter 4 to Exit");
    System.out.print("Enter the number between 1-4 ");
    choice = s.nextInt();
    switch (choice) {
      case 1:
        c1.showavailablebook();
        break;
      case 2:
        c1.issuebook();
      System.out.println("Library after issuing book :-");
     c1.showavailablebook();
     break;
      case 3:
     c1.returnbook();
     System.out.println("Library after returning the book :- ");
     c1.showavailablebook();
      break;
      case 4:
      System.out.println("Exiting the library thankyou for your  inputs ");
      break;    }
  }while(choice != 4);
}  
}*/

//Exercise 04 solution by code with harry :- 

/* 
class Library{

  String[] books;
  int No_of_books;
  Library(){
    this.books = new String[100];
    this.No_of_books = 0;
  }

  void addbook(String book){
    this.books[No_of_books] = book;
    No_of_books++;
    System.out.println(book + "has been added");
  }

  void showAvailablebook(){
    System.out.println("Available Books are: ");
    for(String book : this.books){
      if(book == null){
        continue;
      }
      System.out.println("*"+book);
    }
  }

 void issuebook(String book){
  for(int i = 0;i<this.books.length;i++){
   if(this.books[i].equals(book)){
    System.out.println("The book has been issued !");
    this.books[i] = null;
    return;
   }
  }
  System.out.println("This book does not exist");
 }

 void returnbook (String book){
  addbook(book);
 }
}
public class CODING {
public static void main(String[] args) {
 
  Library cenLibrary = new Library();

  cenLibrary.addbook("Think and grow Rich");
  cenLibrary.addbook("Algorithms");
  cenLibrary.addbook("C++");
  cenLibrary.showAvailablebook();

  cenLibrary.issuebook("C++");
  cenLibrary.showAvailablebook();
  cenLibrary.returnbook("C++");
  cenLibrary.showAvailablebook();
}
}*/
