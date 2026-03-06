package Employee;

public class Team {
	
	private String memberId;
	private String name;
	private String role;
	
	
	Team()
	{
		
	}
	
	public Team(String memberId, String name, String role) {
		
		this.memberId = memberId;
		this.name = name;
		this.role = role;
	}

	public String getMemberId() {
		return memberId;
	}

	public String getName() {
		return name;
	}

	public String getRole() {
		return role;
	}

	@Override
	public String toString() {
		return "Team [memberId=" + memberId + ", name=" + name + ", role=" + role + "]";
	}
	
	
	
	
	

}
