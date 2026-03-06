package EcommercePlatform;

public class Payment {
	
	private String method;
	private String transactionId;
	private int amount;
	
	public Payment() {
		
	}
	
public Payment(String method, String transactionId, int amount) {
		
		this.method = method;
		this.transactionId = transactionId;
		this.amount = amount;
	}
	
	
	public String getMethod() {
		return method;
	}


	public String getTransactionId() {
		return transactionId;
	}


	public int getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return "Payment [method=" + method + ", transactionId=" + transactionId + ", amount=" + amount + "]";
	}
	
	



	
	

}
