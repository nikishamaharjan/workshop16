package workshop16;
import java.util.Scanner;


/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question5
{
    public static void main(String[] args){
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter a string value");
        String initialString= scan.nextLine();
        
       
        StringBuilder sb= new StringBuilder();
        char m= '7';
        char n= '!';
        
        sb.append(initialString).append("World").append(m).append(n);
        
        System.out.println(sb);
        
        
        
        
        
        
    }
}