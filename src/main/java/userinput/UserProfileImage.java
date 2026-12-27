package userinput;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DatabaseDAO.UserProfileImageDAO;

@SuppressWarnings("serial")
@WebServlet("/userImage")
public class UserProfileImage extends HttpServlet {

	// Creating Class Ref
	UserProfileImageDAO userImgDao;

	public void init() {
		// Creating Object for DAO
		userImgDao = new UserProfileImageDAO();
	}

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try {

			if (userImgDao == null) {
				userImgDao = new UserProfileImageDAO();
			}

			String username = req.getParameter("username");

			byte[] imgBytes = userImgDao.getImageBytes(username);

			if (imgBytes != null && imgBytes.length > 0) {
				res.setContentType("image/jpeg");
				res.getOutputStream().write(imgBytes);
			} else {
				// Send a default image if user has no profile pic
				res.sendRedirect(req.getContextPath() + "/public/assets/image/profile/profile.png");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
