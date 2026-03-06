package Json.project.projectjson;

public class Tracking {
	
	private String id;
	private String status;
	
	Tracking()
	{
		
	}
	public Tracking(String id, String status) {
		
		this.id = id;
		this.status = status;
	}
	
	public String getId() {
		return id;
	}
	public String getStatus() {
		return status;
	}

	@Override
	public String toString() {
		return "Traking [id=" + id + ", status=" + status + "]";
	}
	
	
	
	
	
	
	
	
	

}
