package no.uib.info233.v2016.wic003.kba006.oblig4.application;

import java.sql.SQLException;
import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;
import no.uib.info233.v2016.wic003.kba006.oblig4.GUI.GUI;

/**
 * Main class. The main class of the application.
 * @author wic003, kba006
 *
 */
public class Main {

	/**
	 * main method. Starts the application
	 * @param args
	 */
	public static void main(String[] args) {

		SQLCommunicator com = new SQLCommunicator();
		Data data = new Data(com);
		GUI gui = new GUI(data);
		
		try {

			com.writeAllStudents();
			com.getAllStudents();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
