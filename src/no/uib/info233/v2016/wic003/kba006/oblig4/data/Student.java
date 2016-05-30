package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;
import java.util.Comparator;



/**
 * Student class. Class representing the students
 * 
 * @author wic003, kba006
 *
 */
public class Student {

	private int student_number;
	private String fName;
	private String lName;
	private int grade;
	private ArrayList<Group> groups;
	private ArrayList<Integer> groups_joined = new ArrayList<Integer>();

	/**
	 * Constructor for the student class
	 * 
	 * @param student_number
	 *            the ID of the student
	 * @param fName
	 *            the first name of the student
	 * @param lName
	 *            the last name of the student
	 */
	public Student(int student_number, String fName, String lName) {

		this.student_number = student_number;
		this.fName = fName;
		this.lName = lName;
	}

	/**
	 * setJoinedGroupID. Setter for the group_id
	 * 
	 * @param group_id
	 *            the new group_id to be set
	 */
	public void setJoinedGroupId(int group_id) {
		groups_joined.add(group_id);
	}

	/**
	 * getJoinedGroupId. Getter for the groups_joined
	 * @return the groups joined.
	 */
	public ArrayList<Integer> getJoinedGroupId() {
		return groups_joined;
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
	public ArrayList<Group> getGroups() {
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
	 * 
	 * @param group
	 */
	public void joinGroup(Group group) {
		groups.add(group);
	}

}
