
   public class Student {
       String firstName;
       String lastName;
       int registration;
       int grade;
       int year;
       
       public void printFullName(){
    	      System.out.println(firstName + " " + lastName);
    	   }

    	   public boolean isApproved(){
    	       if (grade >= 60) {
    	    	   return true;
    	       }
    	   }

    	   public int changeYearIfApproved(){
    	       //TODO implement: the student should advance to the next year if he/she grade is >= 60
    	       // Make year = year + 1, and print "Congragulations" if the student has been approved
    	       return 0;
    	   }
       
   }
