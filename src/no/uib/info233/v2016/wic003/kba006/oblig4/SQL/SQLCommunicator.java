package no.uib.info233.v2016.wic003.kba006.oblig4.SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;

import com.sun.xml.internal.bind.v2.model.core.ID;

import no.uib.info233.v2016.wic003.kba006.oblig4.GUI.GroupTable;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Group;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Part;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Student;

/**
 * SQLCommunicator class. The communicator for the application
 * @author wic003, kba006
 *
 */
public class SQLCommunicator {

	Connection conn = null;
	Statement statement;
	
	/**
	 * A constructor that initialize connection with the database
	 */
	public SQLCommunicator() {

		String host = "bigfoot.uib.no";
		String dbName = "gr8_16";
		int port = 3306;
		String mySqlUrl = "jdbc:mysql://" + host + ":" + port + "/" + dbName;
		System.out.println(mySqlUrl);

		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println("Feil i lasting av jdbc-driver" + e);
		}

		Properties userInfo = new Properties();
		userInfo.put("user", "i233_16_gr8");
		userInfo.put("password", "lgkhsf");

		try {
			conn = DriverManager.getConnection(mySqlUrl, userInfo);
		} catch (Exception e) {
			System.out.println("Feil i oppkobling");
			e.printStackTrace();
			// TODO: handle exception
			return;
		}
		if (conn != null) {
			System.out.println("Oppkobling OK.");
		} else {
			System.out.println("Kunne ikke koble opp");
		}

