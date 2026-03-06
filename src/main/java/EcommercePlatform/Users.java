package EcommercePlatform;

import java.util.List;

public class Users {
	
	private String userId;
	private String name;
	private String email;
	private Address address;
	private List<Orders> orders;
	
	public Users()
	{
		
	}

	public Users(String userId, String name, String email, Address address, List<Orders> orders) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.address = address;
		this.orders = orders;
	}

	public String getUserId() {
		return userId;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public Address getAddress() {
		return address;
	}

	public List<Orders> getOrders() {
		return orders;
	}

	@Override
	public String toString() {
		return "Users [userId=" + userId + ", name=" + name + ", email=" + email + ", address=" + address + ", orders="
				+ orders + "]";
	}
	
	


}
