package Json.project.projectjson;

public class Payment {
	
	private String method;
	private String status;
	private String transactionId;
	
	Payment()
	{
		
	}
	
	
	public Payment(String method, String status, String transactionId) {
		
		this.method = method;
		this.status = status;
		this.transactionId = transactionId;
	}
	
	
	public String getMethod() {
		return method;
	}
	public String getStatus() {
		return status;
	}
	public String getTransactionId() {
		return transactionId;
	}


	@Override
	public String toString() {
		return "Payment [method=" + method + ", status=" + status + ", transactionId=" + transactionId + "]";
	}
	
	
	

}
