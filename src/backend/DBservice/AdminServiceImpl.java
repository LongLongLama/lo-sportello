package backend.DBservice;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Subject;
import backend.classes.Target;
import backend.service.FileServiceFactory;
import backend.service.IFileService;
import backend.utils.Utils;
import backend.classes.Amministratore;

public class AdminServiceImpl implements IAdminService {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/sportello?serverTimezone=Europe/Rome";
	private static final String DB_USER = "sportello";
	private static final String DB_PWD = "spoLic?2020";

	private static final String INSERT_DOC = "INSERT INTO Docente (Cognome,Nome,User,Password,Attivo) VALUES (?,?,?,?,?)";
	private static final String MOD_DOC = "UPDATE Docente SET Cognome=?, Nome=? WHERE CodiceDocente=?";
	private static final String RIMUOVI_MATERIE_PROF = "DELETE FROM DocenteMateria WHERE CodiceDocente=?";
	private static final String ASSOCIA_MATERIE_PROF = "INSERT INTO DocenteMateria (CodiceDocente, CodiceMateria) VALUE(?,?)";
	private static final String SELECT_LAST_PROF_CODE = "SELECT Docente.CodiceDocente AS Codice FROM Docente WHERE Cognome=? AND Nome=? ORDER BY TMS DESC";
	private static final String INSERT_STUD = "INSERT INTO Studente (idStudente, NrBadge, Cognome, Nome, idClasse) VALUES (?,?,?,?,?)";
	private static final String SELECT_ALL_SPORTELLO = "SELECT Sportello.* FROM Sportello, Docente WHERE Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String CREATE_ASSOCIATION = " INSERT INTO DocenteMateria (CodiceDocente,CodiceMateria) VALUES (?,?)";
	private static final String DELETE_STUDENTS_FROM_SCHOOLDESK = "DELETE FROM SportelloStudente WHERE idSportello=? AND";
	private static final String DELETE_DOCS = "UPDATE Docente SET Attivo = 0 WHERE";

	private static final String GET_ID_CLASSE = "SELECT IdClasse FROM Classe WHERE Descrizione = ?";

	private static final String SELECT_PROFESSOR = "SELECT * FROM Professor WHERE CodiceDocente=?";
	private static final String SELECT_TARGET = "SELECT * FROM Target WHERE idTarget=?";
//	private static final String SELECT_AMMINISTRATOR = "SELECT * FROM AdminAccounts WHERE User =? and Password =?";
	private static final String SELECT_AMMINISTRATOR = "SELECT * FROM AdminAccounts WHERE User =?";
	
	private static final String SELECT_CORSI = "SELECT * FROM Sportello WHERE";
	private static final String SELECT_PROFESSORI = "SELECT * FROM Docente WHERE";

	UtilServiceImpl uSI = new UtilServiceImpl();

	@Override
	public void aggiungiDocente(Professor docente) {
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(INSERT_DOC);
			stmt.setString(1, docente.getSurname());
			stmt.setString(2, docente.getName());
			stmt.setString(3, docente.getUser());
			stmt.setString(4, docente.getPassword());
			stmt.setBoolean(5, !docente.isAttivo());

			stmt.executeUpdate();

			docente.setCodeProfessor(getLastAddedProfCodeMatch(docente));
			
			aggiornaMaterieProf(docente, docente.getSubjects());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	private int getLastAddedProfCodeMatch(Professor prof) {
		int codice = 0;
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_LAST_PROF_CODE);
			stmt.setString(1, prof.getSurname());
			stmt.setString(2, prof.getName());

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				codice = rs.getInt("Codice");
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return codice;
	}

