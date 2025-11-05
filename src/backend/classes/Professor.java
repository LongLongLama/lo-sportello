package backend.classes;

import java.util.ArrayList;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IUtilService;
import backend.beam.BeamParent;
import backend.utils.Utils;

public class Professor  extends BeamParent{

	private int codeProfessor;
	private String surname;
	private String name;
	private String user;
	private String password;
	private boolean attivo;
	private ArrayList<Subject> subjects;
	
	public Professor() {}
	
	
	public boolean isAttivo() {
		return attivo;
	}


	public void setAttivo(boolean attivo) {
		this.attivo = attivo;
	}


	public int getCodeProfessor() {
		return codeProfessor;
	}

	public void setCodeProfessor(int codeProfessor) {
		this.codeProfessor = codeProfessor;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	

	public Professor(int codeProfessor, String surname, String name, String user, String password, boolean attivo,
			ArrayList<Subject> subjects) {
		super();
		this.codeProfessor = codeProfessor;
		this.surname = surname;
		this.name = name;
		this.user = user;
		this.password = password;
		this.subjects = subjects;
		this.attivo = attivo;
	}

	public Professor(int codeProfessor, String surname, String name, String user, String password, boolean attivo) {
		super();
		this.codeProfessor = codeProfessor;
		this.surname = surname;
		this.name = name;
		this.user = user;
		this.password = password;
		this.attivo = attivo;
		
	}
	
	

	public ArrayList<Subject> getSubjects() {
		return subjects;
	}

	public Professor(int codeProfessor, String surname, String name, boolean attivo, ArrayList<Subject> subjects) {
	super();
	this.codeProfessor = codeProfessor;
	this.surname = surname;
	this.name = name;
	this.subjects = subjects;
}

	public void setSubjects(ArrayList<Subject> subjects) {
		this.subjects = subjects;
	}

	@Override
	public String toCSVString() {
		StringBuilder sB = new StringBuilder();
		
		sB.append(codeProfessor);
		sB.append(Utils.CSV_SEPARATOR);
		sB.append(surname);
		sB.append(Utils.CSV_SEPARATOR);
		sB.append(name);
		sB.append(Utils.CSV_SEPARATOR);
		if(attivo) {
			sB.append("attivo");
		}
		else {
			sB.append("disattivo");
		}
		sB.append(Utils.CSV_SEPARATOR);
		for(Subject s: subjects) {
			sB.append(s.getName());
			sB.append(Utils.CSV_SEPARATOR);
		}
		
		return sB.toString();
	}

	@Override
	public Professor init(String csvString) {
		IUtilService dbS = DBServiceFactory.getUtilService();
		String[] data = csvString.split(Utils.CSV_SEPARATOR);
		int codice = Integer.valueOf(data[0]);
		String cognome = data[1];
		String nome = data[2];
		String attivoS = data[3];
		boolean attivo = false;
		if(attivoS.equals("attivo")) {
			attivo = true;
		}
		ArrayList<Subject> materie = new ArrayList<Subject>();
		for(int i = 4; i < data.length; i++) {
			materie.add(dbS.getMateria(data[i]));
		}
		return new Professor(codice, cognome, nome, attivo, materie);
	}

	@Override
	public String csvHeader() {
		
		return "Matricola" + Utils.CSV_SEPARATOR + "Cognome" + Utils.CSV_SEPARATOR + "Nome" + Utils.CSV_SEPARATOR + "Attivo/disattivo" + Utils.CSV_SEPARATOR + "Materie" + Utils.CSV_SEPARATOR;
	}

}
