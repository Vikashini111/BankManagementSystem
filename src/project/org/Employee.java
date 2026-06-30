package project.org;

import java.util.ArrayList;
import java.util.List;

public sealed abstract class Employee permits FullTimeEmployee, PartTimeEmployee, ContractEmployee{
	protected int empId;
	protected String empName;
	protected Department department;
	protected Address address;
	
	// List to store projects of an employee
    protected List<Project> projects = new ArrayList<>();
    
	public Employee(int empId , String empName , Department department , Address address) {
		this.empId = empId;
		this.empName = empName;
		this.department = department;
		this.address = address;
		
	}
	public abstract double calSalary();
	
	 // Add a project
    public void addProject(Project project) {
        projects.add(project);
    }

    // Display all projects
    public void displayProjects() {
        for (Project p : projects) {
            System.out.println(p);
        }
    }
	public void displayBasicInfo() {
		System.out.print("Emp Id"+empId);
		System.out.print("Emp Name"+ empName);
		System.out.print("Emp Dept"+department);
		System.out.print("Emp Address"+address);
	}
	}