	@Override
	public void modificaDocente(Professor docente) {
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(MOD_DOC);
			stmt.setString(1, docente.getSurname());
			stmt.setString(2, docente.getName());
			stmt.setInt(3, docente.getCodeProfessor());

			stmt.executeUpdate();

			aggiornaMaterieProf(docente, docente.getSubjects());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	private void aggiornaMaterieProf(Professor prof, ArrayList<Subject> mat) {
		Connection conn = null;
		PreparedStatement stmt = null;
		PreparedStatement stmt1 = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(RIMUOVI_MATERIE_PROF);
			stmt.setInt(1, prof.getCodeProfessor());
			stmt.executeUpdate();

			for (Subject sub : mat) {
				creaAssociazioni(prof, sub);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt1 != null) {
				try {
					stmt1.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public void creaAssociazioni(Professor docente, Subject materia) {
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(CREATE_ASSOCIATION);
			stmt.setInt(1, docente.getCodeProfessor());
			stmt.setInt(2, materia.getSubjcetcode());

			stmt.executeUpdate();

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	private ArrayList<SchoolDesk> selectSportelli() {
		ArrayList<SchoolDesk> ris = new ArrayList<SchoolDesk>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_ALL_SPORTELLO);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("Id");
				Date dat = Utils.getDateFromString(rs.getString("DataInizio"));
				GregorianCalendar DataInizio = (GregorianCalendar) Calendar.getInstance();
				DataInizio.setTime(dat);

				Date datt = Utils.getDateFromString(rs.getString("DataFine"));
				GregorianCalendar DataFine = (GregorianCalendar) Calendar.getInstance();
				DataFine.setTime(datt);

				int codProfessor = rs.getInt("CodiceStudente");
				Professor professor = selectProfessor(codProfessor);

				String state = rs.getString("Stato");

				int codTarget = rs.getInt("idTarget");
				Target target = selectTarget(codTarget);

				ArrayList<Student> studenti = new ArrayList<Student>();
				String titolo = rs.getString("Titolo");

				int materia = rs.getInt("idMateria");
				Subject m = uSI.getMateria(materia);
				SchoolDesk sportello = new SchoolDesk(id, DataInizio, DataFine, state, target, studenti, professor,
						titolo, m);
				ris.add(sportello);

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

		return ris;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void importaStudenti(File f) {
//		IFileService fs = FileServiceFactory.getFileService();
//		Connection conn = null;
//		PreparedStatement stmt = null;
//		try {
//			ArrayList<Student> stus = (ArrayList<Student>) fs.importa(f, Student.class);
//			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
//
//			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
//			/*
//			 * 1 - piglio uno studente da stus
//			 * 2 - prendo la desccrizioneClasse dallo studente
//			 * 3 - recupero da db l'idclasse corrispondente alla dscriziopne
//			 * 4 - assegno l'id classe allo studente
//			 */
//			for(Student s: stus) {
//				stmt = conn.prepareStatement(INSERT_STUD);
//				stmt.setInt(1, s.getId());
//				stmt.setString(2, s.getNrBadge());
//				stmt.setString(3, s.getSurname());
//				stmt.setString(4, s.getName());
//				stmt.setInt(5, getIDClasse(s.getDescrizioneClasse()));
//			}
//
//		} catch (IOException | InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		finally {
//			if(conn != null) {
//				try {
//					conn.close();
//				} catch (SQLException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//			if(stmt != null) {
//				try {
//					stmt.close();
//				} catch (SQLException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//		}

	}

	private int getIDClasse(String descrizione) {
		int id = 0;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(GET_ID_CLASSE);
			stmt.setString(1, descrizione);

			ResultSet rs = stmt.executeQuery();
			if (rs.next()) {
				id = rs.getInt("IdClasse");
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return id;
	}

	private Professor selectProfessor(int codice) {

		Professor p = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_PROFESSOR);
			stmt.setInt(1, codice);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				int code = rs.getInt("CodiceStudente");
				String cognome = rs.getString("Cognome");
				String nome = rs.getString("Nome");
				String user = rs.getString("User");
				String pwd = rs.getString("Password");
				boolean attivo = rs.getBoolean("Attivo");

				p = new Professor(code, cognome, nome, user, pwd, attivo, new ArrayList<Subject>());

			}

		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

		return p;
	}

	private Target selectTarget(int id) {
		Target t = null;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_TARGET);
			stmt.setInt(1, id);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				int code = rs.getInt("idTarget");
				String nome = rs.getString("Nome");

				t = new Target(code, nome);

			}

		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return t;
	}

	@Override
	public Amministratore controllo(String username, String password) {

		Amministratore a = null;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_AMMINISTRATOR);
			stmt.setString(1, username);
//			stmt.setString(2, password);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				String usernameI = rs.getString("User");
				
				String passwordI = rs.getString("Password");
				
				boolean attivo = rs.getBoolean("Active");
				if(usernameI.equals(username) && passwordI.equals(password)) {
					a = new Amministratore(usernameI, passwordI, attivo);
				}
				

			}

		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return a;
	}

