package api.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import com.google.gson.Gson;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;
//import tools.jackson.databind.ObjectMapper;
public class UserTestsBackup {
	

	
		Faker faker;
		User userpayload;
		List<User> userArray;
		/*@BeforeClass
		public void setData() {
			faker= new Faker();
			userpayload = new User();
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUserName(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());	
		userpayload.setPassword(faker.internet().password());
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		userpayload.setUserStatus(1);
		
		//userpayload.getUserStatus();*/
		
		public List<User> setDataArray(int count) {
		    Faker faker = new Faker();
		    List<User> users = new ArrayList<>();
		    

		    for (int i = 0; i < count; i++) {
		        User userpayload = new User();
		        userpayload.setId(faker.idNumber().hashCode());
		        userpayload.setUserName(faker.name().username());
		        userpayload.setFirstName(faker.name().firstName());
		        userpayload.setLastName(faker.name().lastName());
		        userpayload.setEmail(faker.internet().safeEmailAddress());
		        userpayload.setPassword(faker.internet().password());
		        userpayload.setPhone(faker.phoneNumber().phoneNumber());
		        userpayload.setUserStatus(1);

		        users.add(userpayload);
		    }

		    return users;
		}	
		
		//@Test(priority=1)
		public void testPostUser() throws JsonProcessingException {
			
			 userArray = setDataArray(2); // generates 5 users
			System.out.println(userArray);
			System.out.println(new Gson().toJson(userArray));
			Response res = UserEndPoints.createUser(userArray);
			res.then().log().all();
			Assert.assertEquals(res.getStatusCode(), 200);
		}
		@Test(priority=2)
		public void getuser() {
			String firstUsername = userArray.get(0).getUserName();
			System.out.println("First user name is " + firstUsername);
			UserEndPoints.readUser(firstUsername);
		}
		
	}


