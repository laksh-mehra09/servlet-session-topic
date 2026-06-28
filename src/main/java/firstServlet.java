
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/firstServlet")
public class firstServlet extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("name");
		String city = request.getParameter("city");
		
		RequestDispatcher dispatch = request.getRequestDispatcher("/secondServlet");
		
		HttpSession session = request.getSession();
		 
		session.setAttribute("name", name);
		
		dispatch.forward(request, response);
		
		
		
		
	}	

}
