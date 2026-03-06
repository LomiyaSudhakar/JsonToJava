package EcommercePlatform;

public class Address {
	
	private String street;
	private String city;
	private String pincode;
	private String country;
	
	public Address() {
		
	}
	public Address(String street, String city, String pincode, String country) {
	
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.country = country;
	}
	public String getStreet() {
		return street;
	}
	public String getCity() {
		return city;
	}
	public String getPincode() {
		return pincode;
	}
	public String getCountry() {
		return country;
	}
	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + ", pincode=" + pincode + ", country=" + country + "]";
	}
	
	
	
	
	
}
