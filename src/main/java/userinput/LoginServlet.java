package userinput;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DatabaseDAO.LoginDAO;
import javabean.UserDataBean;

@SuppressWarnings("serial")

@WebServlet("/public/html/login")
public class LoginServlet extends HttpServlet{

	//Creating reference variable for Class
	LoginDAO ld=null;
	
	//Method for creating object before used
	@Override
	public void init()
	{
		ld= new LoginDAO();
	}
	

	//Method for handling post request and getting the data from HTML form
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		//Getting data from HTML form
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		
		//Sending the username and password to LoginDAO to check data in DB and getting the User data in JavaBean[UserDataBean]
		UserDataBean ub=ld.checkLogin(username, password);
		
		//Checking data is present or not in DB
		if(ub!=null)
		{
			//Creating new session
			HttpSession hs=req.getSession();
			
			//User bean adding to session
			hs.setAttribute("userbean", ub);
			
			//Forwarding request and response
			req.getRequestDispatcher("welcomePage.jsp").forward(req, res);
		}
		else
		{
			req.setAttribute("msg","<div class='login-fail'>Oops! Check your username or password.</div>");
			req.getRequestDispatcher("userlogin.jsp").forward(req, res);
		}
	}
	
	
	
}
