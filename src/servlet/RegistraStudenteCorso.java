package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IStudenteService;
import backend.DBservice.IUtilService;
import backend.classes.SchoolDesk;
import backend.classes.Student;

/**
 * Servlet implementation class RegistraStudenteCorso
 */
@WebServlet("/RegistraStudenteCorso")
public class RegistraStudenteCorso extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public RegistraStudenteCorso() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		Student studente = (Student) request.getSession().getAttribute("nrBadge");
		if(studente != null) {
			int corsoID = 0;
			try {
				corsoID = Integer.valueOf(request.getParameter("corsoID"));
			}
			catch(Exception e) {
				corsoID = Integer.valueOf((String) request.getSession().getAttribute("idCorso"));
			}

			System.out.println(corsoID);
			IStudenteService studService = DBServiceFactory.getStudenteService();
			IUtilService utilService = DBServiceFactory.getUtilService();
			SchoolDesk sportello = utilService.getCorso(corsoID);
			Date inizioSportello = sportello.getStartdate().getTime();
			long diff = inizioSportello.getTime() - Calendar.getInstance().getTime().getTime();

			int diffDays = (int) (diff / (24 * 60 * 60 * 1000));
			if(diffDays >= 2) {
				String stato = request.getParameter("stato");
				if(stato == null) {
					stato = "attivo";
				}
				String argomenti = request.getParameter("argomenti");
				if(argomenti == null) {
					argomenti = (String) request.getSession().getAttribute("argomenti"); 
				}
				studService.registrazione(studente, sportello, stato, argomenti);

				try {
					response.sendRedirect("mostraMessaggi.jsp?messaggio=Prenotazione effettuata correttamente&location=./PaginaStudente.jsp");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			else {
				try {
					response.sendRedirect("mostraMessaggi.jsp?messaggio=Prenotazione allo sportello non riuscita (controlla se sei ancora in tempo per iscriverti)&location=./PaginaStudente.jsp");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}


		}
		else {
			request.getSession().setAttribute("idCorso", request.getParameter("corsoID"));
			request.getSession().setAttribute("argomenti", request.getParameter("argomenti"));
			try {
				if(request.getParameter("link") != null) {
					response.sendRedirect("./LoginStudent.jsp?link=" + request.getParameter("link"));
				}
				else {
					response.sendRedirect("./LoginStudent.jsp");
				}

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);
	}

}
