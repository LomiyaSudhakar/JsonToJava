package University;

import java.util.List;

public class Students {
	
	private String rollNo;
	private String name;
	private int year;
	private Marks marks;
	
	public Students() 
	{
		
	}
	
	public Students(String rollNo, String name, int year, Marks marks) {
		
		this.rollNo = rollNo;
		this.name = name;
		this.year = year;
		this.marks = marks;
	}

	public String getRollNo() {
		return rollNo;
	}

	public String getName() {
		return name;
	}

	public int getYear() {
		return year;
	}

	public Marks getMarks() {
		return marks;
	}

	@Override
	public String toString() {
		return "Students [rollNo=" + rollNo + ", name=" + name + ", year=" + year + ", mark=" + marks + "]";
	}
	
	
	
	

}
