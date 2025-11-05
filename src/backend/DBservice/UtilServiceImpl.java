package backend.DBservice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;

import backend.classes.Classe;
import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Subject;
import backend.classes.Target;
import backend.utils.Utils;

public class UtilServiceImpl implements IUtilService {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/sportello?serverTimezone=Europe/Rome";
	private static final String DB_USER = "sportello";
	private static final String DB_PWD = "spoLic?2020";


	private static final String SELECT_PROFESSORE = "SELECT * FROM Docente WHERE CodiceDocente = ? AND Attivo = 1";
	private static final String SELECT_MATERIE_PROFESSORE = "SELECT Materia.* FROM Docente, Materia, DocenteMateria "
			+ "WHERE Docente.CodiceDocente = DocenteMateria.CodiceDocente AND"
			+ " Materia.CodiceMateria = DocenteMateria.CodiceMateria AND"
			+ " Docente.CodiceDocente = ? AND Docente.Attivo = 1";
	private static final String SELECT_MATERIE = "SELECT * FROM Materia";
	private static final String SELECT_MATERIA = "SELECT * FROM Materia WHERE CodiceMateria = ?";
	private static final String SELECT_MATERIA_NOME = "SELECT * FROM Materia WHERE Nome = ?";

	private static final String SELECT_ALL_PROFESSORI = "SELECT * FROM Docente WHERE Attivo = 1 ORDER BY Cognome, Nome";
	private static final String SELECT_CORSO = "SELECT Sportello.* FROM Sportello, Docente WHERE Id = ? AND Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String SELECT_ALL_CORSI = "SELECT Sportello.* FROM Sportello, Docente WHERE Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String SELECT_CORSI_TRA_DATE = "SELECT Sportello.* FROM Docente, Sportello WHERE DataInizio >= ? AND DataInizio <= ? AND Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String SELECT_CORSI_PROF_TRA_DATE = "SELECT Sportello.* FROM Sportello, Docente WHERE DataInizio >= ? AND DataInizio <= ? AND Sportello.Stato = 'attivo' AND Sportello.CodiceDocente =? AND Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String SELECT_CORSI_MATERIA_TRA_DATE = "SELECT Sportello.* FROM Sportello, Docente WHERE Sportello.DataInizio >= ? AND Sportello.DataInizio <= ? AND Sportello.idMateria =? AND Docente.Attivo = 1 AND Sportello.CodiceDocente = Docente.CodiceDocente";
	private static final String SELECT_TARGET = "SELECT * FROM Target WHERE idTarget=?";
	private static final String SELECT_TARGET_NOME = "SELECT * FROM Target WHERE Nome=?";
	private static final String SELECT_STUDENTI_CORSO = "SELECT Studente.* FROM Sportello, Studente, SportelloStudente "
			+ "WHERE Sportello.Id = SportelloStudente.idSportello AND"
			+ " Studente.idStudente = SportelloStudente.idStudente AND"
			+ " Sportello.Id = ?";
	private static final String SELECT_ALL_TARGET = "SELECT * FROM Target";
	private static final String SELECT_ARGOMENTI_SPORTELLO = "SELECT Testo FROM SportelloStudente WHERE idSportello=? AND Stato=\"attivo\"";
	
	
	
	
	private static final String FIND_SPORTELLI = "SELECT DISTINCT Sportello.* FROM Sportello, Materia, Docente, DocenteMateria, Target WHERE "
			+ "Sportello.CodiceDocente = Docente.CodiceDocente AND "
			+ "Sportello.idTarget = Target.idTarget AND "
			+ "Docente.CodiceDocente = DocenteMateria.CodiceDocente AND "
			+ "Materia.CodiceMateria = DocenteMateria.CodiceMateria AND "
			+ "Materia.Nome LIKE ? AND "
			+ "Target.Nome LIKE ? AND "
			+ "Sportello.DataInizio >= ? AND Sportello.DataInizio <= ? AND "
			+ "Docente.Cognome LIKE ? AND "
			+ "Docente.Nome LIKE ? AND Docente.Attivo = 1";
	
	private static final String SELECT_ARGOMENTI_CORSO = "SELECT SportelloStudente.Testo FROM SportelloStudente WHERE idSportello=?";
	
	UtilServiceImpl() {}


