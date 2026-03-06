package Json.project.projectjson;


public class Warrenty {
	private String period;
	private String provider;

	public Warrenty() {
	}

	public Warrenty(String period, String provider) {
		super();
		this.period = period;
		this.provider = provider;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	@Override
	public String toString() {
		return "Warrenty [period=" + period + ", provider=" + provider + "]";
	}

}