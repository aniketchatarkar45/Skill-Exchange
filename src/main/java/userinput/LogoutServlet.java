package userinput;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/logoutServlet")
public class LogoutServlet extends HttpServlet {
	
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		// Get the current session, if exists
		HttpSession session = req.getSession(false); // false means don't create new session if not exist

		if (session != null) 
		{
			session.invalidate(); // Invalidate the session to logout user
		}

	    // Forward to index.html
		req.getRequestDispatcher("/index.html").forward(req, res);
	}
}
