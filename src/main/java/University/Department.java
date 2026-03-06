package University;

import java.util.List;

public class Department {
	
	private String name;
	private Head head;
	private List<Courses> courses;
	
	public Department()
	{
		
	}

	public Department(String name, Head head, List<Courses> courses) {
		super();
		this.name = name;
		this.head = head;
		this.courses = courses;
	}

	public String getName() {
		return name;
	}

	public Head getHead() {
		return head;
	}

	public List<Courses> getCourses() {
		return courses;
	}

	@Override
	public String toString() {
		return "Department [name=" + name + ", head=" + head + ", courses=" + courses + "]";
	}
	
	
	
	
	

}