	@Override
	public void importaDocenti(InputStream daServlet) throws Exception {
		IFileService fileS = FileServiceFactory.getFileService();

		@SuppressWarnings("unchecked")
		ArrayList<Professor> profs;
		try {
			profs = (ArrayList<Professor>) fileS.importa(daServlet, Professor.class);
			for (Professor prof : profs) {
				aggiungiDocente(prof);
			}
		} catch (Exception e) {
			throw e;
		}
		

	}

	@Override
	public void importaSportelli(InputStream daServlet) throws Exception {
		IFileService fileS = FileServiceFactory.getFileService();
		IDocenteService docS = DBServiceFactory.getDocenteService();

		ArrayList<SchoolDesk> spos;
		try {
			spos = (ArrayList<SchoolDesk>) fileS.importa(daServlet, SchoolDesk.class);
			for (SchoolDesk spo : spos) {
				docS.aggiungiSportello(spo);
			}
		} catch (Exception e) {
			throw e;
		}
		

	}

	

	@Override
	public void deleteStudentFromSchooldesk(String idSport, String[] idStud) {
		String query = DELETE_STUDENTS_FROM_SCHOOLDESK;
		for (String id : idStud) {
			query += " idStudente=" + id + " OR";
		}

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(query.substring(0, query.length()-3));
			stmt.setString(1, idSport);
			
			stmt.executeUpdate();

		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	@Override
	public void deleteDocente(String[] idDoc) {
		String query = DELETE_DOCS;
		for (String id : idDoc) {
			query += " CodiceDocente=" + id + " OR";
		}

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(query.substring(0, query.length()-3));
			
			stmt.executeUpdate();

		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}


	@Override
	public ByteArrayOutputStream esportaSportelli(String[] idSportelli) {
		
		ByteArrayOutputStream finalResult = null;
		
		ArrayList<SchoolDesk> corsi = new ArrayList<SchoolDesk>();
		
		String query = SELECT_CORSI;
		for(String id: idSportelli) {
			query += " Id=" + id + " OR";
		}
		query = query.substring(0, query.length()-3);
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(query);
			
			UtilServiceImpl us = (UtilServiceImpl) DBServiceFactory.getUtilService();
			
			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				int id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target target = us.getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = us.getStudenti(id);
				Professor prof = us.getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject materia = us.getMateria(rs.getInt("idMateria"));
				
				corsi.add(new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia));
			}
			
			IFileService fileService = FileServiceFactory.getFileService();
			
			finalResult = fileService.esporta(corsi);
			
		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
			
				}
			}
			
			if(stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return finalResult;
	}

	@Override
	public ByteArrayOutputStream esportaDocenti(String[] idDocenti) {
		ByteArrayOutputStream finalResult = null;
		
		ArrayList<Professor> prof = new ArrayList<Professor>();
		
		String query = SELECT_PROFESSORI;
		for(String id: idDocenti) {
			query += " CodiceDocente=" + id + " OR";
		}
		query = query.substring(0, query.length()-3);
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(query);
			
			UtilServiceImpl us = (UtilServiceImpl) DBServiceFactory.getUtilService();
			
			ResultSet rs = stmt.executeQuery();

			prof = us.parseDocenti(rs);
			
			IFileService fileService = FileServiceFactory.getFileService();
			
			finalResult = fileService.esporta(prof);
			
		} catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
			
				}
			}
			
			if(stmt != null) {
				try {
					stmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return finalResult;
	}

}
