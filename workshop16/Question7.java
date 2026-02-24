package workshop16;


/**
 * Write a description of class Question7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question7
{
     public static void main(String[] args){
      
      String str="9876543245";
      boolean s= isValidPhone(str);
      System.out.println(s);
    }
    
    public static boolean isValidPhone(String phone){
        boolean s= phone.matches("9[78]\\d{8}");
        return s;
    }
    
    
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
   
}

