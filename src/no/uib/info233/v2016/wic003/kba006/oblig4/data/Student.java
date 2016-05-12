package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;

public class Student {

	private int student_number;
	private String fName;
	private String lName;
	private int grade;
	private ArrayList<Group> groups;
	private ArrayList<Integer> groups_joined = new ArrayList<Integer>();

	
	public void setJoinedGroupId(int group_id){
		groups_joined.add(group_id);
	}
	public ArrayList<Integer> getJoinedGroupId(){
		return groups_joined;
	}
	
	public Student(int student_number, String fName, String lName) {
		
		this.student_number = student_number;
		this.fName = fName;
		this.lName = lName;
	}
	
	/**
	 * Accessor for the field student_number Getter
	 * 
	 * @return student_number
	 */
	public int getStudent_number() {
		return student_number;
	}

	/**
	 * Accessor for the field fName Getter
	 * 
	 * @return fName the First Name
	 */
	public String getfName() {
		return fName;
	}

	/**
	 * Accessor for the field lName Getter
	 * 
	 * @return lName the Last Name
	 */
	public String getlName() {
		return lName;
	}

	/**
	 * Accessor for the field grade Getter
	 * 
	 * @return grade the grade
	 */
	public int getGrade() {
		return grade;
	}
	
	/**
	 * Accessor for the field groups Getter
	 * 
	 * @return groups the groups he is in
	 */
	public ArrayList<Group> getGroups(){
		return groups;
	}

	/**
	 * Mutator for the field grade Setter
	 * 
	 * @param grade
	 *            the grade to be set
	 */
	public void setGrade(int grade) {
		this.grade = grade;
	}
	
	/**
	 * The group he is joining is added to the list groups. 
	 * @param group
	 */
	public void joinGroup(Group group){
		groups.add(group);
	}

}
