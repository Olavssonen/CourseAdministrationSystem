package no.uib.info233.v2016.wic003.kba006.oblig4.data;

import java.util.ArrayList;

public class Part {
	
	private int id;
	private String name;
	private int weigth;
	private ArrayList<Group> groups;

	
	public int getId() {
		return id;
	}
	
	public int getVekt() {
		return weigth;
	}
	
	public String getName() {
		return name;
	}
	
	public void addGroup(int group_id){
		groups.add(new Group(group_id));
	}

	public Part(int id, String name, int weigth) {
		this.id = id;
		this.weigth = weigth;
		this.name = name;
	}
	
	public Part(int id, String name, int weigth, ArrayList<Group> groups) {
		this.id = id;
		this.weigth = weigth;
		this.name = name;
		this.groups = groups;
	}


}
