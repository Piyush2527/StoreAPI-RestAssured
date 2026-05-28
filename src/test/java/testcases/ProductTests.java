package testcases;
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

public class ProductTests extends BaseClass{

	//1. Get all products
	@Test
	public void testGetAllProducts() {
		given()
		.when()
			.get(Routes.GET_ALL_PRODUCTS)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0));
	}
	
	//2. Get product by id
	@Test
	public void testGetProductById() {
		int productId=configReader.getIntProperty("productId");
		given()
			.pathParam("id", productId) //should be same as we have in Routes.java 
		.when()
			.get(Routes.GET_PRODUCT_BY_ID)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	//3. limiting number of products
	@Test
	public void testGetLimitedProducts() {
		int prodLimit=configReader.getIntProperty("limit");
		given()
			.pathParam("limit", prodLimit)
		.when()
			.get(Routes.GET_PRODUCTS_WITH_LIMIT)
		.then()
			.statusCode(200)
			.log().body()
			.body("size()", equalTo(prodLimit));
	}
	
	//4. product based on different sorts, descending order
	@Test
	public void testSortedProductDesc() {
		String orderValue="desc";
		Response response=given()
				.pathParam("order", orderValue)
		.when()
			.get(Routes.GET_PRODUCTS_SORTED)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> productIds=response.jsonPath().getList("id",Integer.class);
		assertThat(isSortDescending(productIds),is(true));
	}
	
	//5. product based on different sorts, Ascending order
	@Test
	public void testSortedProductAsc() {
		String orderValue="asc";
		Response response=given()
				.pathParam("order", orderValue)
		.when()
			.get(Routes.GET_PRODUCTS_SORTED)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> productIds=response.jsonPath().getList("id",Integer.class);
		assertThat(isSortAscending(productIds),is(true));
	}
	
	//6. Get all category products
	@Test
	public void testAllCategory() {
		given()
		.when()
			.get(Routes.GET_ALL_CATEGORIES)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	
	//7. Get products by category
	@Test
	public void testProdcutsByCategory() {
		String cateName="electronics";
		given()
			.pathParam("category", cateName)
		.when()
			.get(Routes.GET_PRODUCTS_BY_CATEGORY)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.body("category", everyItem(notNullValue()))
			.body("category", everyItem(is(cateName))); // we can use equalTo() as well
	}
	
	
	//Below create,update, delete doesnot effect on realtime data as it doesnot have database so it works only on mocking
	
	//8. Create product : also this is mock response hence no real time id created, so we can't use this new id for further update or delete
	@Test
	public void testProductCreate() {
		Product newProduct=Payload.productPayload(); //pojo class object from payload.java 
		
		int productId=given()
			.contentType(ContentType.JSON)
			.body(newProduct)
		.when()
			.post(Routes.CREATE_PRODUCT)
		.then()
			.statusCode(201)
			.log().body()
			.body("id",notNullValue())
			.body("title",equalTo(newProduct.getTitle()))
			.extract().jsonPath().getInt("id"); //Extracting id from response body
		
		System.out.println("id: "+productId);
	}
	
	//9. Update product: same as mocking not update in realtime due to no database
	@Test
	public void testUpdateProduct() {
		int productId=configReader.getIntProperty("productId");
		
		Product updatePayload=Payload.productPayload();
		given()
			.contentType(ContentType.JSON)
			.body(updatePayload)
			.pathParam("id", productId)
		.when()
			.put(Routes.UPDATE_PRODUCT)
		.then()
			.statusCode(200)
			.log().body()
			.body("title", equalTo(updatePayload.getTitle()));
	}
	
	//10. Delete a product
	@Test
	public void testDeleteProduct() {
		int productId=configReader.getIntProperty("productId");
		
		given()
			.contentType(ContentType.JSON)
			.pathParam("id", productId)
		.when()
			.delete(Routes.DELETE_PRODUCT)
		.then()
			.statusCode(200)
			.log().body();
	}
}
