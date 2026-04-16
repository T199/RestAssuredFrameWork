package api.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.github.javafaker.Faker;
import com.google.gson.Gson;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests {
    Faker faker;
    List<User> userArray;

    @BeforeClass
    public void initData() {
    	System.out.println("in Before test data-------------");
        faker = new Faker();
        // initialize once for all tests
        userArray = setDataArray(1); 
    }

//    @BeforeTest
//    public void refreshData() {
//        // regenerate fresh data before each test if needed
//        userArray = setDataArray(5);
//    }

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
    
  @Test(priority=1)
  		public void testPostUser() throws JsonProcessingException, InterruptedException {
  			
  			// userArray = setDataArray(2); // generates 5 users
  			System.out.println("in post req.. data" + userArray);
  			System.out.println(new Gson().toJson(userArray));
  			Response res = UserEndPoints.createUser(userArray);
  			res.then().log().all();
  			Assert.assertEquals(res.getStatusCode(), 200);
  			Thread.sleep(10000);
  		}

    @Test(priority=2)
    public void testGetFirstUsername() {
        // safe access
        Assert.assertNotNull(userArray);
        Assert.assertFalse(userArray.isEmpty());
        String username = userArray.get(0).getUserName();
        System.out.println("username is : "+ username);
        Response res = UserEndPoints.readUser(userArray.get(0).getUserName());
        res.then().log().all();    
        Assert.assertEquals(res.getStatusCode(), 200);
    }
  //  @Test(priority=3)
    public void testUpdateUser() {

    	
    	User userToUpdate = userArray.get(0);

        // Modify some fields with new Faker data
       userToUpdate.setUserName(faker.name().username());
        userToUpdate.setFirstName(faker.name().firstName());
        userToUpdate.setLastName(faker.name().lastName());
        userToUpdate.setPhone(faker.phoneNumber().phoneNumber());

        // PUT request: pass username as path param + updated payload
        Response res = UserEndPoints.updateUser(userToUpdate.getUserName(), userToUpdate);

        // Log and assert
     //   res.then().log().all();
        res.then().log().body();
        Assert.assertEquals(res.getStatusCode(), 200);

        System.out.println("Updated user payload: " + new Gson().toJson(userToUpdate));
    }	
    }