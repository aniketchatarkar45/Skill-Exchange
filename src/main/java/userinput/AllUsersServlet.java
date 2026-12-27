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

@WebServlet("/allUsersServlet")
public class AllUsersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Session check
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userbean") == null) {
            response.sendRedirect(request.getContextPath() + "/public/html/userlogin.jsp");
            return;
        }

        // Fetching all users from DAO
        FetchAllUsersDAO fetchDao = new FetchAllUsersDAO();
        Set<UserDataBean> allUsers = fetchDao.getAllUsers();

        // Store the result in session
        session.setAttribute("allUsers", allUsers);

        // Redirect to the allUsers.jsp
        response.sendRedirect(request.getContextPath() + "/public/html/allUsers.jsp");
    }
}
