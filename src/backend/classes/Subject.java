package backend.classes;

import java.util.Calendar;

import backend.beam.BeamParent;

public class Subject  extends BeamParent{

	private int subjcetcode;
	public Subject(int subjcetcode, String name) {
		super();
		this.subjcetcode = subjcetcode;
		this.name = name;
	}
	private String name;
	//understand what it is flagvisible == che l'utente può vedere
	private int hoursWeek;
	private int dateYear;
	
	public int getSubjcetcode() {
		return subjcetcode;
	}
	public void setSubjcetcode(int subjcetcode) {
		this.subjcetcode = subjcetcode;
	}
	public String getName() {
		return name;
	}
	public Subject(int subjcetcode, String name, int hoursWeek, int dateYear) {
		super();
		this.subjcetcode = subjcetcode;
		this.name = name;
		this.hoursWeek = hoursWeek;
		this.dateYear = dateYear;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getHoursWeek() {
		return hoursWeek;
	}
	public void setHoursWeek(int hoursWeek) {
		this.hoursWeek = hoursWeek;
	}
	public int getDateYear() {
		return dateYear;
	}
	public void setDateYear(int dateYear) {
		this.dateYear = dateYear;
	}
	
	public boolean equals(Object obj) {
		boolean eq = false;
		if(obj instanceof Subject) {
			Subject ss = (Subject)obj;
			if(ss.getSubjcetcode() == subjcetcode) {
				eq = true;
			}
		}
		
		return eq;
	}
	
	@Override
	public String toCSVString() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Subject init(String csvString) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String csvHeader() {
		// TODO Auto-generated method stub
		return null;
	}

}
