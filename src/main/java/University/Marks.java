package University;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Marks {
	
	private int midterm;
	 @JsonProperty("final")
	    @JsonAlias("finals")

	private int finals;
	
	public Marks()
	{
		
	}

	public Marks(int midterm, int finals) {
		super();
		this.midterm = midterm;
		this.finals = finals;
	}

	public int getMidterm() {
		return midterm;
	}

	public int getFinals() {
		return finals;
	}

	@Override
	public String toString() {
		return "Mark [midterm=" + midterm + ", finals=" + finals + "]";
	}
	
	
	

}
