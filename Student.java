public class Student {
	int Student_id;
	String Name;
	String Branch;
	int Year;
	String Email;
	double CGPA;
	public Student(int Student_id,String Name,String Branch,int Year,String Email,double CGPA){
		super();
		this.Student_id=Student_id;
		this.Name=Name;
		this.Branch=Branch;
		this.Year=Year;
		this.Email=Email;
		this.CGPA=CGPA;
	}
	
	public int getStudent_id() {
		return Student_id;
	}
	public void setStudent_id(int student_id) {
		Student_id = student_id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getBranch() {
		return Branch;
	}
	public void setBranch(String branch) {
		Branch = branch;
	}
	public int getYear() {
		return Year;
	}
	public void setYear(int year) {
		Year = year;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public double getCGPA() {
		return CGPA;
	}
	public void setCGPA(double cGPA) {
		CGPA = cGPA;
	}
}

