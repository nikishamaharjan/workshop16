package workshop16;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;

    // Constructor
      public Student(String name, int age, String school, int grade, String citizenship, String phone) {
        this.name = name;
        this.age = age;
        this.school = school;
        this.grade = grade;
        this.citizenship = citizenship;
        this.phone = phone;
     }

    // Getters
      public String getName() {
        return this.name; 
     }
    
      public int getAge() { 
        return this.age;
     }
    
      public String getSchool() {
        return this.school;
     }
    
      public int getGrade() {
        return this.grade;
     }
    
      public String getCitizenship() { 
        return this.citizenship;
     }
    
      public String getPhone() {
        return this.phone; 
     }

    // Get initials
      public String getNameInitials() {
        String var = this.name.trim();  
        String[] s1 = var.split("\\s+");
        
        StringBuilder initials= new StringBuilder();
        
        
          for (int i=0; i < s1.length; i++) {
           String first =s1[i].substring(0,1).toUpperCase();
           initials.append(first).append(".");
         }
        
        return initials.toString();
     }

    // toString formatting
     @Override
      public String toString() {
        return (this.name + "|" + this.age + "| Grade" + this.grade + "|" + this.school);
     }

}