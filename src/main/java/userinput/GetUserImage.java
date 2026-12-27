package userinput;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import databaseoperation.DatabaseConnection;

@WebServlet("/getUserImage")
public class GetUserImage extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");

        String query = "SELECT profilepic FROM skillexchangeusers WHERE username = ?";
        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Blob imageBlob = rs.getBlob("profilepic");
                    if (imageBlob != null && imageBlob.length() > 0) {
                        response.setContentType("image/jpeg"); // or image/png depending on your upload
                        try (InputStream is = imageBlob.getBinaryStream()) {
                            byte[] buffer = new byte[1024];
                            int bytesRead;

                            while ((bytesRead = is.read(buffer)) != -1) {
                                response.getOutputStream().write(buffer, 0, bytesRead);
                            }
                        }
                        return;
                    }
                }
                response.sendRedirect(request.getContextPath() + "/public/assets/image/profile/profile.png");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
