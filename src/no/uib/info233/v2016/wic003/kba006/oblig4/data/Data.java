package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;
import java.util.ArrayList;


import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

/**
 * Data class. Class representing the data of the table.
 * @author wic003, kba006
 *
 */
public class Data {

	ArrayList<Group> groups = new ArrayList<Group>();
	ArrayList<Student> students;
	ArrayList<Part> parts;
	SQLCommunicator com;
	Grading grading = new Grading();

	
	
	/**
	 * Constructor for the data class
	 * @param com the communicator
	 */
	public Data(SQLCommunicator com) {

		this.com = com;

		init();
		// addStudent("Tor", "Bauge");
		// addStudent("Krister", "Bauge");
		// addStudent("Frank", "Bauge");
		// addStudent("Kurt", "Bauge");
		// addGroup(0, 1, students);
		createTableList();
		// addGroupsToPart();
		// System.out.println(parts.get(1).getGroups().get(1).getGroupId());
		// System.out.println(finalGrade(1));
	}
	
	/**
	 * findPossibleStudents
	 * @param part_id the id of the part
	 * @return candidates. The students
	 */
	public ArrayList<Student> findPossibleStudents(int part_id){
		ArrayList<Student> candidates = new ArrayList<Student>();
		
		for (int i = 0; i < students.size(); i++) {
			if(students.get(i).getJoinedGroupId().contains(part_id)){
				
			}
			else{
				candidates.add(students.get(i));
			}
		}
		
		return candidates;
		
	}
	
	public Student findStudent(String name){
		Student student;
		
		for (int i = 0; i < students.size(); i++) {
			if(students.get(i).getfName().equals(name)){
				student = students.get(i);
				return student;
			}
	
		}
		
		return null;
		
	}

	/**
	 * Adds a new part to the course. This will only be used when the program is
	 * first run
	 * 
	 * @param id
	 * @param name
	 * @param weigth
	 */
	public void newPart(int id, String name, int weigth, int group) {

		parts.add(new Part(id, name, weigth, group));
		com.addPart(id, name, weigth, group);

	}

	/**
	 * finalGrade
	 * @param student_number the id of the student
	 * @return the final grade
	 */
	public Integer finalGrade(int student_number) {
		ArrayList<Integer> weigths = new ArrayList<Integer>();
		for (int i = 0; i < parts.size(); i++) {
			weigths.add(parts.get(i).getWeight());
		}

		return grading.finalGrade(com.getAllGrades(student_number), weigths);

	}

	/**
	 * Check how much weight is available. Returns the value as an int
	 * 
	 * @return
	 */
	public int checkWeigthParts() {
		int available = 100;

		for (int i = 0; i < parts.size(); i++) {
			available = available - parts.get(i).getWeight();
		}
		return available;

	}
	

	/**
	 * findColumnNames. Finds the column names for the table.
	 * @return the column names.
	 */
	public String[] findColumnNames() {
		// TODO

		String[] columnNames = new String[parts.size() + 3];

		columnNames[0] = "Name";
		columnNames[1] = "Student Number";

		for (int i = 0; i < parts.size(); i++) {
			columnNames[i + 2] = parts.get(i).getName();
		}

		columnNames[parts.size() + 2] = "Final Grade";

		return columnNames;
	}
	
	/**
	 * numberToletterGrade. Converts the grade from number to letter
	 * @param number the number value of the grade
	 * @return letter. the grade in letter value.
	 */
	public String numberToLetterGrade(int number){
		String letter = "";
		
		if (number == 0) {
			letter = "Ingen karakter!";
		} else if (number == 1) {
			letter = "F";
		} else if (number == 2) {
			letter = "E";
		} else if (number == 3) {
			letter = "D";
		} else if (number == 4) {
			letter = "C";
		} else if (number == 5) {
			letter = "B";
		} else if (number == 6) {
			letter = "A";
		}
		
		return letter;
		
	}

