package backend.DBservice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Subject;
import backend.classes.Target;
import backend.utils.Utils;

public class DocenteServiceImpl implements IDocenteService {
	
	private static final String DB_URL = "jdbc:mysql://localhost:3306/sportello?serverTimezone=Europe/Rome";
	private static final String DB_USER = "sportello";
	private static final String DB_PWD = "spoLic?2020";
	
	private static final String INSERT_SD = "INSERT INTO Sportello (DataInizio,DataFine,CodiceDocente,Stato,idTarget,Titolo,idMateria) VALUES (?,?,?,?,?,?,?)";
	
	private static final String UPDATE_SPORTELLO = "UPDATE Sportello SET DataInizio=?,DataFine=?,Stato=?,idTarget=?,CodiceDocente=?,Titolo=?,idMateria=? WHERE Id=?";

	private static final String SELECT_PROFESSOR = "SELECT * FROM Professor WHERE CodiceDocente=? AND Attivo = 1";
	private static final String SELECT_TARGET = "SELECT * FROM Target WHERE idTarget=?";
	private static final String DELETE_SPORTELLO = "UPDATE Sportello SET STATO='disattivo' WHERE";
	
	
	@Override
	public void aggiungiSportello(SchoolDesk sportello) {


		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(INSERT_SD);
			stmt.setString(1, Utils.getStringFromDate(sportello.getStartdate().getTime()));
			stmt.setString(2, Utils.getStringFromDate(sportello.getEnddate().getTime()));
			stmt.setInt(3, sportello.getProfessor().getCodeProfessor());
			stmt.setString(4, sportello.getState());
			stmt.setInt(5, sportello.getTarget().getId());
			stmt.setString(6, sportello.getTitolo());
			stmt.setInt(7,sportello.getMateria().getSubjcetcode());
			stmt.executeUpdate();
			
			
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
	}

	public void eliminaSportello(String[] ids) {

		String query = DELETE_SPORTELLO;
		for (String id : ids) {
			query += " Id=" + id + " OR";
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
	public void modificaSportello(SchoolDesk sportello) {
		// TODO Auto-generated method stub
		Connection conn = null;
		PreparedStatement stmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			
			conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
			stmt = conn.prepareStatement(UPDATE_SPORTELLO);
			stmt.setString(1, Utils.getStringFromDate(sportello.getStartdate().getTime()));
			stmt.setString(2, Utils.getStringFromDate(sportello.getEnddate().getTime()));
			stmt.setString(3, sportello.getState());
			stmt.setInt(4, sportello.getTarget().getId());
			stmt.setInt(5, sportello.getProfessor().getCodeProfessor());
			stmt.setString(6, sportello.getTitolo());
			stmt.setInt(7, sportello.getMateria().getSubjcetcode());
			stmt.setInt(8,sportello.getId());
			stmt.executeUpdate();
			
			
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

	
	
}
