package no.uib.info233.v2016.wic003.kba006.oblig4.data;

public class Part {
	
	private int id;
	private String name;
	private int weigth; 

	
	public int getId() {
		return id;
	}
	
	public int getVekt() {
		return weigth;
	}
	
	public String getName() {
		return name;
	}

	public Part(int id, String name, int weigth) {
		this.id = id;
		this.weigth = weigth;
		this.name = name;
	}

}
