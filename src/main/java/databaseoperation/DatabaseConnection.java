package databaseoperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Creating class which will provide the Connection interface Object
public class DatabaseConnection {

	private DatabaseConnection() {
	}

	static {
		try {
			Class.forName(DatabaseInfo.driver);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	// Returns a fresh Connection so callers can safely close it in try-with-resources
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DatabaseInfo.dbUrl, DatabaseInfo.dbUName, DatabaseInfo.dbPassword);
	}
}
