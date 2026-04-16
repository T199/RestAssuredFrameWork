package api.endpoints;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Routes {
	@Test
	public void createuser() {
	/*	Map<String, Object> user = new HashMap<>();

        user.put("id", 1);
        user.put("username", "sasidhar123");
        user.put("firstName", "Sasidhar");
        user.put("lastName", "Reddy");
        user.put("email", "sasidhar.reddy@example.com");
        user.put("password", "SecurePass@123");  // sample placeholder
        user.put("phone", "+91-9876543210");
        user.put("userStatus", 1);*/
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("user1","anita456")
		//.body(user)
		.when()
		//.post("https://petstore.swagger.io/#/user/createUsersWithListInput")
		.get("https://petstore.swagger.io/v2/user/{user1}")
		.then()
		.statusCode(200)
		.log().body();
		
	}
	

}