		try {
			statement = conn.createStatement();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Find and return the grade for a specific student in a specific part of the course. If there is no grade available in the DB it returns 0.
	 * @param StudentId the id of the student
	 * @param partId the id of the part
	 * @return the grade or 0 if there is no grade
	 */
	public int getStudentPartGrade(int StudentId, int partId){
		int grade = 0;
		
		
		try {
			Statement statement = conn.createStatement();
			String query = "SELECT Grade FROM GRADE WHERE Student_id = " + StudentId + " AND `Part_id` =" + partId;
			
			ResultSet result = statement.executeQuery(query);
			
			if(!result.next()){
				return 0;}
		
			grade = result.getInt(1);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return grade;
		
	}
	
	/**
	 * Returns a list of all the Students currently in the Database.
	 * 
	 * @return list of students
	 * @throws SQLException
	 */
	public ArrayList<Student> getAllStudents() throws SQLException {

		ArrayList<Student> studenter = new ArrayList<Student>();

		Statement statement = conn.createStatement();
		String query = "SELECT * FROM Student";
		ResultSet result = statement.executeQuery(query);

		int antall = 1;
		while (result.next()) {

			String fNavn = result.getString(2);
			String lNavn = result.getString(3);
			Student student = new Student(antall, fNavn, lNavn);

			studenter.add(student);

			antall++;

		}

		return studenter;
	}

	/**
	 * Adds a new student. Checks if the Student already exist through
	 * try/catch.
	 * 
	 * @param id
	 *            - unique student id
	 * @param fName the first name of the student
	 * @param lName the last name of the student
	 * @throws SQLException
	 */
	public void addStudent(int id, String fName, String lName) {

		try {

			String sql = "INSERT INTO Student VALUES (" + id + ", '" + fName + "', '" + lName + "', " + null + ")";
			statement.executeUpdate(sql);
		} catch (SQLException e) {

			// duplicate primary key (error code 1062)
			if (e.getErrorCode() == 1062) {
				System.out.println("A student already have this student id!");
			}
			e.printStackTrace();
		}
	}
	
	/**
	 * Adds a group to the DB. Check if the group already exist
	 * @param groupId the group id 
	 * @param partId the id of the part
	 * @param members the members
	 */
	public void addGroup(int groupId, int partId, ArrayList<Student> members){
		
		try {

			String sql = "INSERT INTO Groups VALUES (" + groupId + ", " + partId+1 + " ," + null + ")";
			statement.executeUpdate(sql);
			addMembersToGroup(groupId, partId, members);
			
		} catch (SQLException e) {

			// duplicate primary key (error code 1062)
			if (e.getErrorCode() == 1062) {
				System.out.println("This group already exist!");
			}
			e.printStackTrace();
		}
		
		
		
	}
	
	/**
	 * Adds student to part
	 * @param student_id the id of the student
	 * @param part_id the id of the part
	 */
	public void addStudentToPart(int student_id, int part_id){
		
		try {

			String sql = "INSERT INTO GRADE VALUES (" + student_id + ", " + part_id + " ," + 0 + ")";
			statement.executeUpdate(sql);
			
		} catch (SQLException e) {

			// duplicate primary key (error code 1062)
			if (e.getErrorCode() == 1062) {
				System.out.println("This student is already added!");
			}
			e.printStackTrace();
		}
		
		
	}
	
	/**
	 * Adds members to a group. Check if any of the student already is present. 
	 * @param groupId the id of the group
	 * @param partId the id of the part
	 * @param members the members
	 */
	public void addMembersToGroup(int groupId,int partId,  ArrayList<Student> members){
		
		try {

			for (int i = 0; i < members.size(); i++) {
				
				String sql = "INSERT INTO GroupMembers VALUES (" + groupId + ", " + partId+1 + " , " +  members.get(i).getStudent_number() + ")";
				statement.executeUpdate(sql);
			}
			
	
			
		} catch (SQLException e) {

			// duplicate primary key (error code 1062)
			if (e.getErrorCode() == 1062) {
				System.out.println("One of the student is already present in this group!");
			}
			e.printStackTrace();
		}
		
		
		
	}
	
	/**
	 * getAllGrades. Gets all the grades of the student
	 * @param studentNumber the id of the student
	 * @return
	 */
	public ArrayList<Integer> getAllGrades(int studentNumber){
		
		ArrayList<Integer> grades = new ArrayList<Integer>();
		
		String query = "SELECT Grade FROM GRADE WHERE Student_id = " + studentNumber;
		
		
		try {
			ResultSet result = statement.executeQuery(query);
			
			while (result.next()) {
				grades.add(result.getInt(1));
				
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return grades;
		
	}

	/**
	 * Adds a part to the DB. Checks if the part already exist
	 * 
	 * @param id the id of the part
	 * @param name the name of the part
	 * @param weigth the weight of the part
	 */
	public void addPart(int id, String name, int weigth, int group) {

		try {

			String sql = "INSERT INTO Parts VALUES (" + id + ", '" + name + "', " + weigth + " , " + group + ")";
			statement.executeUpdate(sql);

		} catch (SQLException e) {

			// duplicate primary key (error code 1062)
			if (e.getErrorCode() == 1062) {
				System.out.println("The part does alreay exist!");
			}
			e.printStackTrace();
		}
	}

	/**
	 * Writes all the the students to the terminal. Used for testing purposes
	 * 
	 * @throws SQLException
	 */
	public ArrayList<Student> writeAllStudents() throws SQLException {

		String query = "SELECT * FROM Student";
		ResultSet result = statement.executeQuery(query);
		ArrayList<Student> allStudents = new ArrayList<Student>();

		while (result.next()) {
			int id = result.getInt(1);
			String fNavn = result.getString(2);
			String lNavn = result.getString(3);
			int karakter = result.getInt(4);
			allStudents.add(new Student(id, fNavn, lNavn));
		}
		return allStudents;
	}

	/**
	 * Sets the grade for one student
	 * 
	 * @param id the id of the student
	 * @param grade the grade of the student
	 * @throws SQLException
	 */
	public void setGradeNew(int student_id, int part_id, int grade) throws SQLException {

		String query = "INSERT INTO GRADE VALUES (" + student_id + " , " + part_id + " , " + grade + ")";

		// String query = "UPDATE Student SET Grade = " + grade + " WHERE
		// Student_id = " + student_id;

		statement.executeUpdate(query);

	}
	
	/**
	 * initGrading. Initializes the grading
	 * @param student_id the id of the student
	 * @param part_id the id of the part
	 * @param grade the grade
	 * @throws SQLException
	 */
	public void initGrading(int student_id, int part_id, int grade) throws SQLException{
		
		String query = "INSERT INTO GRADE VALUES (" + student_id + " , " + part_id + " , " + grade + ")";
		
		statement.executeUpdate(query);
		
	}
	
	/**
	 * setGrade. Setter.
	 * Sets the grade.
	 * @param student_id the id of the student
	 * @param part_id the id of the part
	 * @param grade the grade
	 * @throws SQLException
	 */
	public void setGrade(int student_id, int part_id, int grade) throws SQLException {

		
//		UPDATE table_name
//	    SET column1=value1,column2=value2,...
//	    WHERE some_column=some_value;
		
		String query = "UPDATE GRADE SET Grade = "  + grade +  " WHERE Student_id = " + student_id + " AND Part_id = " +  part_id; 

		// String query = "UPDATE Student SET Grade = " + grade + " WHERE
		// Student_id = " + student_id;
		System.out.println("Student:" +  student_id);
		System.out.println("Part:" +  part_id);
		System.out.println(grade);
		statement.executeUpdate(query);
		
	}
	


	/**
	 * Retrieves all the parts from the DB and transfers it to an ArrayList
	 * 
	 * @return all the parts from the DB
	 * @throws SQLException
	 */
	public ArrayList<Part> getPartsFromDB() throws SQLException {

		String query = "SELECT * FROM Parts";

		ResultSet result = statement.executeQuery(query);

		ArrayList<Part> allParts = new ArrayList<Part>();

		while (result.next()) {
			int id = result.getInt(1);
			String name = result.getString(2);
			int weigth = result.getInt(3);
			int group = result.getInt(4);

			allParts.add(new Part(id, name, weigth, group));
		}
		return allParts;
	}

	/**
	 * Retrieves all the group members from a specific group
	 * 
	 * @param group_id the id of the group
	 * @return a list with all the id of all the members
	 * @throws SQLException
	 */
	public ArrayList<Integer> getGroupMembers(int group_id) throws SQLException {

		ArrayList<Integer> groupMembers = new ArrayList<Integer>();

		String query = "SELECT * FROM GroupMembers WHERE Group_id=" + group_id;

		ResultSet result = statement.executeQuery(query);

		while (result.next()) {
			
			int member_id = result.getInt(2);
			groupMembers.add(member_id);

		}

		return groupMembers;

	}

	/**
	 * findGroupParts. Finds the parts for the groups
	 * @return the groupParts.
	 * @throws SQLException
	 */
	public ArrayList<Integer> findGroupParts() throws SQLException{
		ArrayList<Integer> groupParts = new ArrayList<Integer>();
		
		String query = "SELECT * FROM `Parts` WHERE `Group` = " + 1;

		ResultSet result = statement.executeQuery(query);

		ArrayList<Group> allGroups = new ArrayList<Group>();

		while (result.next()) {
			Integer part_id = result.getInt(1);
			System.out.println("Test: " + part_id);
			groupParts.add(part_id);
		}
		return groupParts;
		
	}
	
	/**
	 * Retrieves all the groups from the database and transfers it to an
	 * ArrayList
	 * 
	 * @param parts the course parts
	 * @return all groups in the database
	 * @throws SQLException
	 */
	public ArrayList<Group> getGropsFromDB(int part_id) throws SQLException {

		
		
		String query = "SELECT * FROM Groups WHERE Part_id = " + part_id + "";

		ResultSet result = statement.executeQuery(query);

		ArrayList<Group> allGroups = new ArrayList<Group>();

		while (result.next()) {
			int group_id = result.getInt(1);
			allGroups.add(new Group(group_id));

		}
		return allGroups;
	}

	
	
	/**
	 * Retrieves all the groups from the database and transfers it to an
	 * ArrayList
	 * 
	 * @param parts the courseparts
	 * @return all groups in the database
	 * @throws SQLException
	 */
	public ArrayList<Group> getGropsFromDB(ArrayList<Part> parts) throws SQLException {

		String query = "SELECT * FROM Groups";

		ResultSet result = statement.executeQuery(query);

		ArrayList<Group> allGroups = new ArrayList<Group>();

		while (result.next()) {
			int group_id = result.getInt(1);
			int part_id = result.getInt(2);
			allGroups.add(new Group(part_id));

		}
		return allGroups;
	}
}
