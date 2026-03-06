package EcommercePlatform;

public class Items {
	
	private String productId;
	private String name;
	private int  price;
	private int quantity;
	
	public Items() 
	{
	
	}
	public Items(String productId, String name, int price, int quantity) {
		
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	public String getProductId() {
		return productId;
	}
	public String getName() {
		return name;
	}
	public int getPrice() {
		return price;
	}
	public int getQuantity() {
		return quantity;
	}
	@Override
	public String toString() {
		return "Items [productId=" + productId + ", name=" + name + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
	
	
	

}
