package workshop16;
import java.util.Scanner;


/**
 * Write a description of class Question6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question6
{
  public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s1 = sc.nextLine();
        
        StringBuilder sb= new StringBuilder();
        
        for (int i =s1.length()  - 1; i >= 0; i--) 
        {
            sb.append(s1).charAt(i);
           
        }
        System.out.println(sb);
        
        if(s1.equals(sb))
        {
            System.out.println("The word is palidrome");
        }
        else{
            System.out.println("The word is not palidrome");
        }

        
        
        
        
        
        
        
        
        
        
        
        /*
        System.out.println("Reversed string: " + reversed);

        // Checking for palindrome
        if (original.equals(reversed)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
        */
  }
}