package api.endPoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.response.Response;


/*
 * This class is used to perform Create, Read, Update and Delete requests to the user api
 */

public class UserEndPoints {
	
	public static Response createUser(User payload) {
		
		Response res = given()
			.contentType("application/json")
			.accept("application/json")
			.body(payload)
		.when()
			.post(Routes.user_post_url);
		
		return res;
		
	}
	
	public static Response readUser(String userName) {
			
			Response res = given()
							.pathParam("username", userName)
			.when()
				.get(Routes.user_get_url);
			
			return res;
			
		}
	
	public static Response updateUser(User payload,String userName) {
			
			Response res = given()
				.contentType("application/json")
				.accept("application/json")
				.body(payload)
				.pathParam("username", userName)
			.when()
				.put(Routes.user_update_url);
			
			return res;
			
		}
	
	public static Response deleteUser(String userName) {
		
		Response res = given()
						.pathParam("username", userName)
		.when()
			.delete(Routes.user_delete_url);
		
		return res;
		
	}
	

}
