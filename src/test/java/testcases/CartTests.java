package testcases;
import pojo.Cart;
import pojo.Product;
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

public class CartTests extends BaseClass{
	
	//1. Get all carts
	@Test(priority=1)
	public void testGellAllCarts() {
		given()
		.when()
			.get(Routes.GET_ALL_CARTS)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0));
	}
	
	//2. Get cart by Id
	@Test(priority=2)
	public void testGetCartById() {
		int cartId=configReader.getIntProperty("cartId");
		given()
			.pathParam("id", cartId)
		.when()
			.get(Routes.GET_CART_BY_ID)
		.then()
			.statusCode(200)
			.body("id", equalTo(cartId));
	}
	
	//3. Get cart between date range
	@Test(priority=3)
	public void testGetCartsByDateRange() {
		String startDate=configReader.getProperty("startdate");
		String endDate=configReader.getProperty("enddate");
		Response response=given()
			.pathParam("startdate", startDate)
			.pathParam("enddate", endDate)
		.when()
			.get(Routes.GET_CARTS_BY_DATE_RANGE)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.extract().response();
		
		//Extract the list of cart dates
		List<String> cartDates=response.jsonPath().getList("date");
		
		//validate cart dates
		validateCartDatesWithinRange(cartDates,startDate,endDate);
		assertThat(validateCartDatesWithinRange(cartDates,startDate,endDate),is(true));
	}
	
	//4. Get user cart between date range
	@Test(priority=4)
	public void testGetUserCartsByDateRange() {
		int userId=configReader.getIntProperty("userId");
		given()
			.pathParam("userId",userId)
		.when()
			.get(Routes.GET_USER_CART)
		.then()
			.statusCode(200)
			.body("userId", everyItem(equalTo(userId)));
	}
	
	//5. Get user cart between date range
	@Test(priority=5)
	public void testGetCartWithLimit() {
		int limitCart=configReader.getIntProperty("limit");
		given()
			.pathParam("limit",limitCart)
		.when()
			.get(Routes.GET_CARTS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.body("size()", lessThanOrEqualTo(limitCart));
	}
	
	//6. Get cart in descending order 
	@Test(priority=6)
	public void testGetCartsSortedDesc() {
		String orderSeq="desc";
		Response response=given()
			.pathParam("order",orderSeq)
		.when()
			.get(Routes.GET_CARTS_SORTED)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.extract().response();
		
		//Parse response to get product IDs
		List<Integer> cartIds=response.jsonPath().getList("id",Integer.class);
		
		//Validate is in descending or not
		assertThat(isSortDescending(cartIds),is(true));
	}

	//7. Get cart in Ascending order
	@Test(priority=7)
	public void testGetCartsSortedAsec() {
		String orderSeq="asc";
		Response response=given()
			.pathParam("order",orderSeq)
		.when()
			.get(Routes.GET_CARTS_SORTED)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.extract().response();
		
		//Parse response to get product IDs
		List<Integer> cartIds=response.jsonPath().getList("id",Integer.class);
		
		//Validate is in descending or not
		assertThat(isSortAscending(cartIds),is(true));
	}
	
	//8. Create cart
	@Test(priority=8)
	public void testCreateCart() {
		int userId=configReader.getIntProperty("userId");
		Cart newCart=Payload.cartPayload(userId);
		
		given()
			.contentType(ContentType.JSON)
			.body(newCart)
		.when()
			.post(Routes.CREATE_CART)
		.then()
			.statusCode(201)
			.log().body()
			.body("id",notNullValue())
			.body("userId",notNullValue())
			.body("products.size()",greaterThan(0));
	}
	
	//9. Update cart
	@Test(priority=9)
	public void testUpdateCart() {
		int userId=configReader.getIntProperty("userId");
		int cartId=configReader.getIntProperty("cartId");
		
		Cart updateCart=Payload.cartPayload(userId);
		given()
			.pathParam("id", cartId)
			.contentType(ContentType.JSON)
			.body(updateCart)
		.when()
			.put(Routes.UPDATE_CART)
		.then()
			.statusCode(200)
			.body("id", equalTo(cartId))
			.body("userId", notNullValue())
			.body("products.size()", equalTo(1));
	}
	
	//10. Delete cart
	@Test(priority=10)
	public void testDeleteCart() {
		int cartId=configReader.getIntProperty("cartId");
		
		given()
			.pathParam("id", cartId)
		.when()
			.put(Routes.DELETE_CART)
		.then()
			.statusCode(200)
			.body("id", equalTo(cartId));
	}
	
}
