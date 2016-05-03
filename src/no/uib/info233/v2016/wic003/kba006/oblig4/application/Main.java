package no.uib.info233.v2016.wic003.kba006.oblig4.application;
import java.sql.SQLException;
import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;
import no.uib.info233.v2016.wic003.kba006.oblig4.GUI.GUI;

public class Main {

	public static void main(String[] args) {
		
		GUI gui = new GUI();
		
		SQLCommunicator com = new SQLCommunicator();
		try {
//			com.addPart(2, "Obligatorisk oppgave", 20);
//			com.setGrade(1, 2, 5);
			com.writeAllStudents();
			com.getAllStudents();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Data data = new Data();
		
		
	}

}
