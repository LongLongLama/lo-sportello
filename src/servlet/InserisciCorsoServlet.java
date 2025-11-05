package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IDocenteService;
import backend.DBservice.IUtilService;
import backend.DBservice.UtilServiceImpl;
import backend.classes.Amministratore;
import backend.classes.Professor;
import backend.classes.SchoolDesk;
import backend.classes.Student;
import backend.classes.Subject;
import backend.classes.Target;
import backend.utils.Utils;

/**
 * Servlet implementation class InserisciCorsoServlet
 */
@WebServlet("/InserisciCorsoServlet")
public class InserisciCorsoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public InserisciCorsoServlet() {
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
		// TODO Auto-generated method stub
		IDocenteService docenteS = DBServiceFactory.getDocenteService();
        IUtilService utilS = DBServiceFactory.getUtilService();
        
		if(request.getSession().getAttribute("Admin")!=null) {
			Amministratore admin = (Amministratore) request.getSession().getAttribute("Admin");
			if(admin.isAttivo())
			{
				request.getSession().setAttribute("Admin",admin);
				int id=0;
				try {
					id=Integer.valueOf(request.getParameter("id"));
				}
				catch(NumberFormatException e) {} 
				
				String dataInizioStringa = request.getParameter("dataInizio");
				Date dInizio = Utils.getDateFromString2(dataInizioStringa+" "+request.getParameter("oraInizio"));
//				System.out.println(dataInizioStringa+" "+request.getParameter("oraInizio"));
				GregorianCalendar dataInizio = new GregorianCalendar();
				dataInizio.setTime(dInizio);
						
				//String dataFineStringa = request.getParameter("dataFine");
				Date dFine = Utils.getDateFromString2(dataInizioStringa+" "+request.getParameter("oraFine"));
//				System.out.println(dataInizioStringa+" "+request.getParameter("oraFine"));
				GregorianCalendar dataFine = new GregorianCalendar();
				dataFine.setTime(dFine);
				
				String stato = request.getParameter("stato");
				
				
				
				Target target = utilS.getTarget(Integer.valueOf(request.getParameter("target")));
//				Target target = null;
//				ArrayList<Target> allTarget = DBServiceFactory.getUtilService().getArrayTarget();
//				
//                for(Target tar: allTarget) {
//                    if(request.getParameter(String.valueOf(tar.getId())) != null) {
//                        if(request.getParameter(String.valueOf(tar.getId())).equals("on")) {
//                        	target = tar;
//                        }
//                    }
//                }
               Professor prof = utilS.getProfessore(Integer.valueOf(request.getParameter("professore")));
//                Professor prof = null;
//                ArrayList<Professor> allProfs = DBServiceFactory.getUtilService().getAllProfessori();
//                for(Professor p: allProfs) {
//                    if(request.getParameter(String.valueOf(p.getCodeProfessor())) != null) {
//                        if(request.getParameter(String.valueOf(p.getCodeProfessor())).equals("on")) {
//                           prof = p;
//                        }
//                    }
//                }
                
                Subject materia =  utilS.getMateria(Integer.valueOf(request.getParameter("materia")));
                
//                String titolo = prof.getSurname()+" "+prof.getName()+" "+materia.getName()+" "+target.getName();
                String titolo = request.getParameter("titolo");
				SchoolDesk corso = new SchoolDesk(id,dataInizio,dataFine, stato, target, new ArrayList<Student>(),prof,titolo,materia);
			
                /*
                 * 
                 * Provo a vedere se nel DB esiste già un corso/sportello con lo stesso id
                 * se c'è lo modifico, se non c'è lo aggiungo
                 * 
                 */

                SchoolDesk test = utilS.getCorso(id);
                if(test == null) {
                    docenteS.aggiungiSportello(corso);
                }
                else {
                    docenteS.modificaSportello(corso);
                }

			}	
			else
				response.sendRedirect("LoginAmministratore.jsp");
		}
		
		response.sendRedirect("./amministratoreHomepage.jsp");
		
	}

}
