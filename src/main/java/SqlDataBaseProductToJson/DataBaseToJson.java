package SqlDataBaseProductToJson;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataBaseToJson {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/jdbcconnection";
		String user = "root";
		String password = "Lomiya@2004";

		try {
			Connection conn = DriverManager.getConnection(url, user, password);
			Statement stmt = conn.createStatement();
			ResultSet res = stmt.executeQuery("select * from products");

			List<Products> list = new ArrayList<Products>();

			while (res.next()) {

				Products p = new Products(res.getInt("productId"), res.getString("productName"), res.getInt("quantity"),
						res.getDouble("price"));

				list.add(p);
			}
			
			ObjectMapper mapper = new ObjectMapper();
			String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(list);

			System.out.println(json);

		} catch (SQLException e) {

			e.printStackTrace();
		} catch (JsonProcessingException e) {
			
			e.printStackTrace();
		}

	}

}
