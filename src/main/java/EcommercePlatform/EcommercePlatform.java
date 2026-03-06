package EcommercePlatform;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Json.project.projectjson.User;

public class EcommercePlatform {
	
	private List<User> user;
	
	EcommercePlatform()
	{
		
	}
	
	public EcommercePlatform(List<User> user) {
		
		this.user = user;
	}

	public List<User> getUser() {
		return user;
	}
	
	

	@Override
	public String toString() {
		return "EcommercePlatform [user=" + user + "]";
	}

	public static void main(String[] args) {
		
		ObjectMapper mapper = new ObjectMapper();
		File  file = new File("C:\\Users\\ELCOT\\git\\repository2\\projectjson\\jsonproject\\ecommercePlatform.json");
		try {
			EcommercePlatform ecommer = mapper.readValue(file, EcommercePlatform.class);
			
			System.out.println(ecommer);
			
			
		} catch (StreamReadException e) {
			
			e.printStackTrace();
		} catch (DatabindException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
				
		

	}

}
