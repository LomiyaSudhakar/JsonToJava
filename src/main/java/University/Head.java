package University;

public class Head {
	
	private String name;
	private String email;
	private String phone;
	
	public Head()
	{
	
	}

	public Head(String name, String email, String phone) {
	
		this.name = name;
		this.email = email;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	@Override
	public String toString() {
		return "Head [name=" + name + ", email=" + email + ", phone=" + phone + "]";
	}
	
	
	

}
