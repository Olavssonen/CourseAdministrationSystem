package no.uib.info233.v2016.wic003.kba006.oblig4.SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class SQLCommunicator {

	Connection conn = null;

	
	/**
	 * A constructor that initialize connection with the database
	 */
	public SQLCommunicator(){
		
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
		
	}
	
	/**
	 * Adds a new student. Checks if the Student already exist through try/catch.
	 * @param id - unique student id
	 * @param fName 
	 * @param lName
	 * @throws SQLException
	 */
	public void addStudent(int id, String fName, String lName){

		Statement stmt;
		try {
			stmt = conn.createStatement();
			
			String sql = "INSERT INTO Student VALUES (" + id + ", '" + fName + "', '" + lName + "', " + null + ")";
			stmt.executeUpdate(sql);
		} catch (SQLException e) {

			//duplicate primary key (error code 1062) 
			if(e.getErrorCode() == 1062){
				System.out.println("Du prøver å legge til en som allerede finnes!");
		    }		
			e.printStackTrace();
		}

		
	}

	/**
	 * Writes all the the students to the terminal. Used for testing purposes
	 * @throws SQLException
	 */
	public void writeAllStudents() throws SQLException {
		
		Statement statement = conn.createStatement();
		String query = "SELECT * FROM Student";
		ResultSet result = statement.executeQuery(query);
		while (result.next()) {
			int id = result.getInt(1);
			String fNavn = result.getString(2);
			String lNavn = result.getString(3);
			int karakter = result.getInt(4);
			System.out.println("Student id: " + id + " Navn: " + fNavn + " " + lNavn + " Karakter: " + karakter);
		}
	}
}
