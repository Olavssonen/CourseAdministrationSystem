package no.uib.info233.v2016.wic003.kba006.oblig4.application;

import java.sql.SQLException;
import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;
import no.uib.info233.v2016.wic003.kba006.oblig4.GUI.GUI;

public class Main {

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
