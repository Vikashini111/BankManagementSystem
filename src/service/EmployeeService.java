package service;


import java.util.ArrayList;
import java.util.List;

import project.org.Employee;

public class EmployeeService {
	private List<Employee> employees=new ArrayList<>();
	
	public void addEmployee(Employee employee) {
		employees.add(employee);
	}
	
	public void displayEmployees() {
		for(Employee emp: employees) {
			emp.displayBasicInfo();
			System.out.println(emp.calSalary());
		}
	}
}
