package workshop16;


/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question4
{
   public static void main(String[] args){
       String name= "nIKISHA mAHARJAN";
      
       
       String trimmedName= name.trim();
       String[] words= trimmedName.split("\\s");
       
       StringBuilder sb= new StringBuilder();
       
        for(int i=0; i<words.length; i++){
           String first= words[i].substring(0,1).toUpperCase();
           String rest= words[i].substring(1).toLowerCase();
           sb.append(first).append(rest).append(" ");
           }
           
           System.out.println(sb.toString().trim());
           
   }
}