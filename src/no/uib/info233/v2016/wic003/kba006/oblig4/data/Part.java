package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;

/**
 * Part class. Class representing the course parts.
 * @author wic003, kba006
 *
 */
public class Part {
	
	private int id;
	private String name;
	private int weight;
	private ArrayList<Group> groups = new ArrayList<Group>();
	boolean groupPart = false;
	

	/**
	 * Constructor for the part class. 
	 * @param id the id of the part
	 * @param name the name of the part
	 * @param weight the weight value of the part
	 * @param group the group of the part
	 */
	public Part(int id, String name, int weight, int group) {
		this.id = id;
		this.weight = weight;
		this.name = name;
		if(group == 1){
			groupPart = true;
		}
		
	}
	
	/**
	 * Alternative constructor for the part class
	 * @param id the id of the part
	 * @param name the name of the part
	 * @param weight the weight value of the part
	 * @param groups the group of the part
	 */
	public Part(int id, String name, int weight, ArrayList<Group> groups) {
		this.id = id;
		this.weight = weight;
		this.name = name;
		this.groups = groups;
		groupPart = true;
	}

	/**
	 * getGroups. Getter for the groups
	 * @return groups. The groups.
	 */
	public ArrayList<Group> getGroups(){
		return groups;
	}
	
	/**
	 * getId. Getter for the id value
	 * @return id. The id of the part
	 */
	public int getId() {
		return id;
	}
	
	/**
	 * getWeight. Getter for the grade weight value.
	 * @return weight. The weight value of the part. 
	 */
	public int getWeight() {
		return weight;
	}
	
	/**
	 * getName. Getter for the name value. 
	 * @return name. The name of the part.
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * addGroup. Adds the group with its members. 
	 * @param group_id the id of the group
	 * @param members the members.
	 */
	public void addGroup(int group_id, ArrayList<Student> members){
		groups.add(new Group(group_id, members));
	}
	


	public boolean getGroupBoolean(){
		return groupPart;
	}

}
