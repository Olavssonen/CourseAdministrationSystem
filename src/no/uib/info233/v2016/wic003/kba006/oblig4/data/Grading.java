package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Grading {

	SQLCommunicator com = new SQLCommunicator();
	
	public void gradeGroup(Group group, int part_id, int grade){
		
		for (int i = 0; i < group.getMembers().size(); i++) {
			
			try {
				com.setGrade(group.getMembers().get(i).getStudent_number(), part_id, grade);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		

	}
}
