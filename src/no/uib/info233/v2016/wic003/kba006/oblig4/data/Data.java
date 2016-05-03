package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;
import java.util.ArrayList;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Data {

	ArrayList<Group> groups = new ArrayList<Group>();
	ArrayList<Student> students;
	ArrayList<Part> parts;
	SQLCommunicator com = new SQLCommunicator();

	public Data() {

		init();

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

		for (int i = 0; i < parts.size(); i++) {
			System.out.println("Id: " + parts.get(i).getId());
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
			System.out.println("yo:" + group.getMembers().get(i).getfName());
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

}
