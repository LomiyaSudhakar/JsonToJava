package Json.project.projectjson;

public class Delivery {
	
	private String type;
	private int estimatedDays;
	private Tracking tracking;
	
	Delivery()
	{
		
	}
	
	public Delivery(String type, int estimatedDays, Tracking tracking) {
		
		this.type = type;
		this.estimatedDays = estimatedDays;
		this.tracking = tracking;
	}

	public String getType() {
		return type;
	}

	public int getEstimatedDays() {
		return estimatedDays;
	}

	public Tracking getTracking() {
		return tracking;
	}

	@Override
	public String toString() {
		return "Delivery [type=" + type + ", estimatedDays=" + estimatedDays + ", traking=" + tracking + "]";
	}
	
	
	
	
	

}
