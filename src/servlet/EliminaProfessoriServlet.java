package servlet;

import java.io.IOException;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import backend.DBservice.*;

/**
 * Servlet implementation class EliminaProfessoriServlet
 */
@WebServlet("/EliminaProfessoriServlet")
public class EliminaProfessoriServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	IAdminService dbS =DBServiceFactory.getAdminService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EliminaProfessoriServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		if(request.getSession().getAttribute("Admin")!=null)
		{
			if(request.getParameter("selected")==null){
				response.sendRedirect("gestione-Corsi-Professori.jsp");
			}else{
				response.getWriter().write("I professori selezionati sono stati eliminati.\nA breve verrai reindirizzato alla pagina di gestione.");			
				dbS.deleteDocente(request.getParameterValues("selected"));
				response.setHeader("Refresh", "5;url=gestione-Corsi-Professori.jsp");
			}	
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
		doGet(request, response);
	}

}
