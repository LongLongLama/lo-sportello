package backend.DBservice;

import java.util.ArrayList;

import java.util.GregorianCalendar;

import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Classe;

public interface IStudenteService {
	void registrazione(Student student,SchoolDesk sportello, String stato, String testo);
	void modificaRegistrazione(Student student,SchoolDesk sportello, String stato, String testo);
	ArrayList<SchoolDesk> getSportelli(GregorianCalendar data);
	Student ottieneStudente(String nrBadge);
	public Classe ottieniClasse(int idClasse);
	public ArrayList<SchoolDesk> getIscrizioni(int idStudente);
}
