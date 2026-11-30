//Chapter03 pratice set :- 

//Q1 Write a java program to convert a string to lowercase

//Ans 01 :- 

/*public class CODING {
public static void main(String[] args) {
    String name = "JACK PARKER";
    System.out.println(name.toLowerCase()); 
} 
}*/

//Q2 Write a java program to replace space with underscore 

//Ans 02:- 

/*public class CODING {
public static void main(String[] args) {
  String name = "      Hunar      ";
  System.out.println(name.replace(" ","_"));
}
}*/

//Q3 Write a java program to fill in a letter template which look like below : 

//letter = "Dear <|name|> , Thanks a lot"

//replce <|name|> with a string (some name)

//Ans 03:- 

/*public class CODING {
public static void main(String[] args) {
    String letter = " Dear <|name|>, Thanks a lot";
    System.out.println(letter.replace("name","Hunar"));
}  
}*/

//Q4 Write a java program to detect double and triple spaces in a string ?

//Ans 04:- 

/*public class CODING {
public static void main(String[] args) {
    String sentence = "My  name   is  Hunar   verma";
    System.out.println(sentence.indexOf("  "));
    System.out.println(sentence.indexOf("   "));
}  
}*/

//Q5 Write a java program to format the following letter using escape sequence characters :-

// letter = "Dear Harry , This java course is nice. Thanks "

//Ans 05:- 

/*public class CODING {
public static void main(String[] args) {
  String letter = "Dear  Harry,\n\tThis java Course is nice.\nThanks";
  System.out.println(letter);
}  
}*/

