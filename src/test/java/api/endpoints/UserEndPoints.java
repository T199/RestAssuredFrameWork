package api.endpoints;
import static io.restassured.RestAssured.given;

import java.util.List;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {
	public static Response createUser(List<User> userArray) {
		Response response =
				given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(userArray)
				.when()
				.post(URL.post_url);
		return response;			
				
	}
	public static Response readUser(String userName) {
		Response response = 
				 given()
		.pathParam("username", userName)
		//.contentType(ContentType.JSON)
		//.accept(ContentType.JSON)
		.when()
		.get(URL.get_url);
//		.then()
//		.log().body();
				return response;
	}
	public static Response updateUser(String userName,User payload) {
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				.body(payload)
				.when()
				.put(URL.update_url);
				return response;
	}
	public static Response deleteUser(String userName) {
		Response response=given()
				.contentType(ContentType.JSON)
				.pathParam("username", userName)
				.when()
				.delete(URL.delete_url);
		return response;
	}

}
