package Json.project.projectjson;



public class Items {
	private String productId;
	private String name;
	private int price;
	private int quantity;
    private Warrenty warranty;
    
    public Items() {}
	public Items(String productId, String name, int price, int quantity, Warrenty warranty) {
		
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.warranty = warranty;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Warrenty getWarranty() {
		return warranty;
	}
	public void setWarranty(Warrenty warranty) {
		this.warranty = warranty;
	}
	@Override
	public String toString() {
		return "Item [productId=" + productId + ", name=" + name + ", price=" + price + ", quantity=" + quantity
				+ ", warranty=" + warranty + "]";
	}
    
    
}