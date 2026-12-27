package userinput;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DatabaseDAO.RegistrationDAO;
import javabean.UserDataBean;

@SuppressWarnings("serial")

@WebServlet("/public/html/reg")
public class RegisterServlet extends HttpServlet {

	// Creating reference variable for DAO
	RegistrationDAO au = null;

	// Method for creating object before used
	@Override
	public void init() {
		au = new RegistrationDAO();
	}

	// Method for handling post request and getting the data from HTML form
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		// Create a per-request JavaBean for thread safety
		UserDataBean ub = new UserDataBean();
		ub.setFname(req.getParameter("first-name"));
		ub.setLname(req.getParameter("last-name"));
		ub.setUsername(req.getParameter("username"));
		ub.setPass(req.getParameter("password"));
		
		// Storing data in Database using RegistrationDAO class
		String error = au.addUser(ub);

		// Setting the username for reuse in JSP
		req.setAttribute("username", ub.getFname());

		// Checking data is stored or not in DB
		if (error == null) {
			req.setAttribute("msg", "<div class='reg-succces'>Registration Succeess Login now..</div>");
			req.getRequestDispatcher("userlogin.jsp").forward(req, res);
		} else {
			res.setContentType("text/html");

			PrintWriter pw = res.getWriter();
			if ("DUPLICATE_USERNAME".equals(error)) {
				pw.print("<div class='error-message'>[ Username taken! Try something more unique! ]</div>");
			} else {
				String safeError = error.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
				pw.print("<div class='error-message'>[ Registration failed: " + safeError + " ]</div>");
			}
			req.getRequestDispatcher("registration.html").include(req, res);
		}
	}
}
