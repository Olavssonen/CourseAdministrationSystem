package no.uib.info233.v2016.wic003.kba006.oblig4.application;

import java.sql.SQLException;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SQLCommunicator com = new SQLCommunicator();
		try {
			com.writeAllStudents();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

}
