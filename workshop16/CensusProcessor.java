package workshop16;


/**
 * Write a description of class CensusProcessor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CensusProcessor
{
     
        
          public static Student[] parseCSV(String[] csvData)
         {
            Student[] Students = new Student[csvData.length - 1];
             int index =0;
             for(int i=1; i<csvData.length; i++){
               String[] trimmed = csvData[i].split(",");

               String name = trimmed[0].trim();
               int age = Integer.parseInt(trimmed[1].trim());
               String school = trimmed[2].trim();
               int grade = Integer.parseInt(trimmed[3].trim());
               String citizenship = trimmed[4].trim();
               String phone = trimmed[5].trim();

               Students[index] = new Student(name, age, school, grade, citizenship, phone);
                 index++;
             }
             
             return Students;
             
             
             }
        
         public static boolean isValidCitizenship(String cit)
           {
                  boolean flag = true; 
                  
                 if(cit.length() == 10 && cit.charAt(2) == '-')
                 {
                  for(int i = 0; i< cit.length(); i++)
                  {
                      if(i==2)
                      {
                          break;
                      }
                      else
                      {
                         if(!Character.isDigit(cit.charAt(i)))
                         {
                             flag = false;
                         }
                      }
                  }
                 }
                 
                 else
                 {
                     flag = false;
                 }
                 
                 return flag;
             }
             
            public Student[] findBySchool(Student[] students, String school)
            
            {
                int count = 0;
                for(int i = 0; i < students.length; i++)
                {
                   if( students[i].getSchool().equalsIgnoreCase(school))
                   {
                    count++;   
                   }
                }
                
                Student[] result = new Student[count];
                int index = 0;
                for(int i = 0; i < students.length; i++)
                {
                    if(students[i].getSchool().equalsIgnoreCase(school))
                    {
                        result[index++]=students[i];
                    }
                }
                return result;
            }
            
            public int countByGrade(Student[] students, int grade)
            {
                int count = 0;
                for(int i = 0; i < students.length; i++)
                {
                    if(students[i].getGrade() == grade)
                    {
                        count++;
                    }
                }
                
                return count;
            }
            
            
            public static double averageAge(Student[] students)
            {
                int sum = 0;
                for(int i = 0; i < students.length; i++)
                {
                    sum = sum + students[i].getAge();
                    
                }
                
                double average = sum / students.length ;
                return average;
            }
            
            public static Student findLongestName(Student[] students)
            {
                
                Student longest = students[0];
                for (int i = 0; i < students.length; i++)
                {
                    if(students[i].getName().length()>longest.getName().length())
                    {
                        longest = students[i];
                    }
                }
                return longest;
            }
            
            public static String generateCensusReport(Student[] students)
            {
               StringBuilder sb= new StringBuilder();
               int valid = 0;
               int invalid =0;
               
               sb.append("=====Nepal Student Census Report=====\n");
               for(int i= 0; i < students.length;i++)
               {
                  if(isValidCitizenship(students[i].getCitizenship()))
                  {
                      valid++;
                  }
                  else
                  {
                      invalid++;
                  }
               }
               sb.append(String.format("Total students: %d | Valid records: %d | Invalid: %d\n\n", students.length, valid, invalid));
               sb.append("-Student List -\n");
               
               
               for(int i =0; i< students.length; i++)
               {
                   String status = isValidCitizenship(students[i].getCitizenship())? "Valid" : "Invalid";
                   sb.append(students[i].getNameInitials() + "\t" + students[i].getName() + "\t" + students[i].getAge() + "\t" + students[i].getGrade() + "\t" + status + "\n");
               }
               
               sb.append("\n =======Statistics=======\n");
               sb.append("Average age:"+ averageAge(students)+ "\n");
               sb.append("Longest Name: " + findLongestName(students).getName() + "\n");
               
               return sb.toString();
            }
            
            
             
      }
