package SerializationAndDeserializatioon;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Products implements Serializable {
	
	private int productId;
	private String productName;
	private int quantity;
	private double price;
	
	Products()
	{
		
	}
	public Products(int productId, String productName, int quantity, double price) {
		
		this.productId = productId;
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}
	public int getProductId() {
		return productId;
	}
	public String getProductName() {
		return productName;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getPrice() {
		return price;
	}
	@Override
	public String toString() {
		return "Products [productId=" + productId + ", productName=" + productName + ", quantity=" + quantity
				+ ", price=" + price + "]";
	}
	
		public static void main(String[] args) throws IOException, ClassNotFoundException {
			
			List<Products> products = new ArrayList<Products>();
			 
			products.add(new Products(1, "Laptop", 5, 55000.0));
			products.add(new Products(2, "Smartphone", 10, 20000.0));
			products.add(new Products(3, "Keyboard", 15, 1500.0));
			products.add(new Products(4, "Mouse", 20, 800.0));
			products.add(new Products(5, "Monitor", 8, 12000.0));
			products.add(new Products(6, "Printer", 4, 7000.0));
			products.add(new Products(7, "Tablet", 6, 18000.0));
			products.add(new Products(8, "Bluetooth Speaker", 12, 2500.0));
			products.add(new Products(9, "Webcam", 9, 2000.0));
			products.add(new Products(10, "External SSD", 7, 5000.0));
			
			
			try 
			{
				
				 // write object
				
				FileOutputStream createFile = new  FileOutputStream("D:\\JSON\\products.text");
				ObjectOutputStream writeFile = new ObjectOutputStream(createFile);
				
			
				
					writeFile.writeObject(products);
				
				System.out.println("SuccessFully Write the Object");
				
				createFile.close();
				writeFile.close();
				
				
				//read Object
				
				FileInputStream createFile1 = new FileInputStream("D:\\JSON\\products.text");
				ObjectInputStream readfile = new ObjectInputStream(createFile1);
				 
				List<Products> list = (List<Products>) readfile.readObject();
				
				ObjectMapper mapper = new ObjectMapper();
				String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(list);
				System.out.println(json);
				createFile1.close();
				readfile.close();
				
			}
			catch (FileNotFoundException e)
			{
				
				e.printStackTrace();
			}
			
		}
	
	
	

}
