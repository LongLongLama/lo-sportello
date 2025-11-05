package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.DocenteServiceImpl;
import backend.DBservice.IUtilService;

/**
 * Servlet implementation class EliminaSportelloServlet
 */
@WebServlet("/EliminaSportelloServlet")
public class EliminaSportelloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EliminaSportelloServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//qua deve eliminare lo sportello
		if(request.getSession().getAttribute("Admin")!=null)
		{
			DocenteServiceImpl dbS = (DocenteServiceImpl) DBServiceFactory.getDocenteService();
			response.getWriter().write("Gli sportelli selezionati sono stati eliminati.\nA breve verrai reindirizzato alla pagina di gestione.");
			dbS.eliminaSportello(request.getParameterValues("id"));		
			response.setHeader("Refresh", "5;url=gestione-Corsi-Professori.jsp");
		}
		else
		{
			response.sendRedirect("LoginAmministratore.jsp");
		}
		
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

	}

}
