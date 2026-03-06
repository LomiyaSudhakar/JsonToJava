package Json.project.projectjson;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class OnlineShoppingCart {
	private String  cartId;
	private User user;
	private List<Items> items;
	private Payment payment;
	private Delivery delivery;
	
	OnlineShoppingCart()
	{
		
	}
	
	public OnlineShoppingCart(String cartId, User user, List<Items> items, Payment payment, Delivery delivery) {
		
		this.cartId = cartId;
		this.user = user;
		this.items = items;
		this.payment = payment;
		this.delivery = delivery;
	}

	public String getCartId() {
		return cartId;
	}

	public User getUser() {
		return user;
	}

	public List<Items> getItems() {
		return items;
	}

	public Payment getPayment() {
		return payment;
	}

	public Delivery getDelivery() {
		return delivery;
	}
	
	 public static void main(String[] args) {
		 
		 ObjectMapper mapper = new ObjectMapper();
		 
		 File file = new File("C:\\Users\\ELCOT\\eclipse-workspace\\projectjson\\jsonproject\\ Online Shopping Cart.json");
		 
		 try {
			 OnlineShoppingCart cart = mapper.readValue(file,OnlineShoppingCart.class );
			 
			 System.out.println(cart.getCartId());
			 System.out.println(cart.getUser());
			 System.out.println(cart.getItems());
			 System.out.println(cart.getPayment());
			 System.out.println(cart.getDelivery());
			 
		} catch (StreamReadException e) {
			
			e.printStackTrace();
		} catch (DatabindException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		 
		 
		 
		 
		
	}
	
	

	
	
	
	
	

}
