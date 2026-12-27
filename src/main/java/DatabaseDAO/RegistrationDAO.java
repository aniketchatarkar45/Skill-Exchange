package DatabaseDAO;

//Performing Registration process Storing the User Data in Database
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import databaseoperation.DatabaseConnection;
import javabean.UserDataBean;

public class RegistrationDAO {

	// Method for getting UserDataBean object and storing in Data in Database if
	// stored then returning k=1
	public int addData(UserDataBean ub) {
		return addUser(ub) == null ? 1 : 0;
	}

	// Returns null on success, "DUPLICATE_USERNAME" on unique constraint violation,
	// or the underlying error message for any other failure.
	public String addUser(UserDataBean ub) {
		String query = "INSERT INTO skillExchangeusers "
				+ "(firstname, lastname, username, password, email, phonenumber, skilltoteach, skilltolearn, rating, profilepic) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, EMPTY_BLOB())";

		try (Connection con = DatabaseConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, ub.getFname());
			ps.setString(2, ub.getLname());
			ps.setString(3, ub.getUsername());
			ps.setString(4, ub.getPass());
			ps.setString(5, ub.getEmail());
			ps.setLong(6, ub.getPhno());
			ps.setString(7, ub.getSkillToTeach());
			ps.setString(8, ub.getSkillToLearn());
			ps.setInt(9, ub.getRating());

			int k = ps.executeUpdate();
			return (k > 0) ? null : "No rows inserted.";

		} catch (SQLIntegrityConstraintViolationException e) {
			return "DUPLICATE_USERNAME";
		} catch (SQLException e) {
			e.printStackTrace();
			if (e.getErrorCode() == 1) {
				return "DUPLICATE_USERNAME";
			}
			return e.getMessage();
		} catch (Exception e) {
			e.printStackTrace();
			return e.getMessage();
		}
	}
}
