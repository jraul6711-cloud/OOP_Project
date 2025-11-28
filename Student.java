
   public class Student {
	   
       String firstName;
       String lastName;
       int registration;
       int grade;
       int year;
       
       public void printFullName(){
    	      System.out.println(firstName + " " + lastName);
    	   }

    	   public boolean isApproved() {
    	       if (grade >= 60) {
    	    	   return true;
    	       }
			   return false;
    	   }

    	   public int changeYearIfApproved() {
    		   if (isApproved() == true) {
    			   year += 1;
    			   System.out.println("Congratulations");
    	   } // ifApproved
    		   return year;
    	   } // ChangeYear
    	   
    	   // Bob el constructor
    	   
    	   public Student (String firstName, String lastName, int registration, int grade, int year) {
    		   this.firstName = firstName.toUpperCase();
    		   this.lastName = lastName.toUpperCase();
    		   this.registration = registration;
    		   this.grade = grade;
    		   this.year = year;
    	   } // primer constructor
    	   
    	   public Student (String firstName, String lastName, int registration) {
    		   this (firstName, lastName, registration, 9, 2);
    	   } // segundo constructor
    	   
    	   public Student (String firstName, String lastName) {
    		   this (firstName, lastName, 20024);
    	   } // segundo constructor
   
   }// Class Student
