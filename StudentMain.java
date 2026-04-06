
public class StudentMain {

	public static void main(String[] args) {

		Student s1 = new Student("1","Abdullah","aaaduwaikh@gmail.com",50);
		Student s2 = new Student("2","Mohammed","Mohammed@gmail.com",70);
		Student s3 = new Student("3","Jassem","Jassem@gmail.com",90);
		
		StudentRegistry r1 = new StudentRegistry();
		
		r1.addStudent(s1);
		r1.addStudent(s2);
		r1.addStudent(s3);
		
		r1.printAllStudents();
		
		System.out.println(r1.findStudentByEmail("Jassem@gmail.com").fullName);
		
		r1.removeStudentById("2");
		
		r1.printAllStudents();

	}

}
