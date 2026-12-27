package userinput;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DatabaseDAO.UpdateUserProfileDao;
import javabean.UserDataBean;

@SuppressWarnings("serial")
@WebServlet("/showEditUserPro")
public class EditUserProfile extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String uname = req.getParameter("username");
			System.out.println(uname);
			UserDataBean ub = new UpdateUserProfileDao().getByUsername(uname);

			if (uname == null || uname.isEmpty()) {
				req.setAttribute("msg", "Invalid username");
				System.out.println("uname from 1st con: " + uname);
				req.getRequestDispatcher("/public/html/welcomePage.jsp").forward(req, resp);
				return;
			}
			if (ub == null) {
				req.setAttribute("msg", "User Data Not Found");
				System.out.println("ub is null: " + ub);
				req.getRequestDispatcher("/public/html/welcomePage.jsp").forward(req, resp);
			}

			else {
				req.setAttribute("user", ub);
				req.getRequestDispatcher("/public/html/showEditProd.jsp").forward(req, resp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
