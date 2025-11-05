package servlet;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import backend.DBservice.DBServiceFactory;
import backend.DBservice.IAdminService;
import backend.utils.Utils;

/**
 * Servlet implementation class EsportaProfessoriServlet
 */
@WebServlet("/EsportaProfessoriServlet")
public class EsportaProfessoriServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EsportaProfessoriServlet() {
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
			IAdminService dbS =DBServiceFactory.getAdminService();
			response.setContentType("text/csv");
			String filename = "Professori-" + Utils.getOnlyDate(Calendar.getInstance().getTime());
			response.setHeader("Content-disposition", "attachment;filename=" + filename + ".csv");
			ByteArrayOutputStream outByte = dbS.esportaDocenti(request.getParameterValues("id"));
			OutputStream out = null;
			try {
				out = response.getOutputStream();
				out.write(outByte.toByteArray());
			}
			catch(Exception e) {}
			finally {
				if(out != null) {
					try {
						out.flush();
					} catch (IOException e) {
						
					}
					finally {
						try {
							out.close();
						} catch (IOException e) {
							
						}
						
					}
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
		doGet(request, response);
	
	}

}
