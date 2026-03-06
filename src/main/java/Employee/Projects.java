package Employee;

import java.util.List;

public class Projects {
	
	private String projectId;
	private String title;
	private int durationMonths;
	private List<Team> team;
	
	
	public Projects() {
		
	}
	public Projects(String projectId, String title, int durationMonths, List<Team> team) {
		
		this.projectId = projectId;
		this.title = title;
		this.durationMonths = durationMonths;
		this.team = team;
	}

	public String getProjectId() {
		return projectId;
	}

	public String getTitle() {
		return title;
	}

	public int getDurationMonths() {
		return durationMonths;
	}

	public List<Team> getTeam() {
		return team;
	}

	@Override
	public String toString() {
		return "Projects [projectId=" + projectId + ", title=" + title + ", durationMonths=" + durationMonths
				+ ", team=" + team + "]";
	}
	
	
	
	
	
	

}
