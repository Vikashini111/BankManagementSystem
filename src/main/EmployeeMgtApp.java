package main;

import project.org.Address;
import project.org.Employee;
import project.org.Department;
import project.org.FullTimeEmployee;
import service.EmployeeService;
import project.org.PartTimeEmployee;
import project.org.ContractEmployee;
import project.org.Project;

public class EmployeeMgtApp {
	public static void main(String[] args) {
		EmployeeService service=new EmployeeService();
		
		Address a1=new Address("Erode","TN","638052");
		
		
		Employee e1=new FullTimeEmployee(100,"Ramesh",Department.ADMIN, a1,5000);
		Employee e2=new PartTimeEmployee(200,"Suresh",Department.HR,a1,5,1000);
		Employee e3=new ContractEmployee(300,"Himesh",Department.SALES,a1,2000);
		
		Project p1 = new Project(1, "Bank Management System", "HDFC");
		Project p2 = new Project(2, "Employee Portal", "Infosys");
		Project p3 = new Project(3, "Inventory System", "TCS");
		
		
		
		e1.addProject(p1);
		e2.addProject(p2);
		e3.addProject(p3);
		
		service.addEmployee(e1);
		service.addEmployee(e2);
		service.addEmployee(e3);
		
		
		service.displayEmployees();
		
		System.out.println("Projects of Ramesh:");
		e1.displayProjects();

		System.out.println("Projects of Suresh:");
		e2.displayProjects();

		System.out.println("Projects of Himesh:");
		e3.displayProjects();
		
	}
}