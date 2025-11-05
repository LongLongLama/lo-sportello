package servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IAdminService;
import backend.DBservice.IUtilService;
import backend.classes.Amministratore;
import backend.classes.Professor;
import backend.classes.Subject;

/**
 * Servlet implementation class InserisciProfessoreServlet
 */
@WebServlet("/InserisciProfessoreServlet")
public class InserisciProfessoreServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InserisciProfessoreServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if(request.getSession().getAttribute("Admin") != null) {
			
			Amministratore admin = (Amministratore) request.getSession().getAttribute("Admin");
			if(admin.isAttivo()) {
				int codice = 0;
				try {
					codice = Integer.valueOf(request.getParameter("codice"));
				}
				catch(NumberFormatException e) {}
				
				String cognome = request.getParameter("cognome");
				String nome = request.getParameter("nome");
				
				
				ArrayList<Subject> matInsegnate = new ArrayList<Subject>();
				
				ArrayList<Subject> allMats = DBServiceFactory.getUtilService().getAllMaterie();
				for(Subject mat: allMats) {
					if(request.getParameter(String.valueOf(mat.getSubjcetcode())) != null) {
						if(request.getParameter(String.valueOf(mat.getSubjcetcode())).equals("on")) {
							matInsegnate.add(mat);
						}
					}
				}
				
				Professor prof = new Professor(codice, cognome, nome, true, matInsegnate);
				IAdminService adminS = DBServiceFactory.getAdminService();
				IUtilService utilS = DBServiceFactory.getUtilService();
				
				
				/*
				 * 
				 * Provo a vedere se nel DB esiste già un prof con lo stesso id
				 * se c'e lo modifico, se non c'e lo aggiungo
				 * 
				 */
				
				//questo prof dovrebbe avere codice non 0 ma quello assegnato dal db anche quando viene aggiunto ex novo
				Professor test = utilS.getProfessore(codice);
				if(test == null) {
					adminS.aggiungiDocente(prof);
				}
				else {
					adminS.modificaDocente(prof);
				}
				response.sendRedirect("amministratoreHomepage.jsp");
			}
			else {
				response.sendRedirect("LoginAmministratore.jsp");
			}
		}
		else {
			response.sendRedirect("LoginAmministratore.jsp");
		}
	}

}
