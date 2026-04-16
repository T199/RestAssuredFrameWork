package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
	
	import io.restassured.RestAssured;
	import io.restassured.http.ContentType;

	public class petstore_getuser {
	   public void getUser() {
	        RestAssured.baseURI = "https://petstore.swagger.io/v2";

	        // Create users with list
	        String usersJson = "[{\"id\":1,\"username\":\"sasidhar123\",\"firstName\":\"Sasidhar\",\"lastName\":\"Reddy\",\"email\":\"sasidhar.reddy@example.com\",\"password\":\"SecurePass@123\",\"phone\":\"+91-9876543210\",\"userStatus\":1}," +
	                           "{\"id\":2,\"username\":\"anita456\",\"firstName\":\"Anita\",\"lastName\":\"Sharma\",\"email\":\"anita.sharma@example.com\",\"password\":\"StrongPwd@456\",\"phone\":\"+91-9123456789\",\"userStatus\":1}]";

	        RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(usersJson)
	            .post("/user/createWithList")
	            .then()
	            .statusCode(200);

	        // Fetch a user
	        RestAssured.given()
	            .get("/user/sasidhar123")
	            .then()
	            .statusCode(200)
	            .log().body();
	    }
	}


