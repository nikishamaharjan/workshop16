package workshop16;
import java.util.Scanner;


/**
 * Write a description of class Question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question1
{
    public static void main (String[] args){
      Scanner scan = new Scanner(System.in);
      System.out.println("Enter a string value");
      String value1 = scan.nextLine();
      
      System.out.println("Enter another string value");
      String value2 = scan.nextLine();
      
      
      String combinedString= value1.concat(value2);
      
      System.out.println("The concatenation of the two strings is: " + combinedString);
      
      System.out.println("Enter another String value");
      String value3 = scan.nextLine();
      
      if(combinedString.equals(value3)){
          System.out.println("They are equal");
          
      }
      
      else{
          System.out.println("They are not equal");
      }
    
    
    }
    
}