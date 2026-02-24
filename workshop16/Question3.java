package workshop16;


/**
 * Write a description of class Question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question3
{
    public static void main(String[] args){
       String s1= "Nikisha Maharjan";
       
       int index = s1.indexOf("h");
       
       System.out.println("The index of given character is:" + index);
       
       char characterAtIndex = s1.charAt(8);
       System.out.println("The character at index is: "+ characterAtIndex);
       
       System.out.println(s1.contains("Maharjan"));
       
    }
}