package userinput;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DatabaseDAO.ViewUserProfileDAO;
import javabean.UserDataBean;

@SuppressWarnings("serial")
@WebServlet("/view")
public class ViewUserProfile extends HttpServlet {

	ViewUserProfileDAO udao = null;

	public void init() {
		udao = new ViewUserProfileDAO();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		try {
			
			//Get user name from URL parameter
	        String username = req.getParameter("username");

	        if (username == null || username.isEmpty()) {
	            req.setAttribute("msg", "Invalid username");
	            req.getRequestDispatcher("/public/html/welcomePage.jsp").forward(req, res);
	            return;
	        }
			
			ArrayList<UserDataBean> view = udao.viewProfile(username);
			if (view.isEmpty()) 
			{
				req.setAttribute("msg", "User Data Not Found");
				req.getRequestDispatcher("/public/html/welcomePage.jsp").forward(req, res);
			} 
			else {
				req.setAttribute("profile", view);
				req.setAttribute("msg", req.getParameter("msg"));
				req.getRequestDispatcher("/public/html/ViewUserProfile.jsp").forward(req, res);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
