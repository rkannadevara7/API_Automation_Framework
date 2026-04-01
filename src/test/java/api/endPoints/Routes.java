package api.endPoints;

/*
 * Swagger URI - https://petstore.swagger.io
 * Create User (Post) - https://petstore.swagger.io/v2/user
 * Get User (Get) - https://petstore.swagger.io/v2/user/{username}
 * Update User (Put) - https://petstore.swagger.io/v2/user/{username}
 * Delete User (Delete) - https://petstore.swagger.io/v2/user/{username}
 */

public class Routes {
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//User Module
	
	public static String user_post_url = base_url+"/user";
	public static String user_get_url = base_url+"/user/{username}";
	public static String user_update_url = base_url+"/user/{username}";
	public static String user_delete_url = base_url+"/user/{username}";
	
	//Store Module
	
	
	//Pet Module

}
