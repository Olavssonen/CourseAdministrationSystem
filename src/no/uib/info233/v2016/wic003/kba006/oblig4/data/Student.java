package no.uib.info233.v2016.wic003.kba006.oblig4.data;

public class Student {

	private int student_number;
	private String fName;
	private String lName;
	private int grade;

	public int getStudent_number() {
		return student_number;
	}

	public String getfName() {
		return fName;
	}

	public String getlName() {
		return lName;
	}

	public int getGrade() {
		return grade;
	}

	public Student(int student_number, String fName, String lName) {
		this.student_number = student_number;
		this.fName = fName;
		this.lName = lName;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	};

}
