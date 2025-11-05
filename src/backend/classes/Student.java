package backend.classes;

import backend.beam.BeamParent;

public class Student  extends BeamParent{
	
	private int id;
	private String nrBadge;
	private String name;
	private String surname;
	private Classe classSchool;
	private String descrizioneClasse;
	
	
	
	
	public Student(int id, String nrBadge, String name, String surname, Classe classSchool, String descrizioneClasse) {
		super();
		this.id = id;
		this.nrBadge = nrBadge;
		this.name = name;
		this.surname = surname;
		this.classSchool = classSchool;
		this.descrizioneClasse = descrizioneClasse;
	}
	public Student(int id, String nrBadge, String name, String surname, Classe classSchool) {
		super();
		this.id = id;
		this.nrBadge = nrBadge;
		this.name = name;
		this.surname = surname;
		this.classSchool = classSchool;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNrBadge() {
		return nrBadge;
	}
	public void setNrBadge(String nrBadge) {
		this.nrBadge = nrBadge;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSurname() {
		return surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public Classe getClassSchool() {
		return classSchool;
	}
	public void setClassSchool(Classe classSchool) {
		this.classSchool = classSchool;
	}
	
	
	
	public String getDescrizioneClasse() {
		return descrizioneClasse;
	}
	@Override
	public String toCSVString() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Student init(String csvString) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public boolean equals(Object o) {
		boolean ris = false;
		Student _o = (Student)o;
		if(_o.getId() == this.id) {
			ris = true;
		}
		return ris;
	}
	@Override
	public String csvHeader() {
		// TODO Auto-generated method stub
		return null;
	}
}
