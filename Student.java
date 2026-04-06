public class Student {
	String id,fullName,email;
	double grade;
	
	public Student(String id, String fullName,String email, double grade) {
		if(id==null || id.isEmpty())
			throw new IllegalArgumentException();
		
		if(grade<0 || grade >100)
			throw new IllegalArgumentException();
		
		boolean checkName = false;
		for (int i=0;i<fullName.length();i++) {
			if (fullName.charAt(i)==' ')
				checkName=true;
		}
		if (checkName = false)
			throw new IllegalArgumentException();
		
		this.email=email;
		this.id=id;
		this.fullName=fullName;
		this.grade=grade;		
	}
	
	public String getId() {
		return this.id;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	public String getName() {
		return this.fullName;
	}
	
	
	
	

}
