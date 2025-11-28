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
    
	  public void enroll(Student studentId) {
	    	Student student = enrolledStudents.get(studentId);
	    	enrolledStudents.put(courseName, student);
	    System.out.println(student);
		   } // enroll

		 public void unEnroll(Student studentId) {
			   Student student = enrolledStudents.get(studentId);
			   enrolledStudents.remove(courseName, student);
			   //TODO remove this student from the collection
		       // Hint: check if that really is this student
		   } // unenroll
		   
		   	public int countStudents() {
			   return enrolledStudents.size();
		   } // coutn students
		   
		   public void bestGrade() {
		      int best = 0;
		       for (Student student: enrolledStudents.values()) {
		    	  if (student.grade > best) {
		    	  best = student.grade; 
		    	   }// if grade > best, best = grade
		      } // pseudo foreach
		       System.out.println(best);
		      // return best;
		   } // best grade
		   
} // class Courses
