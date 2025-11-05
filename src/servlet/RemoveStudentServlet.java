package servlet;

import java.io.IOException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.classes.Amministratore;
import backend.classes.SchoolDesk;

import backend.classes.Student;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/RemoveStudentServlet")
public class RemoveStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static final String DB_URL = "jdbc:mysql://localhost:3306/sportello?serverTimezone=Europe/Rome";
	private static final String DB_USER = "sportello";
	private static final String DB_PWD = "spoLic?2020";

	private static final String DISISCRIVITI = "DELETE FROM SportelloStudente WHERE"
			+ " SportelloStudente.idSportello = ? AND" + " SportelloStudente.idStudente = ?";

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public RemoveStudentServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		Amministratore admin = (Amministratore) request.getSession().getAttribute("Admin");
		Student stud = (Student) request.getSession().getAttribute("nrBadge");
		if (admin != null || (stud != null && stud.getId() == Integer.parseInt(request.getParameter("studente")))) {
				Connection conn = null;
				PreparedStatement stmt = null;

				try {
					Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

					conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
					stmt = conn.prepareStatement(DISISCRIVITI);
					stmt.setInt(1, Integer.parseInt(request.getParameter("sportello")));
					stmt.setInt(2, Integer.parseInt(request.getParameter("studente")));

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
				
				if(admin != null) {
					response.sendRedirect("ProfessoreHome.jsp?id=" + request.getParameter("docente"));
				}
				else if(stud != null) {
					response.sendRedirect("PaginaStudente.jsp");
				}

		} else {
			
			response.sendRedirect("HomePage.jsp");

		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
