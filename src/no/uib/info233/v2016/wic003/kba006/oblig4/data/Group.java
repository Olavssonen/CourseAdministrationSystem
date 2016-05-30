package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;

/**
 * Group class. Class representing groups
 * @author wic003, kba006
 *
 */
public class Group {

	private int group_id;
	
	private ArrayList<Student> members = new ArrayList<Student>();
	
	/**
	 * Constructor for the group class
	 * @param group_id the id of the group
	 */
	public Group(int group_id){
		
		this.group_id = group_id;
		
	}
	
	/**
	 * Alternative constructor for the group class
	 * @param group_id the id of the group
	 * @param members the members of the group
	 */
	public Group(int group_id, ArrayList<Student> members){
		
		this.group_id = group_id;
		this.members = members;
		
	}
	
	/**
	 * getGroupId. Getter for the group id
	 * @return group_id. The id of the group
	 */
	public int getGroupId(){
		return group_id;
	}
	
	/**
	 * addMembers. Adds the members to the group
	 * @param ids the id
	 */
	public void addMembers(ArrayList<Integer> ids){

	}
	
	/**
	 * getMembers. Getter for the members
	 * @return members. The members of the group
	 */
	public ArrayList<Student> getMembers(){
		return members;
	}
	
	/**
	 * addMember. Adds the specified student to the group.
	 * @param student the name of the student. 
	 */
	public void addMember(Student student){
		members.add(student);
	}
	
	
}
