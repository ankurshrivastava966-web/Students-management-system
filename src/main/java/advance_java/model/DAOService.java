package advance_java.model;

import java.sql.*;

public class DAOService {

	private Connection con;
	private Statement stmnt;

	// connect to Database
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance_db", "root", "Aa3@nkur");
			stmnt = con.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// login
	public boolean verifyLogin(String email, String password) {
		try {
			ResultSet result = stmnt
					.executeQuery("select * from login where email='" + email + "' and password='" + password + "'");

			return result.next();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	// save registration
	public void saveRegistration(String name, String email, String mobile) {
		try {
			stmnt.executeUpdate("insert into registration(name, email, mobile) values('" + name + "','" + email + "','"
					+ mobile + "')");
		} catch (Exception e) {
		}
	}

	// list of data
	public ResultSet getRegistrations() {

		try {
			ResultSet result = stmnt.executeQuery("select * from registration");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	//delete data
	public void deleteRegistration(String email) {
		try {
			stmnt.executeUpdate("delete from registration where email='" + email + "'");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	//update registrations
	public void updateRegistration(String oldEmail, String email, String mobile) {
		try {
			stmnt.executeUpdate("update registration set email='" + email + "',mobile= '" + mobile + "' where email='"
					+ oldEmail + "'");
            
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
