package testcases;

import pojo.Product;
import routes.Routes;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import java.util.Map;

public class ProductDataDrivenTest extends BaseClass{
	
	@Test(dataProvider="jsonDataProvider",dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct(Map<String,String> data) {
		System.out.println("\nThis is using Json file\n");
		
		String title=data.get("title");
		double price=Double.parseDouble(data.get("price"));
		String description=data.get("description");
		String image=data.get("image");
		String category=data.get("category");
		
//		Product newProduct=Payload.productPayload(); //pojo class object from payload.java 
		Product newProduct=new Product(title,price,description,image,category);
		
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
		
		System.out.println("Created product id: "+productId+" with name: "+title);
		
		//Delete product above 
		given()
			.pathParam("id", productId)
		.when()
			.delete(Routes.DELETE_PRODUCT)
		.then()
			.statusCode(200);
		
		System.out.println("Deleted product id: "+productId+" with name: "+title+"\n");
	}
	
	@Test(dataProvider="csvDataProvider",dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct2(String title,String priceStr,String description,String image,String category) {
		System.out.println("\nThis is using CSV file\n");
		double price=Double.parseDouble(priceStr);
		
//		Product newProduct=Payload.productPayload(); //pojo class object from payload.java 
		Product newProduct=new Product(title,price,description,image,category);
		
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
		
		System.out.println("Created product id: "+productId+" with name: "+title);
		
		//Delete product above 
		given()
			.pathParam("id", productId)
		.when()
			.delete(Routes.DELETE_PRODUCT)
		.then()
			.statusCode(200);
		
		System.out.println("Deleted product id: "+productId+" with name: "+title+"\n");
	}
}
