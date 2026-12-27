package userinput;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import DatabaseDAO.UpdateUserProfileDao;
import DatabaseDAO.UserProfileImageDAO;
import javabean.UserDataBean;

@SuppressWarnings("serial")
@WebServlet("/update")
@MultipartConfig(maxFileSize = 16177215) // 16MB
public class UpdateUserProfile extends HttpServlet {

	UpdateUserProfileDao pdao = null;
	UserProfileImageDAO userImgDAo;

	public void init() {
		pdao = new UpdateUserProfileDao();
		userImgDAo = new UserProfileImageDAO();
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String fname = req.getParameter("fname");
		String lname = req.getParameter("lname");
		String uname = req.getParameter("uname");
		String email = req.getParameter("email");
		long phno = Long.parseLong(req.getParameter("phno"));
		Part filePart = req.getPart("profileImage");

		// Storing into per-request UserBean for thread safety
		UserDataBean pb = new UserDataBean();
		pb.setFname(fname);
		pb.setLname(lname);
		pb.setUsername(uname);
		pb.setEmail(email);
		pb.setPhno(phno);

		// Storing Image into UserBean
		if (filePart != null && filePart.getSize() > 0) {
			// User uploaded a new image
			InputStream imageStream = filePart.getInputStream();
			pb.setImage(imageStream);
		} else {
			// If user did not upload a new image fetch existing image from DB and set it
			// back into the bean
			InputStream existingImage = userImgDAo.getImageInputStream(uname);
			pb.setImage(existingImage);
		}

		int k = pdao.update(pb);
		if (k > 0) {
			resp.sendRedirect("view?msg=" + URLEncoder.encode("*Profile Updated Successfully", "UTF-8") + "&username="
					+ URLEncoder.encode(uname, "UTF-8"));

		} else {
			resp.sendRedirect("view?msg=" + URLEncoder.encode("*Details Not Updated", "UTF-8") + "&username="
					+ URLEncoder.encode(uname, "UTF-8"));
		}
	}
}
