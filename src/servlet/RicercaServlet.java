package servlet;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import backend.utils.*;
import backend.DBservice.*;

/**
 * Servlet implementation class RicercaServlet
 */
@WebServlet("/RicercaServlet")
public class RicercaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public RicercaServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) {
		// il parametro query è comune sia alla ricerca semplice che a quella avanzata
		
		//se si stanno cercano sportelli per l'esportazione in csv lo registro nella sessione
		if(request.getParameter("csvExport") != null) {
			if(request.getParameter("csvExport").equals("true")) {
				request.getSession().setAttribute("csvExport", true);
			}
		}

		DBServiceFactory db = new DBServiceFactory();
		String materia = request.getParameter("materia");
		String target = request.getParameter("target");
		// professore con cognome e nome
		String professore = request.getParameter("professore");

		String data = request.getParameter("datePicker");

		Date[] datevere = Utils.getDateFromStringGap(data);

		HttpSession s = request.getSession();
		s.setAttribute("Sportelli",
				DBServiceFactory.getUtilService().findSportelli(materia, target, datevere, professore));
		try {
			response.sendRedirect("risultatiRicerca.jsp");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
