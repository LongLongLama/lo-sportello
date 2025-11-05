package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.classes.Student;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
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
		String link =null;
		link=request.getParameter("link");
		
		Student s=null;
		String nrBadge = request.getParameter("nrBadge");
		//correggere la parte di implementazione...
		if(nrBadge != null) {
		DBServiceFactory db = new DBServiceFactory();
		s = db.getStudenteService().ottieneStudente(nrBadge);
		//cerca se c'è nel database di studentid
		}
		
		if((s!=null)&&(nrBadge!=null))
			{
				
				//check se esiste il nrbadge tramite funzione mysql
				request.getSession().setAttribute("nrBadge",s);
				if(link!=null)
				{
					response.sendRedirect(link);
				}
				else
				{
					System.out.println("ho dfunzionato");
					response.sendRedirect("PaginaStudente.jsp");
				//inserisco nella sessione, meglio l oggetto studente da mettere	
				}
			
				
			}
		else
		{
//			PrintWriter out = response.getWriter();
//				out.println("<script type=\"text/javascript\">\r\n" + 
//					"alert(\"Nome utente o password errati \");\r\n" + 
//					"window.location.href = \"LoginStudent.jsp\";\r\n" + 
//					"</script>");	
			response.sendRedirect("LoginStudent.jsp?error=1");
		}
	
			
			
	}

}
