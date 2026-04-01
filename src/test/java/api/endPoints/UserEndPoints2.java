package api.endPoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.response.Response;


/*
 * This class is used to perform Create, Read, Update and Delete requests to the user api
 */

public class UserEndPoints2 {
	
	
	//Method to retrieve properties 
	public static ResourceBundle getURL() {
		
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User payload) {
		
		String user_post_url = getURL().getString("user_post_url");
		
		Response res = given()
			.contentType("application/json")
			.accept("application/json")
			.body(payload)
		.when()
			.post(user_post_url);
		
		return res;
		
	}
	
	public static Response readUser(String userName) {
		String user_get_url = getURL().getString("user_get_url");
			
			Response res = given()
							.pathParam("username", userName)
			.when()
				.get(user_get_url);
			
			return res;
			
		}
	
	public static Response updateUser(User payload,String userName) {
		
		String user_update_url = getURL().getString("user_update_url");
			
			Response res = given()
				.contentType("application/json")
				.accept("application/json")
				.body(payload)
				.pathParam("username", userName)
			.when()
				.put(user_update_url);
			
			return res;
			
		}
	
	public static Response deleteUser(String userName) {
		String user_delete_url = getURL().getString("user_delete_url");
		
		Response res = given()
						.pathParam("username", userName)
		.when()
			.delete(user_delete_url);
		
		return res;
		
	}
	

}
