package University;

public class Instructor {
	
	private String name;
	private String email;
	
	public Instructor() 
	{
	
	}

	public Instructor(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return "Instructor [name=" + name + ", email=" + email + "]";
	}
	
	
	

}