	/**
	 * Creates a table with all their part grades. The table will be placed in a
	 * JTable in the GUI
	 * 
	 * @return the table with data
	 */
	public Object[][] createTableList() {

		Object[][] data = new Object[students.size()][parts.size() + 3];

		for (int i = 0; i < students.size(); i++) {

			data[i][0] = students.get(i).getfName() + " " + students.get(i).getlName();
			data[i][1] = students.get(i).getStudent_number();

			for (int j = 0; j < parts.size(); j++) {
				
				data[i][j + 2] = numberToLetterGrade(com.getStudentPartGrade(students.get(i).getStudent_number(), parts.get(j).getId()));

			}

			data[i][parts.size() + 2] = numberToLetterGrade(finalGrade(students.get(i).getStudent_number()));

		}

		return data;

	}

	/**
	 * Creates a table with all their part grades. The table will be placed in a
	 * JTable in the GUI
	 * 
	 * @return the table with data
	 */
	public Object[][] createTableListGroup(int part_id) {

		Object[][] data = new Object[parts.size()][5];

		for (int i = 0; i < groups.size(); i++) {

			data[i][0] = groups.get(i).getGroupId();

			for (int j = 0; j < groups.size(); j++) {

				data[i][j + 1] = groups.get(i).getMembers().get(j).getfName();

			}
		}

		return data;

	}

	/**
	 * gradeStudent. Grades the student.
	 * @param student_id the id of the student
	 * @param part_id the part id of the part
	 * @param grade the grade
	 */
	public void gradeStudent(int student_id, int part_id, int grade) {

		// if(students.get(student_id-1) == null){
		// try {
		// com.setGradeNew(student_id, part_id, grade);
		// } catch (SQLException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		// }

		try {
			com.setGrade(student_id, part_id, grade);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Adds a student to the system. Adds it both to the Students list and in
	 * the SQL Database
	 * 
	 * @param fName
	 * @param lName
	 */
	public void addStudent(String fName, String lName) {

		Student student = new Student(students.size() + 1, fName, lName);

		students.add(student);
		com.addStudent(students.size(), fName, lName);

		for (int i = 0; i < parts.size(); i++) {
			try {
				com.initGrading(students.size(), parts.get(i).getId(), 0);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		// for (int i = 0; i < parts.size(); i++) {
		// com.addStudentToPart(students.size(), parts.get(i).getId());
		// }
		//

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

		parts.get(partId-1).addGroup(groupId, members);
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
	 * addGroupsToPart. Adds a group to a course part.
	 */
	public void addGroupsToPart() {

		try {
			ArrayList<Integer> groupPartsId = com.findGroupParts();

			System.out.println(groupPartsId.size());
			for (int i = 0; i < groupPartsId.size(); i++) {

				System.out.println("Hei: " + i + parts.get(groupPartsId.get(i)).getId());
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		// parts.get(part_id).addGroup(group_id, members);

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

	/**
	 * getPartsSize. Getter for the parts.size
	 * @return parts.size. The size of the parts array.
	 */
	public int getPartsSize() {
		return parts.size();
	}


	/**
	 * findColumnNamesGroup. Finds the columnNames for groups.
	 * @return the column names. 
	 */
	public String[] findColumnNamesGroup() {

		String[] columnNames = new String[5];

		columnNames[0] = "Group id";

		for (int i = 0; i < 3; i++) {
			columnNames[i + 1] = "Group member " + (i+1);
		}
		
		columnNames[4] = "Grade";

		return columnNames;
	}

	/**
	 * getParts. Getter for the parts array.
	 * @return parts. The array parts. 
	 */
	public ArrayList<Part> getParts() {
		return parts;
	}
	
	/**
	 * getColumnNames. Getter for the columnNames.
	 * @return columnNames. The column names. 
	 */
	public String[] getColumnNames() {
		String[] columnNames = new String[parts.size() + 3];
		return columnNames;
	}
	/**
	 * getStudents. Getter for the students arraylist
	 */
	public ArrayList getStudents() {
		return students;
	}
	
}
