package userinput;

import java.io.IOException;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DatabaseDAO.FetchAllUsersDAO;
import javabean.UserDataBean;

@WebServlet("/fetchAllUsers") // Here but in the application
public class FetchAllUsers extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		FetchAllUsersDAO fetchDao = new FetchAllUsersDAO();
		Set<UserDataBean> allUsers = fetchDao.getAllUsers();
		System.out.println(allUsers.size());

		HttpSession session = request.getSession();
		session.setAttribute("allUsers", allUsers);

		response.sendRedirect(request.getContextPath() + "/public/html/allUsers.jsp");
	}
}
