package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import backend.DBservice.DBServiceFactory;
import backend.classes.Amministratore;

/**
 * Servlet implementation class AmministratoreServlet
 */
@WebServlet("/AmministratoreServlet")
public class AmministratoreServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AmministratoreServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		System.out.println("stril");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		
		String name = request.getParameter("username");
		String password = request.getParameter("password");
		//fare controllo di una password e username esistente --> pagina di gestione amministratore
		if((name!=null)&&(password!=null))
		{
			DBServiceFactory db = new DBServiceFactory();
			Amministratore a = db.getAdminService().controllo(name, password);
			if((a!=null)&&(a.isAttivo()))
			{
				request.getSession().setAttribute("Admin",a);
					response.sendRedirect("amministratoreHomepage.jsp");
			}
			else {
//				PrintWriter out = response.getWriter();
//				out.println("<script type=\"text/javascript\">\r\n" + 
//					"alert(\"Nome utente o password errati \");\r\n" + 
//					"window.location.href = \"LoginAmministratore.jsp\";\r\n" + 
//					"</script>");	
				response.sendRedirect("LoginAmministratore.jsp?error=1");
			}
			
			
		}
	}

}
