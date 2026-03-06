package Employee;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class EmployeeManagementSystem {
	
	private  String company;
	private List<Employee> employees;
	
	public  EmployeeManagementSystem()
	{
		
	}
	
	public EmployeeManagementSystem(String company, List<Employee> employees) {
		
		this.company = company;
		this.employees = employees;
	}
	
	
	public String getCompany() {
		return company;
	}

	public List<Employee> getEmployees() {
		return employees;
	}
	
	
	

	@Override
	public String toString() {
		return "EmployeeManagementSystem [company=" + company + ", employees=" + employees + "]";
	}

	public static void main(String[] args) {
		
		ObjectMapper mapper = new  ObjectMapper();
		
		File employeeFile = new File("C:\\Users\\ELCOT\\eclipse-workspace\\projectjson\\jsonproject\\Employee.json");
		 try {
			 EmployeeManagementSystem emp = mapper.readValue(employeeFile, EmployeeManagementSystem.class);
			 
			 System.out.println(emp);
			
		} catch (StreamReadException e) {
			
			e.printStackTrace();
		} catch (DatabindException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		

	}

}
