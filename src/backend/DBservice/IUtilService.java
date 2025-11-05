
package backend.DBservice;

import java.util.ArrayList;
import java.util.Date;

import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Subject;
import backend.classes.Target;

public interface IUtilService {
	
	Professor getProfessore(int id);
	ArrayList<Subject> getMaterieProfessore(int profId);
	ArrayList<Subject> getAllMaterie();
	ArrayList<Professor> getAllProfessori();
	ArrayList<SchoolDesk> getAllCorsi();
	
	SchoolDesk getCorso(int id);
	Target getTarget(int targetId);
	Target getTarget(String nome);
	ArrayList<Student> getStudenti(int corsoId);
	ArrayList<Target> getArrayTarget(); //prende tutti i target (SELECT_ALL)
	
	SchoolDesk getCorsiTraDate(int id);
	ArrayList<SchoolDesk> getCorsiTraDate(Date inizio, Date fine);
	ArrayList<SchoolDesk> getCorsiProfTraDate(Date inizio, Date fine, int docente);
	ArrayList<SchoolDesk> getCorsiMateriaTraDate(Date inizio, Date fine, int materia);
	
	ArrayList<SchoolDesk> findSportelli(String materia, String target, Date[] date, String prof);
	Subject getMateria(int materiaId);
	Subject getMateria(String nomeMateria);

	ArrayList<String> getArgomentiCorso(int idCorso);
	
}
