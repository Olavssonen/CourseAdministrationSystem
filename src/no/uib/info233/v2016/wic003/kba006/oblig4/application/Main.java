package no.uib.info233.v2016.wic003.kba006.oblig4.application;

import java.sql.SQLException;
import java.util.ArrayList;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Data;
import no.uib.info233.v2016.wic003.kba006.oblig4.data.Grading;
import no.uib.info233.v2016.wic003.kba006.oblig4.GUI.GUI;

public class Main {

	public static void main(String[] args) {

		SQLCommunicator com = new SQLCommunicator();
		Data data = new Data(com);
		GUI gui = new GUI(data);
		
//		ArrayList<Integer> test = new ArrayList<Integer>();
//		ArrayList<Integer> test2 = new ArrayList<Integer>();
//		
//		test.add(1);
//		test.add(6);
//		test.add(6);
//		test2.add(80);
//		test2.add(10);
//		test2.add(10);
//
//		Grading grade = new Grading();
//		
//		System.out.println(grade.finalGrade(test, test2));
		
		try {

			com.writeAllStudents();
			com.getAllStudents();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		

	}

}
