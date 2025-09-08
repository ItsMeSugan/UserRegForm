package test.myjdbcexamples;
import java.sql.*;
import java.text.*;


public class JDBCExampleClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection con=null;
		
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/my_schema","root","Stevak1432@");
		
		Statement st=con.createStatement();
				
		 ResultSet rs=st.executeQuery("select * from employees");
		
		while(rs.next())
		{
			System.out.println("Id:"+rs.getInt(1));
			System.out.println("FirstName:"+rs.getString(2));
			System.out.println("LastName:"+rs.getString(3));
			System.out.println("age:"+rs.getInt(4));
			System.out.println("PhoneNumber:"+rs.getString(5));
			System.out.println("Date :"+rs.getDate(6));
			System.out.println("============================================================================");
		}
		
		String insertCommand="insert into employees(FirstName,LastName,Age,PhoneNumber,join_date) values (?,?,?,?,?)";
		
		PreparedStatement pt=con.prepareStatement(insertCommand);
		
		pt.setString(1, "Sai");
		pt.setString(2, "Vishwa");
		pt.setInt(3, 25);
		pt.setString(4, "9900077456");
		
		SimpleDateFormat s=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
		
		String myDate="2005-02-22T12:30";
		
		java.util.Date d=s.parse(myDate);
		
		java.sql.Date sqlDate=new java.sql.Date(d.getTime());
		pt.setDate(5, sqlDate);
		
		
		
		int n=pt.executeUpdate();
		
		System.out.println(n+" number of records inserted");
		
		}
		
		catch(ClassNotFoundException ce)
		{
			ce.printStackTrace();
		}
		catch(ParseException pe)
		{
			pe.printStackTrace();
		}
		catch(SQLException se)
		{
			se.printStackTrace();
		}
		

	}

}
