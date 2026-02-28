package DAO;
import model.Student;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import Exception.InvalidStudentDataException;

public class MySQL_DAO implements Student_DAO {
	Connection con;
	
	public MySQL_DAO(Connection1 con) throws SQLException,InvalidStudentDataException {
		super();
		// TODO Auto-generated constructor stub
		this.con=Connection1.connectionDB();
	}

	public void insertStudent() throws SQLException {
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of insertions");
		int c=sc.nextInt();		
		Student s= new Student();
		for(int i=0;i<c;i++) {
			System.out.println("Enter name");
			String name=sc.next();
			s.setName(name);
			System.out.println("Enter age");
			int age=sc.nextInt();
			s.setAge(age);
			System.out.println("Enter email");
			String email=sc.next();
			s.setName(email);
			System.out.println("Enter mobile number");
			long mob=sc.nextLong();
			s.setMobile(mob);
			
			
			String insert = "insert into "
					+ "student_data "
					+ "(name, email, age, mobile_number)"
					+ "values(?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(insert);
			
			ps.setString(1, name);
			ps.setString(2,email);
			ps.setInt(3, age);
			ps.setLong(4, mob);
			
			int res=ps.executeUpdate();
			if(res!=0) {
				System.out.println("Data inserted successfully");
				
			}
			else {
				System.out.println("Not inserted");
			}
		}
		
	}

	public void readStudent() throws SQLException {
		String insert="Select * from student_data";
		PreparedStatement ps = con.prepareStatement(insert);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			
			System.out.println("Data Existed:");
			System.out.println("Student Name: "+rs.getString("name")+"  Student Id:"+rs.getInt("id")+
					" Age: "+rs.getInt("age")+" Email: "+rs.getString("email")+" Mobile: "+rs.getLong("mobile_number"));
		}
		
	}

	public void updateStudent() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mobile number");
		long mb= sc.nextLong();
		System.out.println("Enter email id");
		String em= sc.next();
		String insert="Update student_data set email=? where mobile_number=?";
		PreparedStatement ps = con.prepareStatement(insert);
		ps.setString(1, em);
		ps.setLong(2, mb);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			
			System.out.println("Data Existed:");
			System.out.println("Student Name: "+rs.getString("name")+"  Student Id:"+rs.getInt("id")+
					" Age: "+rs.getInt("age")+" Email: "+rs.getString("email")+" Mobile: "+rs.getLong("mobile_number"));
		}
		
	}

	public void deleteStudent() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id= sc.nextInt();
		
		String insert="Delete from student_data where id=?";
		PreparedStatement ps = con.prepareStatement(insert);
		ps.setInt(1, id);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			
			System.out.println("Data Existed:");
			System.out.println("Student Name: "+rs.getString("name")+"  Student Id:"+rs.getInt("id")+
					" Age: "+rs.getInt("age")+" Email: "+rs.getString("email")+" Mobile: "+rs.getLong("mobile_number"));
		}
		
	}

}
