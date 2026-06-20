import java.sql.*;
//DAO - Database Accessing Objects
public class StudentDAO {
	public void addStudent(Student st) {
		String sql="insert into Student values(?, ?, ?, ?, ?, ?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);){
			ps.setInt(1,st.getStudent_id());
			ps.setString(2,st.getName());
			ps.setString(3,st.getBranch());
			ps.setInt(4,st.getYear());
			ps.setString(5,st.getEmail());
			ps.setDouble(6, st.getCGPA());
			int i=ps.executeUpdate();
			System.out.println(i+" rows Affected");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void viewStudent() {
		String sql="select * from Student";
		try(Connection con=DBConnection.getConnection();
				Statement st=con.createStatement();){
			ResultSet s=st.executeQuery(sql);
			while(s.next()) {
            	System.out.println(s.getInt(1)+" "+s.getString(2)+" "+s.getString(3)+" "+s.getInt(4)+" "+s.getString(5)+" "+s.getDouble(6));
            }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	public void searchStudentByID(int id) {
		String sql="select * from Student where Student_id=?";
		try(Connection con =DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);){
			ps.setInt(1, id);
			ResultSet s=ps.executeQuery();
			while(s.next()) {
            	System.out.println(s.getInt(1)+" "+s.getString(2)+" "+s.getString(3)+" "+s.getInt(4)+" "+s.getString(5)+" "+s.getDouble(6));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	public void searchStudentByName(String Name) {
		String sql="select * from Student where Name=?";
		try(Connection con =DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);){
			ps.setString(1, Name);
			ResultSet s=ps.executeQuery();
			while(s.next()) {
            	System.out.println(s.getInt(1)+" "+s.getString(2)+" "+s.getString(3)+" "+s.getInt(4)+" "+s.getString(5)+" "+s.getDouble(6));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	public void updateStudent(int id, double newCGPA) {
	    String sql = "UPDATE Student SET CGPA = ? WHERE Student_id = ?";
		try(Connection con =DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);){
			ps.setDouble(1, newCGPA);
	        ps.setInt(2, id);
			int i=ps.executeUpdate();
			System.out.println(i+" rows Affected");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void DeleteStudent(int id) {
		String sql="delete from Student where Student_id = ?";
		try(Connection con =DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql);){
				ps.setInt(1, id);
				int i=ps.executeUpdate();
				System.out.println(i+" rows Affected");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void viewTop5Students() {
	    // ORDER BY CGPA DESC arranges highest to lowest. LIMIT 5 picks the top 5.
	    String sql = "select * from Student order by CGPA desc limit 5";
	    try (Connection con = DBConnection.getConnection();
	         Statement st = con.createStatement();) {
	        ResultSet s = st.executeQuery(sql);
	        while (s.next()) {
	            System.out.println(s.getInt(1) + " " + s.getString(2) + " " + s.getString(3) + " " + s.getInt(4) + " " + s.getString(5) + " " + s.getDouble(6));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void generateBranchReport() {
	    // Groups rows by branch and calculates count and average CGPA
	    String sql = "select Branch, count(*), avg(CGPA) from Student group by Branch";
	    try (Connection con = DBConnection.getConnection();
	         Statement st = con.createStatement();) {
	        ResultSet s = st.executeQuery(sql);
	        while (s.next()) {
	            System.out.println(s.getString(1) + " " + s.getInt(2) + " " + s.getDouble(3));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
