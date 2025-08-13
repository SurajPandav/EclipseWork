package com.wipro.dao;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.wipro.model.Employee;
import com.wipro.util.DBConnection;

public class EmployeeDao {

	Connection con;
	PreparedStatement ps;
	Statement stmt;
	ResultSet rs;

	public void saveEmployee(Employee emp) {
		try {

			con = DBConnection.getMyDBConn();
			ps = con.prepareStatement("insert into employee values(?,?,?,?,?,?,?)");
			ps.setInt(1, emp.getEmpno());
			ps.setString(2, emp.getEname());
			ps.setInt(3, emp.getSal().getBasic());
			ps.setDouble(4, emp.getSal().getHra());
			ps.setDouble(5, emp.getSal().getPf());
			ps.setDouble(6, emp.getSal().getGross());
			ps.setDouble(7, emp.getSal().getNet());
			int noofrows = ps.executeUpdate();
			System.out.println(noofrows + "  inserted Successfully !!!!");

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

	public void viewEmployee() {
		try {

			con = DBConnection.getMyDBConn();
			stmt = con.createStatement();
			rs = stmt.executeQuery("select * from employee");
			while (rs.next()) {
				System.out.println("Empno : " + rs.getInt(1));
				System.out.println("Name : " + rs.getString(2));
				System.out.println("Basic : " + rs.getInt(3));
				System.out.println("HRA : " + rs.getDouble(4));
				System.out.println("PF : " + rs.getDouble(5));
				System.out.println("Gross : " + rs.getDouble(6));
				System.out.println("Net : " + rs.getDouble(7));
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	public void updateEmployee() throws IOException {
		try {

			con = DBConnection.getMyDBConn();
			
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println("Enter new name");
			
			String name=br.readLine();
			
			System.out.println("Enter new Id");
			
			String iid=br.readLine();
			
			int id=Integer.parseInt(iid);
			
			System.out.println("Enter old Id");
			
			int oid=Integer.parseInt(br.readLine());
			
			ps = con.prepareStatement("update employee set eno=?,ename=? where eno=?");
            
			ps.setInt(1,id);
			ps.setString(2, name);
			
			ps.setInt(3, oid);
			
			ps.executeUpdate();
			
			
			
			
			System.out.println(" updated  Successfully !!!!");

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	public void deleteEmployee() throws NumberFormatException, IOException {
		try {

			con = DBConnection.getMyDBConn();
			
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println("Enter id");
			
			int id=Integer.parseInt(br.readLine());
			
			ps = con.prepareStatement("delete from employee where eno=?");

			ps.setInt(1, id);

			int cn=ps.executeUpdate();
			if(cn>0)
			System.out.println(" Deleted  Successfully !!!!");
			else
				System.out.println(" Not Deleted !!!!");
			
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	public void callProc(Employee emp) {
		try {

			con = DBConnection.getMyDBConn();
			CallableStatement  cs =con.prepareCall("{call empproc(?,?,?,?,?,?,?)}");
			cs.setInt(1, emp.getEmpno());
			cs.setString(2, emp.getEname());
			cs.setInt(3, emp.getSal().getBasic());
			cs.setDouble(4, emp.getSal().getHra());
			cs.setDouble(5, emp.getSal().getPf());
			cs.setDouble(6, emp.getSal().getGross());
			cs.setDouble(7, emp.getSal().getNet());
			cs.execute();
			System.out.println("Employee " +emp.getEmpno() +" inserted Successfully !!!!");
		
		
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

}