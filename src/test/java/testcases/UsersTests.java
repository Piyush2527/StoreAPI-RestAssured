package testcases;
import pojo.Product;
import pojo.Users;
import routes.Routes;
import utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;

public class UsersTests extends BaseClass{
	//1. Fetch all users
	@Test(priority=1)
	public void testGetAllUsers() {
		System.out.println("1. Fetch all users");
		given()
		.when()
			.get(Routes.GET_ALL_USERS)
		.then()
			.statusCode(200)
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0));
	}
	
	//2. Fetch user by Id
	@Test(priority=2)
	public void testGetUserById() {
		System.out.println("2. Fetch user by Id");
		int userId=configReader.getIntProperty("userId");
		given()
			.pathParam("id", userId)
		.when()
			.get(Routes.GET_USER_BY_ID)
		.then()
			.statusCode(200)
			.contentType(ContentType.JSON)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	//3. get users with limit
	@Test(priority=3)
	public void testGetUserWithLimit() {
		System.out.println("3. get users with limit");
		int limitUser=configReader.getIntProperty("limit");
		given()
			.pathParam("limit", limitUser)
		.when()
			.get(Routes.GET_USER_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", is(limitUser))
			.log().body();
	}
	
	//4. fetch users in descending order
	@Test(priority=4)
	public void testGetUsersSortedDesc() {
		System.out.println("4. Decending Order:");
		String orderSeq="desc";
		Response response=given()
			.pathParam("order", orderSeq)
		.when()
			.get(Routes.GET_USER_SORTED)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> userIds=response.jsonPath().getList("id",Integer.class);
		assertThat(isSortDescending(userIds),is(true));
	}
	
	//5. fetch users in Asscending order
	@Test(priority=5)
	public void testGetUsersSortedAsc() {
		System.out.println("5. Ascending Order:");
		String orderSeq="asc";
		Response response=given()
			.pathParam("order", orderSeq)
		.when()
			.get(Routes.GET_USER_SORTED)
		.then()
			.statusCode(200)
			.extract().response();
			
		List<Integer> userIds=response.jsonPath().getList("id",Integer.class);
		assertThat(isSortAscending(userIds),is(true));
	}
	
	//6. Create new user
	@Test(priority=6)
	public void testCreateUser() {
		System.out.println("6. Create new user");
		Users newUser=Payload.userPayload();
		int id=given()
				.contentType(ContentType.JSON)
				.body(newUser)
		.when()
			.post(Routes.CREATE_USER)
		.then()
			.statusCode(201)
			.log().body()
			.body("id",notNullValue())
			.extract().jsonPath().getInt("id");
		System.out.println("Created id: "+id);
	}

	//7. Update new user
	@Test(priority=7)
	public void testUpdateUser() {
		System.out.println("7. Update new user");
		
		int userId=configReader.getIntProperty("userId");
		Users updateUser=Payload.userPayload();
		 given()
				.contentType(ContentType.JSON)
				.pathParam("id", userId)
				.body(updateUser)
		.when()
			.put(Routes.UPDATE_USER)
		.then()
			.statusCode(200)
			.log().body()
			.body("username", equalTo(updateUser.getUsername()));
//		System.out.println("Created id: "+id);
	}
	
	//8. Delete new user
	@Test(priority=8)
	public void testDeleteUser() {
		System.out.println("8. Delete new user");
		
		int userId=configReader.getIntProperty("userId");
		
		 given()
				.contentType(ContentType.JSON)
				.pathParam("id", userId)
		.when()
			.delete(Routes.DELETE_USER)
		.then()
			.statusCode(200);
	}
	
}
