import java.sql.*;
public class DBConnection {
	private static String url="jdbc:mysql://localhost:3306/StudentManagementSystem";
	private static String user_name="root";
	private static String password="chandu2006";
	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(url,user_name,password);
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		return null;
	}
	
}
