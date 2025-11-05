package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IAdminService;

/**
 * Servlet implementation class ImportaProfessoriServlet
 */
@WebServlet("/ImportaProfessoriServlet")
@MultipartConfig
public class ImportaProfessoriServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ImportaProfessoriServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		if(request.getSession().getAttribute("Admin")!=null)
		{
			boolean success = true;
			IAdminService dbS = DBServiceFactory.getAdminService();
			InputStream in = null;
			try {
				Part filePart = request.getPart("file");
				if(filePart != null) {
					in = filePart.getInputStream();
					dbS.importaDocenti(in);
				}
			} catch (Exception e) {
				success = false;
			}
			finally {
				
				if(in != null) {
					try {
						in.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				try {
					if(success) {
						PrintWriter out = response.getWriter();
						out.println("<script type=\"text/javascript\">\r\n" + 
							"alert(\"Professori importati con successo \");\r\n" + 
							"window.location.href = \"gestione-Corsi-Professori.jsp\";\r\n" + 
							"</script>");
					}
					else {
						PrintWriter out = response.getWriter();
						out.println("<script type=\"text/javascript\">\r\n" + 
							"alert(\"Errore nell'elaborazione \");\r\n" + 
							"window.location.href = \"gestione-Corsi-Professori.jsp\";\r\n" + 
							"</script>");
					}
						
//					response.sendRedirect("./gestione-Corsi-Professori.jsp");
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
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
