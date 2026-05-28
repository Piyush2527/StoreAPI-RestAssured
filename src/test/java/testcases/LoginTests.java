package testcases;
import pojo.Cart;
import pojo.Login;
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

public class LoginTests extends BaseClass{
	
	@Test
	public void testInvalidUserLogin() {
		Login newLogin=Payload.loginPayload();
		given()
			.contentType(ContentType.JSON)
			.body(newLogin)
		.when()
			.post(Routes.AUTH_LOGIN)
		.then()
			.statusCode(401)
			.log().body()
			.body(equalTo("username or password is incorrect"));
	}
	
	@Test
	public void testValidUserLogin() {
		String username=configReader.getProperty("username");
		String password=configReader.getProperty("password");
		
		Login newLogin=new Login(username,password);
		given()
			.contentType(ContentType.JSON)
			.body(newLogin)
		.when()
			.post(Routes.AUTH_LOGIN)
		.then()
			.statusCode(201)
			.log().body()
			.body("token",notNullValue());
	}
}
