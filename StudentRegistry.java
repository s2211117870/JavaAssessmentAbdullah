import java.util.*;
public class StudentRegistry {

	public List<Student> students = new ArrayList <>();
	
	public void addStudent (Student s) {
		if (s!=null)
			students.add(s);
	}
	
	public void printAllStudents() {
		for(int i=0;i<students.size();i++)
			System.out.println(students.get(i).getId() + " " + students.get(i).getName());
	}
	
	public void removeStudentById(String id) {
		for(int i=0;i<students.size();i++) {
			if(students.get(i).getId().equals(id))
				students.remove(i);
			
			}
		}
	public Student findStudentByEmail(String email) {
		for(int i=0;i<students.size();i++) {
			if(students.get(i).getEmail().equals(email))
				return students.get(i);
	}
		return null;
		
}
}