	public ArrayList<String> getArgomentiSportello(int sportelloId) {

		ArrayList<String> ris = new ArrayList<String>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_ARGOMENTI_SPORTELLO);
			stmt.setInt(1, sportelloId);

			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				String argo = rs.getString("Testo");
				if(!ris.contains(argo)) {
					ris.add(argo);
				}
				
			}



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
		return ris;
	}
	
	
	@Override
	public Professor getProfessore(int id) {
		Professor ris = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_PROFESSORE);
			stmt.setInt(1, id);

			ResultSet rs = stmt.executeQuery();

			ArrayList<Professor> profs = parseDocenti(rs);
			if(profs.size() > 0) {
				ris = profs.get(0);
			}
			
//			if(rs.next()) {
//				int codice = rs.getInt("CodiceDocente");
//				String cognome = rs.getString("Cognome");
//				String nome = rs.getString("Nome");
//				String user = rs.getString("User");
//				String password = rs.getString("Password");
//				ArrayList<Subject> materie = getMaterieProfessore(id);
//				ris = new Professor(codice, cognome, nome, user, password, materie);
//
//			}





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
		return ris;
	}

	@Override
	public ArrayList<Subject> getMaterieProfessore(int profId) {

		ArrayList<Subject> ris = new ArrayList<Subject>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_MATERIE_PROFESSORE);
			stmt.setInt(1, profId);

			ResultSet rs = stmt.executeQuery();

			ris = parseMaterie(rs);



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
		return ris;
	}

	@Override
	public ArrayList<Subject> getAllMaterie() {

		ArrayList<Subject> ris = new ArrayList<Subject>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_MATERIE);

			ResultSet rs = stmt.executeQuery();

			ris = parseMaterie(rs);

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
		return ris;
	}

	private ArrayList<Subject> parseMaterie(ResultSet rs) {
		ArrayList<Subject> ris = new ArrayList<Subject>();
		try {
			while(rs.next()) {
				int codMat = rs.getInt("CodiceMateria");
				String nome = rs.getString("Nome");
				int oreSett = rs.getInt("MonteOreSettimana");
				int oreAnn = rs.getInt("MonteOreAnno");

				ris.add(new Subject(codMat, nome, oreSett, oreAnn));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ris;
	}
	
	//restituisce una materia dato un id
	@Override
	public Subject getMateria(int materiaId) {
		// TODO Auto-generated method stub
		Subject m = null;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_MATERIA);
			stmt.setInt(1, materiaId);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				int codMat = rs.getInt("CodiceMateria");
				String nome = rs.getString("Nome");
				int oreSett = rs.getInt("MonteOreSettimana");
				int oreAnn = rs.getInt("MonteOreAnno");
				
				m = new Subject(codMat, nome,oreSett,oreAnn);

			}	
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
		return m;
	}


	@Override
	public SchoolDesk getCorso(int id) {
		// TODO Auto-generated method stub
		SchoolDesk ris = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_CORSO);
			stmt.setInt(1, id);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target target = getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = getStudenti(id);
				Professor prof = getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject materia = getMateria(rs.getInt("idMateria"));
				
				ris = new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia);
			}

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
		return ris;
	}


	@Override
	public Target getTarget(int targetId) {
		// TODO Auto-generated method stub
		Target t = null;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_TARGET);
			stmt.setInt(1, targetId);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				int code = rs.getInt("idTarget");				
				String nome = rs.getString("Nome");
				t = new Target(code, nome);

			}	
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
		return t;
	}

	private ArrayList<Student> parseStudenti(ResultSet rs) {
		ArrayList<Student> ris = new ArrayList<Student>();
		try {
			while(rs.next()) {
				int idStud = rs.getInt("idStudente");
				String nrBadge = rs.getString("NrBadge");
				String cognome = rs.getString("Cognome");
				String nome = rs.getString("Nome");
				int idClasse = rs.getInt("idClasse");
				Classe classe = getClasse(idClasse);

				ris.add(new Student(idStud, nrBadge, nome, cognome, classe));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ris;
	}

	private Classe getClasse(int idClasse) {
		return null;

	}


	@Override
	public ArrayList<Student> getStudenti(int corsoId) {
		// TODO Auto-generated method stub
		ArrayList<Student> ris = new ArrayList<Student>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_STUDENTI_CORSO);
			stmt.setInt(1, corsoId);

			ResultSet rs = stmt.executeQuery();

			ris = parseStudenti(rs);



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
		return ris;
	}


	@Override
	public ArrayList<Professor> getAllProfessori() {

		ArrayList<Professor> prof = new ArrayList<Professor>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_ALL_PROFESSORI);

			ResultSet rs = stmt.executeQuery();

			prof = parseDocenti(rs);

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
		return prof;

	}

	ArrayList<Professor> parseDocenti(ResultSet rs) {
		ArrayList<Professor> ris = new ArrayList<Professor>();
		try {
			while(rs.next()) {
				int codice = rs.getInt("CodiceDocente");
				String cognome = rs.getString("Cognome");
				String nome = rs.getString("Nome");
				String user = rs.getString("User");
				String password = rs.getString("Password");
				boolean attivo = rs.getBoolean("Attivo");
				ArrayList<Subject> materie = getMaterieProfessore(codice);
				ris.add(new Professor(codice, cognome, nome, user, password, attivo, materie));				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ris;
	}


	@Override
	public ArrayList<Target> getArrayTarget() {

			ArrayList<Target> ris = new ArrayList<Target>();

			Connection conn = null;
			PreparedStatement stmt = null;

			try {
				Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

				conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
				stmt = conn.prepareStatement(SELECT_ALL_TARGET);

				ResultSet rs = stmt.executeQuery();

				ris = parseTarget(rs);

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
			return ris;
		}
	
	private ArrayList<Target> parseTarget(ResultSet rs) {
		ArrayList<Target> ris = new ArrayList<Target>();
		try {
			while(rs.next()) {
				int idT = rs.getInt("IdTarget");
				String nome = rs.getString("Nome");
				ris.add(new Target(idT, nome));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ris;
	}


	@Override
	public ArrayList<SchoolDesk> getAllCorsi() {
		ArrayList<SchoolDesk> ris = new ArrayList<SchoolDesk>();
		
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_ALL_CORSI);

			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				int id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target target = getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = getStudenti(id);
				Professor prof = getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject materia = getMateria(rs.getInt("idMateria"));
				ris.add(new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia));
			}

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
		return ris;
	}


	@Override
	public SchoolDesk getCorsiTraDate(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ArrayList<SchoolDesk> getCorsiTraDate(Date inizio, Date fine) {
		// TODO Auto-generated method stub
		ArrayList<SchoolDesk> ris = new ArrayList();
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_CORSI_TRA_DATE);
			stmt.setString(1, Utils.getStringFromDate(inizio));
			stmt.setString(2, Utils.getStringFromDate(fine));
			
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target target = getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = getStudenti(id);
				Professor prof = getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject materia = getMateria(rs.getInt("idMateria"));
				ris.add(new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia));
			}
			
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
		return ris;
	}
	
	public ArrayList<SchoolDesk> getCorsiProfTraDate(Date inizio, Date fine, int docente) {
		// TODO Auto-generated method stub
		ArrayList<SchoolDesk> ris = new ArrayList<SchoolDesk>();
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_CORSI_PROF_TRA_DATE);
			stmt.setString(1, Utils.getStringFromDate(inizio));
			stmt.setString(2, Utils.getStringFromDate(fine));
			stmt.setInt(3, docente);
			
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target target = getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = getStudenti(id);
				Professor prof = getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject materia = getMateria(rs.getInt("idMateria"));
				ris.add(new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia));
			}
			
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
		return ris;
	}


	@Override
	public ArrayList<SchoolDesk> findSportelli(String materia, String target, Date[] date, String prof) {
		ArrayList<SchoolDesk> ris = new ArrayList<SchoolDesk>();
		
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(FIND_SPORTELLI);
			
			String[] datevere = Utils.getStringFromDate3(date);
			String datainizio=null;
			String datafine=null;
			datainizio=datevere[0];
			datafine=datevere[1];
			//cosi � giusto
			
			
			
			
			
			
			
			String cognome ="";
			String nome ="";
			if(prof.contains("_")) {
				String[] prof_parts = prof.split("_");
				cognome = prof_parts[0];
			    nome = prof_parts[1];
			}
			else
			{
				cognome="";
				nome="";
			}
			
			
			if(materia.equals("")) {
				stmt.setString(1, "%");
			}
			else {
				stmt.setString(1, materia);
			}
			
			if(target.equals("")) {
				stmt.setString(2, "%");
			}
			else {
				stmt.setString(2, target);
			}
			
			
			stmt.setString(3,datainizio);
			
			stmt.setString(4,datafine);
			
			
			if(cognome.equals("")) {
				stmt.setString(5, "%");
			}
			else {
				stmt.setString(5, cognome);
			}
			
			if(cognome.equals("")) {
				stmt.setString(6, "%");
			}
			else {
				stmt.setString(6, nome);
			}
			
			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				int id = rs.getInt("Id");
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
				String stato = rs.getString("Stato");
				Target targetObj = getTarget(rs.getInt("idTarget"));
				ArrayList<Student> studenti = getStudenti(id);
				Professor profObj = getProfessore(rs.getInt("codiceDocente"));
				String titolo = rs.getString("Titolo");
				Subject mat = getMateria(rs.getInt("idMateria"));
				
				ris.add(new SchoolDesk(id,dataInizio, dataFine, stato,targetObj, studenti,profObj,titolo,mat));
			}
			
			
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
		
		
		return ris;
	}


	@Override
	public ArrayList<String> getArgomentiCorso(int idCorso) {
		ArrayList<String> ris = new ArrayList<String>();

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_ARGOMENTI_SPORTELLO);
			stmt.setInt(1, idCorso);

			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				String argo = rs.getString("Testo");
				if(!ris.contains(argo)) {
					ris.add(argo);
				}
				
			}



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
		return ris;
	}


	@Override
	public Subject getMateria(String nomeMateria) {
		Subject m = null;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_MATERIA_NOME);
			stmt.setString(1, nomeMateria);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				int codMat = rs.getInt("CodiceMateria");
				String nome = rs.getString("Nome");
				int oreSett = rs.getInt("MonteOreSettimana");
				int oreAnn = rs.getInt("MonteOreAnno");
				
				m = new Subject(codMat, nome,oreSett,oreAnn);

			}	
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
		return m;
	}


	@Override
	public Target getTarget(String nome) {
		// TODO Auto-generated method stub
				Target t = null;
				Connection conn = null;
				PreparedStatement stmt = null;

				try {
					Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

					conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
					stmt = conn.prepareStatement(SELECT_TARGET_NOME);
					stmt.setString(1, nome);

					ResultSet rs = stmt.executeQuery();

					if(rs.next()) {
						int code = rs.getInt("idTarget");				
						String name = rs.getString("Nome");
						t = new Target(code, name);

					}	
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
				return t;
	}


	@Override
	public ArrayList<SchoolDesk> getCorsiMateriaTraDate(Date inizio, Date fine, int materiaID) {
		// TODO Auto-generated method stub
				ArrayList<SchoolDesk> ris = new ArrayList<SchoolDesk>();
				
				Connection conn = null;
				PreparedStatement stmt = null;
				
				try {
					Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
					
					conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
					stmt = conn.prepareStatement(SELECT_CORSI_MATERIA_TRA_DATE);
					stmt.setDate(1, new java.sql.Date (inizio.getTime()));
					stmt.setDate(2, new java.sql.Date (fine.getTime()));
					stmt.setInt(3, materiaID);
					
					ResultSet rs = stmt.executeQuery();
					
					while(rs.next()) {
						int id = rs.getInt("Id");
						GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
						dataInizio.setTime(Utils.getDateFromString(rs.getString("DataInizio")));
						GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
						dataFine.setTime(Utils.getDateFromString(rs.getString("DataFine")));
						String stato = rs.getString("Stato");
						Target target = getTarget(rs.getInt("idTarget"));
						ArrayList<Student> studenti = getStudenti(id);
						Professor prof = getProfessore(rs.getInt("codiceDocente"));
						String titolo = rs.getString("Titolo");
						Subject materia = getMateria(rs.getInt("idMateria"));
						ris.add(new SchoolDesk(id,dataInizio, dataFine, stato,target, studenti,prof,titolo,materia));
					}
					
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
				return ris;
	}



	
}

