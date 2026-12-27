package userinput;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DatabaseDAO.StartJourneyFormDAO;
import javabean.UserDataBean;

@SuppressWarnings("serial")
@WebServlet("/startJourneyform")
public class StartJourneyFormServlet extends HttpServlet {

	private StartJourneyFormDAO sjf;

	@Override
	public void init() {
		sjf = new StartJourneyFormDAO();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {
			String phoneStr = req.getParameter("phoneNumber");
			String email = req.getParameter("email");
			String skillToLearn = req.getParameter("skillToLearn");
			String skillToTeach = req.getParameter("skillToTeach");
			String ratingStr = req.getParameter("skillRating");

			if (phoneStr == null || email == null || skillToLearn == null || skillToTeach == null
					|| ratingStr == null) {

				// Redirecting to StartJourney form
				res.sendRedirect(req.getContextPath() + "/public/html/startJourneyForm.html");

				return;
			}

			HttpSession session = req.getSession(false);
			UserDataBean sessionUser = (session != null) ? (UserDataBean) session.getAttribute("userbean") : null;

			if (sessionUser == null) {
				res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "User not logged in.");
				return;
			}

			UserDataBean ub = new UserDataBean();
			ub.setPhno(Long.parseLong(phoneStr));
			ub.setEmail(email);
			ub.setSkillToLearn(skillToLearn);
			ub.setSkillToTeach(skillToTeach);
			ub.setRating(Integer.parseInt(ratingStr));
			ub.setUsername(sessionUser.getUsername());
			int result = sjf.storeData(ub);
			if (result > 0) {
				res.sendRedirect(req.getContextPath() + "/fetchAllUsers");
			} else {
				res.getWriter().write("<h3>Failed to save user data. Try again.</h3>");
			}

		} catch (Exception e) {
			e.printStackTrace();
			res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
	}
}
