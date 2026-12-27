package DatabaseDAO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import databaseoperation.DatabaseConnection;

public class UserProfileImageDAO {

	private final static String sqlQuery = "SELECT PROFILEPIC FROM skillExchangeusers WHERE username = ?";

	// Getting image bytes from DB safely before closing connection
	public byte[] getImageBytes(String userName) {
		byte[] imageBytes = null;

		try (Connection conn = DatabaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

			ps.setString(1, userName);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Blob imageBlob = rs.getBlob("PROFILEPIC");
					if (imageBlob != null && imageBlob.length() > 0) {
						imageBytes = imageBlob.getBytes(1, (int) imageBlob.length());
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return imageBytes;
	}

	// Getting old image from DB as an in-memory InputStream
	public InputStream getImageInputStream(String userName) {
		byte[] imageBytes = getImageBytes(userName);
		return (imageBytes != null) ? new ByteArrayInputStream(imageBytes) : null;
	}
}
