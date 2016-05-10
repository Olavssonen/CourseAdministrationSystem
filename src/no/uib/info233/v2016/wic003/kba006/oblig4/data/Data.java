package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;
import java.util.ArrayList;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Data {

	ArrayList<Group> groups = new ArrayList<Group>();
	ArrayList<Student> students;
	ArrayList<Part> parts;
	SQLCommunicator com;

	public Data(SQLCommunicator com) {

		this.com = com;
		init();
		createTableList();

	}

	/**
	 * Adds a new part to the course. This will only be used when the program is
	 * first run
	 * 
	 * @param id
	 * @param name
	 * @param weigth
	 */
	public void newPart(int id, String name, int weigth) {

		parts.add(new Part(id, name, weigth));
		com.addPart(id, name, weigth);

	}

	/**
	 * Check how much weight is available. Returns the value as an int
	 * 
	 * @return
	 */
	public int checkWeigthParts() {
		int available = 100;

		for (int i = 0; i < parts.size(); i++) {
			available = available - parts.get(i).getVekt();
		}
        System.out.println(available);
		return available;

	}
	
	public String[] findColumnNames(){
		//TODO
		
		String[] comlumnNames = new String[parts.size()];
		
		for (int i = 0; i < parts.size(); i++) {
			comlumnNames[i] = parts.get(i).getName();
		}
		
		return comlumnNames;
	}

	/**
	 * Creates a table with all their part grades. The table will be placed in a
	 * JTable in the GUI
	 * 
	 * @return the table with data
	 */
	public Object[][] createTableList() {

		Object[][] data = new Object[students.size()][parts.size() + 1];

		for (int i = 0; i < students.size(); i++) {

			data[i][0] = students.get(i).getfName();

			for (int j = 0; j < parts.size(); j++) {

				data[i][j + 1] = com.getStudentPartGrade(students.get(i).getStudent_number(), parts.get(j).getId());

			}
		}

		return data;

	}

	/**
	 * Adds a student to the system. Adds it both to the Students list and in
	 * the SQL Database
	 * 
	 * @param id
	 * @param fName
	 * @param lName
	 */
	public void addStudent(int id, String fName, String lName) {

		students.add(new Student(0, fName, lName));
		com.addStudent(id, fName, lName);

	}

	/**
	 * Adds a group to the system. Adds it both to the list in the class Part
	 * and in the SQL Database
	 * 
	 * @param partId
	 * @param groupId
	 * @param members
	 */
	public void addGroup(int partId, int groupId, ArrayList<Student> members) {

		parts.get(partId).addGroup(groupId, members);
		com.addGroup(groupId, partId, members);

	}

	/**
	 * This method initializes the Data class. It gathers all data from the DB
	 * and saves it in lists.
	 */
	private void init() {

		try {
			gatherStudents();
			gatherParts();
			gatherGroups();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Saves all the parts from the DB to an ArrayList<Part>
	 */
	public void gatherParts() {
		try {
			parts = com.getPartsFromDB();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Adds all the wanted members to a group
	 * 
	 * @param group
	 * @param ids
	 *            - The id of all the members
	 */
	private void addMembersToGroup(Group group, ArrayList<Integer> ids) {

		for (int i = 0; i < ids.size(); i++) {

			group.addMember(students.get(i));

		}

	}

	/**
	 * Saves all the parts from the DB to an ArrayList<Group>
	 * 
	 * @throws SQLException
	 */
	public void gatherGroups() throws SQLException {

		try {
			groups = com.getGropsFromDB(parts);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		for (int i = 0; i < groups.size(); i++) {
			addMembersToGroup(groups.get(i), com.getGroupMembers(i + 1));

		}

	}

	/**
	 * Saves all the parts from the DB to an ArrayList<Student>
	 */
	public void gatherStudents() {

		try {
			students = com.getAllStudents();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public int getPartsSize() {
		return parts.size();
	}

}
