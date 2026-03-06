package University;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class University {
	
	private  String university;
	private Location location;
	private List<Department> departments;
	
	public University()
	{
		
	}
	public University(String university, Location location, List<Department> departments) {
		super();
		this.university = university;
		this.location = location;
		this.departments = departments;
	}
	public String getUniversity() {
		return university;
	}
	public Location getLocation() {
		return location;
	}
	public List<Department> getDepartments() {
		return departments;
	}
	@Override
	public String toString() {
		return "University [university=" + university + ", location=" + location + ", departments=" + departments + "]";
	}
	
	
	public static void main(String[] args) {
		
		ObjectMapper mapper = new ObjectMapper();
		
		File file = new File("C:\\Users\\ELCOT\\eclipse-workspace\\projectjson\\jsonproject\\University.json");
		
		try {
			University university = mapper.readValue(file, University.class );
			
			System.out.println(university);
			
		} catch (StreamReadException e) {
			
			e.printStackTrace();
		} catch (DatabindException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	

}
