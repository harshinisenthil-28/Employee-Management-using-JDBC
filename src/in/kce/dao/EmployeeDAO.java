package in.kce.dao;
	
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query="insert into employee2(empId,empName,designation) values (?,?,?)";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	//update Employee
	public boolean updateEmployee(Employee employee) {
		Connection connection=DBUtil.getConnection();
		String query="Update employee2 set empName=? where empId=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setString(1,employee.getEmpName());
			preparedStatement.setInt(2,employee.getEmpId());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	//delete Employee
	public boolean deleteEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String query="Delete from employee2 where EmpId=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1,empId);
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
		
	}
	//fetch one employee
	public Employee getEmployee(int empId) {
		Connection connection=DBUtil.getConnection();
		String query="Select * from employee2 where EmpId=?";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1,empId);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				return emp;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
		
	}
	//fetch all employees
	public ArrayList<Employee> getAllEmployees(){
		Connection connection=DBUtil.getConnection();
		String query="Select * from employee2";
		ArrayList<Employee> al=new ArrayList<Employee>();
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				al.add(emp);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return al;
	}
}
