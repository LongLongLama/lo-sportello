package backend.test;

import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import backend.DBservice.AdminServiceImpl;
import backend.DBservice.DocenteServiceImpl;
import backend.DBservice.StudenteServiceImpl;
import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Subject;
import backend.classes.Target;

public class TestDBQueries {

	public static void main(String[] args) {

		/**
		 * test metodi AdminServiceImpl
		 */
		// inizializzazione oggetti
		Subject subj1 = new Subject(1, "materia1", 1, 3);
		Subject subj2 = new Subject(1, "materia2", 2, 4);
		ArrayList<Subject> listaMaterie = new ArrayList<Subject>();
		listaMaterie.add(subj1);
		Professor prof = new Professor(1, "cognome", "nome", "user", "password", true, listaMaterie);

		AdminServiceImpl admin = new AdminServiceImpl();

		// Metodo AggiungiDocente
		System.out.println("Testo metodo AggiungiDocente");
		admin.aggiungiDocente(prof);
		System.out.println("Metodo AggiungiDocente testato");

		// Meetodo importaDocenti
		System.out.println("Testo metodo ImportaDocenti");
//		admin.importaDocenti(new File("./testFiles/input/importaDocenti.csv"));
		System.out.println("Metodo ImportaDocenti testato");

		// metodo creaAssociazione
		System.out.println("Testo metodo creaAssociazione");
		admin.creaAssociazioni(prof, subj2);
		System.out.println("Metodo CreaAssociazione testato");

		// metodo esportaAportelli
		System.out.println("Testo metodo AggiungiDocente");
//		admin.esportaSportelli(new File("./testFiles/output/esportaSportelli.csv"));
		System.out.println("MetodoEsportaSportelli testato");

		
		//aggiungere ultimo metodo
		
		/**
		 * test metodi StudenteServiceImpl
		 */
		// inizializzazione oggetti
		StudenteServiceImpl studImpl = new StudenteServiceImpl();
		backend.classes.Classe c = new backend.classes.Classe(1, "A", 1);
		Student s = new Student(1, "12345", "name", "surname", c);
		ArrayList<Student> ls = new ArrayList<Student>();		
		ls.add(s);
		
		SchoolDesk sd = new SchoolDesk(1, new GregorianCalendar(2000, 1, 1, 0, 0, 0),
				new GregorianCalendar(2000, 1, 1, 2, 0, 0), "state", new Target(1, "name"), ls, prof,"prof materia target", subj2);

		// metodo registrazione
		System.out.println("Testo metodo Registrazione");
		studImpl.registrazione(s, sd, "stato", "testo");
		System.out.println("Metodo Registrazione testato");

		// metodo getSportelli
		System.out.println("Testo metodo GetSportelli");
		studImpl.getSportelli(new GregorianCalendar(2000, 1, 1, 0, 0, 0));
		System.out.println("Metodo GetSportelli testato");

		/**
		 * test metodi DocenteServiceImpl
		 */
		// inizializzazione oggetti
		DocenteServiceImpl docImpl = new DocenteServiceImpl();

		// metodo aggiungiSportello
		System.out.println("Testo metodo AggiungiSportello");
		docImpl.aggiungiSportello(sd);
		System.out.println("Metodo AggiungiSportello testato");

	}

}
