import java.util.HashMap;

public class Courses 
{
	String courseName;
    String professorName;
    int year;
    HashMap<String, Student> enrolledStudents = new HashMap<>();
	
    public Courses() 
    {
    	enrolledStudents.put( "01", new Student("Cinthia", "González Arieta", 57392, 75, 3) );
    	enrolledStudents.put( "02", new Student( "Irma", "Robledo Jurado", 68493, 80, 1 ) );
    	enrolledStudents.put( "03", new Student( "Ángel Gael", "Martínez Martínez", 64497, 95, 2 ) );
    	enrolledStudents.put( "04", new Student( "Xavier", "Coss Mora", 90701, 85, 1 ) );
    	enrolledStudents.put( "05", new Student( "Karen Nayeli", "Córdova Mariscal", 79803, 90, 5 ) );
    }
    
    /* Mi metodo fallido
	  public void enroll(Student studentId) {
	    	Student student = enrolledStudents.get(studentId);
	    	enrolledStudents.put(courseName, student);
	    System.out.println(student);
		   } // enroll */
		    public void enroll(Student student) {
		        String key = String.valueOf(student.registration);  // use registration as ID
		        enrolledStudents.put(key, student);
		    }

		    /* mi metodo fallido
		    public void unEnroll(Student studentId) {
			   Student student = enrolledStudents.get(studentId);
			   enrolledStudents.remove(courseName, student);
			   //TODO remove this student from the collection
		       // Hint: check if that really is this student
		   } // unenroll */
		    
		    public void unEnroll(Student student) {
		        String key = String.valueOf(student.registration);

		        // Only remove if it is the exact same student
		        if (enrolledStudents.containsKey(key)) {
		            Student stored = enrolledStudents.get(key);
		            if (stored.equals(student)) {
		                enrolledStudents.remove(key);
		            }
		        }
		    }
		   
		   	public int countStudents() {
			   return enrolledStudents.size();
		   } // coutn students
		   
		   public int bestGrade() {
		      int best = 0;
		       for (Student student: enrolledStudents.values()) {
		    	  if (student.grade > best) {
		    	  best = student.grade; 
		    	   }// if grade > best, best = grade
		      } // pseudo foreach
		       return best;
		      // return best;
		   } // best grade
		   
		   // overload
		   public void enroll(Student[] students) {
			    if (students == null) return;

			    for (Student student : students) {
			        if (student != null) {
			            String key = String.valueOf(student.registration);
			            enrolledStudents.put(key, student);  
			        }
			    }
			}

		   // Average grade
		   public double average() {
			   int total = 0;
			   double average = 0;
			   for (Student student : enrolledStudents.values()) {
				   total += student.grade;
				   average = total / enrolledStudents.size();
			   }
			   return average;
		   } // average
		   
		   // to know if there a studente is above average
		   public void aboveAverage() {
			   int total = 0;
			   double average = 0;
			   for (Student student : enrolledStudents.values()) {
				   total += student.grade;
				   average = total / enrolledStudents.size();
			   }
			   
			   for  (Student student : enrolledStudents.values()) {
				   if (student.grade > average) {
					   System.out.println(student.firstName + " " + student.lastName + ": ABOVE average (" + student.grade + ")");
				   }
				   else if (student.grade == average) {
					   System.out.println(student.firstName + " " + student.lastName + ": EXACTLY average (" + student.grade + ")");
				   }
				   else {
					   System.out.println(student.firstName + " " + student.lastName + ": BELOW average (" + student.grade + ")");
				   } // else
			   }
		   }// above average
		   
		   
} // class Courses
