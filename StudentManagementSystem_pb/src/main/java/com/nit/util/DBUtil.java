package com.nit.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtil {
	private static final String DEFAULT_URL =
			"jdbc:mysql://localhost:3306/shyam_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	private static final String DEFAULT_USER = "root";
	private static final String DEFAULT_PASSWORD = "Teja@1503";

	private static final String URL = getSetting("DB_URL", "db.url", DEFAULT_URL);
	private static final String USER_NAME = getSetting("DB_USER", "db.user", DEFAULT_USER);
	private static final String PASSWORD = getSetting("DB_PASSWORD", "db.password", DEFAULT_PASSWORD);

	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL, USER_NAME, PASSWORD);
	}

	public static String getConnectionInfo() {
		return URL + " as user '" + USER_NAME + "'";
	}

	private static String getSetting(String envName, String propertyName, String defaultValue) {
		String propertyValue = System.getProperty(propertyName);
		if (propertyValue != null && !propertyValue.isBlank()) {
			return propertyValue;
		}

		String envValue = System.getenv(envName);
		if (envValue != null && !envValue.isBlank()) {
			return envValue;
		}

		return defaultValue;
	}
}
