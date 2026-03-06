package Employee;

import java.util.List;

public class Employee {
	
	private int id;
	private String name;
	private String role; 
	private List<String> skills;
	private List<Projects> projects;
	
	Employee()
	{
		
	}
	public Employee(int id, String name, String role, List<String> skills, List<Projects> projects) {
		
		this.id = id;
		this.name = name;
		this.role = role;
		this.skills = skills;
		this.projects = projects;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getRole() {
		return role;
	}
	public List<String> getSkills() {
		return skills;
	}
	public List<Projects> getProjects() {
		return projects;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", role=" + role + ", skills=" + skills + ", projects="
				+ projects + "]";
	}
	
	
	
	
	
	
	
	

}
