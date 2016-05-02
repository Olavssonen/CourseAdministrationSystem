package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.sql.SQLException;
import java.util.ArrayList;

import no.uib.info233.v2016.wic003.kba006.oblig4.SQL.SQLCommunicator;

public class Data {

	ArrayList<Group> groups = new ArrayList<Group>();
	ArrayList<Student> students;
	ArrayList<Part> parts;
	SQLCommunicator com = new SQLCommunicator();
	
	public Data(){
		gatherParts();
		gatherGroups();
		
	}
	
	public void gatherParts(){
		try {
			parts = com.getPartsFromDB();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		for (int i = 0; i < parts.size(); i++) {
			System.out.println("Id: " + parts.get(i).getId());
		}
	}
	
	public void gatherGroups(){
		
		try {
			com.getGropsFromDB(parts);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (int i = 0; i < groups.size(); i++) {
			System.out.println("test: " + groups.get(i).getMembers().get(i).getfName());
			
		}
		
	}
	
//	public void groupTest(){
//		
//		
//		Grading grading = new Grading();
//		try {
//			students = com.getAllStudents();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		addNewGroup(students);
//		grading.gradeGroup(groups.get(0), 1, 6);
//	}
//	
//	public void addNewGroup(ArrayList<Student> students){
//		groups.add(new Group(students));
//	}
	
}
