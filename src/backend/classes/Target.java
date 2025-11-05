package backend.classes;

import backend.beam.BeamParent;

public class Target  extends BeamParent{
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Target(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toCSVString() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Target init(String csvString) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String csvHeader() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
