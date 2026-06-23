package in.kce.main;

import java.util.Scanner;
import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	System.out.println("Employee Management \n"
			+ "1. Store Employee\n"
			+ "2. Update Employee\n"
			+ "4. Fetch one Employee\n"
			+ "5. Fetch All Employee\n"
			+ "3. Delete Employee");
	int option=new Scanner(System.in).nextInt();
	Scanner sc=new Scanner(System.in);
	switch (option) {
	case 1: {
		int id=sc.nextInt();
		String name=sc.next();
		String desig=sc.next();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.saveEmployee(id,name,desig);
		if(result) {
			System.out.println("record inserted successfulyy");
		}
		break;
	}
	case 2:{
		int id=sc.nextInt();
		String name=sc.next();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.updateEmployee(id,name);
		if(result) {
			System.out.println("record retrieved successfulyy");
		}
		break;
	}
	case 3:{
		int id=sc.nextInt();
		EmployeeService employeeService=new EmployeeService();
		boolean result=employeeService.deleteEmployee(id);
		if(result) {
			System.out.println("record deleted successfulyy");
		}
		break;
	}
	case 4:{
		int id=sc.nextInt();
		EmployeeService employeeService=new EmployeeService();
		Employee result=employeeService.getEmployee(id);
		if(result!=null) {
			System.out.println("ID: "+result.getEmpId());
			System.out.println("Name: "+result.getEmpName());
			System.out.println("Designation: "+result.getDesignation());
		}
		else {
			System.out.println("no employee");
		}
		break;
	}
	case 5:{
		EmployeeService employeeService=new EmployeeService();
		ArrayList <Employee> l=employeeService.getAllEmployees();
		if(!l.isEmpty()) {
			for(Employee emp : l) {
	        System.out.println("ID : " + emp.getEmpId());
	        System.out.println("Name : " + emp.getEmpName());
	        System.out.println("Designation : " + emp.getDesignation());
	    }
		}else {
	        System.out.println("Employee not found");
	    }
		break;
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + option);
	}
	
}
}
