package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;
import java.util.ArrayList;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Grading {

	

	public void gradeGroup(Group group, int part_id, int grade, SQLCommunicator com){
		
		for (int i = 0; i < group.getMembers().size(); i++) {
			
			try {
				com.setGradeNew(group.getMembers().get(i).getStudent_number(), part_id, grade);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	//(3×80%+ 5×90%+ 2×72%) / (3+5+2) = 83.4%
	
	public Integer finalGrade(ArrayList<Integer> grades, ArrayList<Integer> weigths){
		Integer grade = 0;
		Integer weigth = 0;
		for (int i = 0; i < grades.size(); i++) {
			grade = grade + weigths.get(i)*grades.get(i);
			weigth = weigth + weigths.get(i);
		}
		
		grade = grade/weigth;
		return grade;
	}
}
