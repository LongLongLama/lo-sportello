package backend.DBservice;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.GregorianCalendar;

import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Subject;
import backend.classes.Amministratore;

public interface IAdminService {
	void aggiungiDocente(Professor docente);
	void modificaDocente(Professor docente);
	void importaDocenti(InputStream daServlet) throws Exception;
	void importaSportelli(InputStream daServlet) throws Exception;
	void creaAssociazioni(Professor docente,Subject materia);
	ByteArrayOutputStream esportaDocenti(String[] idDocenti);
	
	
	ByteArrayOutputStream esportaSportelli(String[] idSportelli);
	void importaStudenti(File f);
	Amministratore controllo(String username, String password);
	void deleteStudentFromSchooldesk(String idSPort, String [] idStud);
	void deleteDocente(String[] idDoc);
	
	
}
