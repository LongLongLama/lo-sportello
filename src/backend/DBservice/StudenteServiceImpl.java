package backend.DBservice;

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
import backend.utils.Utils;
import backend.DBservice.UtilServiceImpl;
import backend.classes.Classe;

public class StudenteServiceImpl implements IStudenteService {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/sportello?serverTimezone=Europe/Rome";
	private static final String DB_USER = "sportello";
	private static final String DB_PWD = "spoLic?2020";

	private static final String REGISTRA_STUD_SPO = "INSERT INTO SportelloStudente (idSportello,idStudente,Stato,Testo) VALUES (?,?,?,?)";
	private static final String MODIFICA_REGISTRAZIONE = "UPDATE SportelloStudente SET Stato = ?, Testo = ? WHERE idSportello = ? idStudente = ?";
	private static final String SELECT_STUDSPORTELLI =  "SELECT * FROM Sportello WHERE DataInizio=?";
	private static final String SELECT_STUDISCRITTO =  "SELECT * FROM Sportello, SportelloStudente WHERE SportelloStudente.idStudente=? AND SportelloStudente.idSportello=Sportello.Id AND Sportello.Stato = 'attivo'";

	private static final String SELECT_PROFESSOR = "SELECT * FROM Docente WHERE CodiceDocente=? AND Attivo = 1";
	private static final String SELECT_TARGET = "SELECT * FROM Target WHERE idTarget=?";
	private static final String SELECT_STUDENT =" SELECT * FROM Studente where NrBadge = ?";
	private static final String SELECT_CLASS =" SELECT * FROM Classe where IdClasse = ?";

	UtilServiceImpl uSI = new UtilServiceImpl();
	public void registrazione(Student student, SchoolDesk sportello, String stato, String testo) {
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(REGISTRA_STUD_SPO);
			stmt.setInt(1, sportello.getId());
			stmt.setInt(2, student.getId());
			stmt.setString(3, stato);
			stmt.setString(4, testo);
			
			
			stmt.executeUpdate();

		} catch (Exception e) {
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

			if(rs.next()) {
				String cognome = rs.getString("Cognome");
				String nome = rs.getString("Nome");
				String user = rs.getString("User");
				String pwd = rs.getString("Password");
				boolean attivo = rs.getBoolean("Attivo");
				
				
				p = new Professor(codice, cognome, nome, user, pwd, attivo, new ArrayList<Subject>());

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

	@Override
	public ArrayList<SchoolDesk> getSportelli(GregorianCalendar data) {
		// TODO Auto-generated method stub
		ArrayList<SchoolDesk> sportelli = new ArrayList<SchoolDesk>();

		Professor p = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_STUDSPORTELLI);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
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
				
				String titolo = rs.getString("Titolo");

				ArrayList<Student> studenti = new ArrayList<Student>();


				Subject materia = uSI.getMateria(rs.getInt("idMateria"));
				

				SchoolDesk sportello = new SchoolDesk(id, DataInizio,DataFine,state,target,studenti,professor,titolo,materia);
				sportelli.add(sportello);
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

		return sportelli;
	}
	
	@Override
	public void modificaRegistrazione(Student student, SchoolDesk sportello, String stato, String testo) {
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(MODIFICA_REGISTRAZIONE);
			stmt.setString(1, stato);
			stmt.setString(2, testo);
			stmt.setInt(3, sportello.getId());
			stmt.setInt(4, student.getId());
			
			
			
			stmt.executeUpdate();

		} catch (Exception e) {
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
		
	}
	@Override
	public Student ottieneStudente(String nrBadge) {
		// TODO Auto-generated method stub
		Student s = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_STUDENT);
			stmt.setString(1, nrBadge);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				int code = rs.getInt("idStudente");
				nrBadge = rs.getString("NrBadge");
				String cognome = rs.getString("Cognome");
				String nome = rs.getString("Nome");
				
				int idClasse = rs.getInt("IdClasse");
				
				Classe c =ottieniClasse(idClasse);
				
				s = new Student(code,nrBadge,nome,cognome,c,"descrizione");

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

		return s;
	}
	@Override
	public Classe ottieniClasse(int idClasse) {
		// TODO Auto-generated method stub
		Classe c = null;

		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(SELECT_CLASS);
			stmt.setInt(1,idClasse);

			ResultSet rs = stmt.executeQuery();

			if(rs.next()) {
				int code = rs.getInt("idClasse");
				int anno = rs.getInt("Anno");
				String sezione = rs.getString("Sezione");
				String descrizione = rs.getString("Descrizione");
				
				c= new Classe(code,sezione,anno);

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

		return c;
	}
	
	public ArrayList<SchoolDesk> getIscrizioni(int idStudente) {
		
		ArrayList<SchoolDesk> list = new ArrayList<SchoolDesk>();
		UtilServiceImpl utils = new UtilServiceImpl();
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			
			stmt = conn.prepareStatement(SELECT_STUDISCRITTO);
			stmt.setInt(1, idStudente);
			ResultSet res = stmt.executeQuery();
			while(res.next()) {
				GregorianCalendar dataInizio = (GregorianCalendar) GregorianCalendar.getInstance();
				dataInizio.setTime(Utils.getDateFromString(res.getString("DataInizio")));
				GregorianCalendar dataFine = (GregorianCalendar) GregorianCalendar.getInstance();
				dataFine.setTime(Utils.getDateFromString(res.getString("DataFine")));
				list.add(new SchoolDesk(res.getInt("Id"), dataInizio, dataFine, res.getString("Stato"), selectTarget(res.getInt("idTarget")), utils.getStudenti(res.getInt("Id")), selectProfessor(res.getInt("CodiceDocente")), res.getString("Titolo"), uSI.getMateria(res.getInt("idMateria"))));
			}
		} catch (Exception e) {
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
		return list;
	}
}
