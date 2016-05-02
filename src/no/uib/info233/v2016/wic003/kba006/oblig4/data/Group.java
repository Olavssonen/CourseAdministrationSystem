package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;

public class Group {

	private int group_id;
	
	private ArrayList<Student> members;
	
	public Group(int group_id){
		
		this.group_id = group_id;
		
	}
	
	public Group(int group_id, ArrayList<Student> members){
		
		this.group_id = group_id;
		this.members = members;
		
	}
	
	
	
	
	
	public ArrayList<Student> getMembers(){
		return members;
	}
	
	public void addMember(Student student){
		members.add(student);
	}
	
	
}
