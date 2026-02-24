package workshop16;


/**
 * Write a description of class Question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question2
{
   public static void main(String[] args){
     String s1="Nikisha Maharjan";
     String trimmedString= s1.trim();
     System.out.println("The trimmed string is:" + trimmedString);
     
     String subfirstTenChar=trimmedString.substring(0,10);
     System.out.println("First 10 characters:" + subfirstTenChar);
     
     String[] splitArray= s1.split(" ");
     
      for(String x : splitArray){
         System.out.println(x);
      }
     
   }
}