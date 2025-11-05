package backend.classes;

import java.util.ArrayList;
import java.util.GregorianCalendar;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IUtilService;
import backend.beam.BeamParent;
import backend.utils.Utils;

public class SchoolDesk  extends BeamParent {

	private int id;
	private GregorianCalendar startdate;
	private GregorianCalendar enddate;
	private String state;
	private Target target;
	private ArrayList<Student> students;
	private Professor professor;
	private String titolo;
	private Subject materia;
	
	public SchoolDesk() {}
	
	public SchoolDesk(int id, GregorianCalendar startdate, GregorianCalendar enddate, String state, Target target,
			ArrayList<Student> students, Professor professor,String titolo, Subject materia) {
		super();
		this.id = id;
		this.startdate = startdate;
		this.enddate = enddate;
		this.state = state;
		this.target = target;
		this.students = students;
		this.professor = professor;
		this.titolo = titolo;
		this.materia = materia;
		
	}
	/*public SchoolDesk(GregorianCalendar startdate, GregorianCalendar enddate, String state, Target target,
			ArrayList<Student> students, Professor professor) {
		super();
		this.startdate = startdate;
		this.enddate = enddate;
		this.state = state;
		this.target = target;
		this.students = students;
		this.professor = professor;
	}*/
	
	public GregorianCalendar getStartdate() {
		return startdate;
	}
	public void setStartdate(GregorianCalendar startdate) {
		this.startdate = startdate;
	}
	public GregorianCalendar getEnddate() {
		return enddate;
	}
	public void setEnddate(GregorianCalendar enddate) {
		this.enddate = enddate;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public Target getTarget() {
		return target;
	}
	public void setTarget(Target target) {
		this.target = target;
	}
	public ArrayList<Student> getStudents() {
		return students;
	}
	public void setStudents(ArrayList<Student> students) {
		this.students = students;
	}
	public Professor getProfessor() {
		return professor;
	}
	public void setProfessor(Professor professor) {
		this.professor = professor;
	}
	
	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	
	
	public Subject getMateria() {
		return materia;
	}

	public void setMateria(Subject materia) {
		this.materia = materia;
	}

	@Override
	public String toCSVString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append(titolo);
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(Utils.getStringFromDate2(startdate.getTime()));
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(Utils.getStringFromDate2(enddate.getTime()));
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(state);
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(professor.getCodeProfessor() + "_" + professor.getSurname() + " " + professor.getName());
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(materia.getName());
		sb.append(Utils.CSV_SEPARATOR);
		sb.append(target.getName());
		sb.append(Utils.CSV_SEPARATOR);
		
		return sb.toString();
	}
	@Override
	public SchoolDesk init(String csvString) {
		IUtilService dbS = DBServiceFactory.getUtilService();
		String[] data = csvString.split(Utils.CSV_SEPARATOR);
		String titolo = data[0];
		GregorianCalendar dataInizio = new GregorianCalendar();
		dataInizio.setTime(Utils.getDateFromString2(data[1]));
		GregorianCalendar dataFine = new GregorianCalendar();
		dataFine.setTime(Utils.getDateFromString2(data[2]));
		String stato = data[3];
		Professor prof = dbS.getProfessore(Integer.valueOf(data[4].split("_")[0]));
		Subject mat = dbS.getMateria(data[5]);
		Target tar = dbS.getTarget(data[6]);
		
		return new SchoolDesk(0,dataInizio,dataFine, stato, tar, new ArrayList<Student>(),prof,titolo,mat);
	}

	@Override
	public String csvHeader() {
		
		return "Titolo" + Utils.CSV_SEPARATOR + "Data-ora inizio" + Utils.CSV_SEPARATOR + "Data-ora fine" + Utils.CSV_SEPARATOR + "Stato" + Utils.CSV_SEPARATOR + "Professore (Matricola_Cognome Nome)" + Utils.CSV_SEPARATOR + "Materia" + Utils.CSV_SEPARATOR + "Target" + Utils.CSV_SEPARATOR;
	}
	
	

}
