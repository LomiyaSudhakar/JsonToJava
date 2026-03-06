package EcommercePlatform;

import java.util.List;

public class Orders {
	
	private String orderId;
	private String date;
	private String status;
	private List<Items> items;
	private Payment payment;
	
	public Orders()
	{
		
	}

	public Orders(String orderId, String date, String status, List<Items> items, Payment payment) {
		super();
		this.orderId = orderId;
		this.date = date;
		this.status = status;
		this.items = items;
		this.payment = payment;
	}

	public String getOrderId() {
		return orderId;
	}

	public String getDate() {
		return date;
	}

	public String getStatus() {
		return status;
	}

	public List<Items> getItems() {
		return items;
	}

	public Payment getPayment() {
		return payment;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", date=" + date + ", status=" + status + ", items=" + items
				+ ", payment=" + payment + "]";
	}
	
	
	

}
