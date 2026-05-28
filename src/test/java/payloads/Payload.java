package payloads;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.Users;

public class Payload {
	private static final Faker faker=new Faker();
	private static final String categories[]= {"c1","c2","c3","c4","c5"};
	private static final Random random=new Random();

	//Products
	public static Product productPayload() {
		String name=faker.commerce().productName();
		double price=Double.parseDouble(faker.commerce().price());
		String description=faker.lorem().sentence();
		String imageUrl="https://i.pravatar.cc/100";
		String category=categories[random.nextInt(categories.length)];
		
		//Basic way
//		Product p=new Product(name,price,description,imageUrl,category);
//		return p;
		
		//short way: aynamous object
		return new Product(name,price,description,imageUrl,category);
		
	}
	
	//Users
	public static Users userPayload() {
		//name
		String firstname=faker.name().firstName();
		String lastname=faker.name().lastName();
		Name name=new Name(firstname,lastname);
		
		//geolocation
		String lat=faker.address().latitude();
		String lonng=faker.address().longitude();
		Geolocation location=new Geolocation(lat,lonng);
		
		//address
		String city=faker.address().city();
		String street=faker.address().streetName();
		int number=random.nextInt(100);
		String zipcode=faker.address().zipCode();
		Address address=new Address(city,street,number,zipcode,location);
		
		//User
		String email=faker.internet().emailAddress();
		String username=faker.name().username();
		String password=faker.internet().password();
		String phonenumber=faker.phoneNumber().cellPhone();
		
		//calling users pojo class
		Users user=new Users(email,username,password,name,address,phonenumber);
		
		return user;
		
	}
	
	//Carts
	public static Cart cartPayload(int userId) {
		List<CartProduct> products =new ArrayList<>();
		 //Adding one random product to the cart
		int productId=random.nextInt(100);
		int quantity=random.nextInt(10)+1;
		products.add(new CartProduct(productId,quantity));
		
		SimpleDateFormat outputFormat=new SimpleDateFormat("yyyy-MM-dd",Locale.ENGLISH);
		String date = outputFormat.format(new Date());
		
		return new Cart(userId,date,products);
	}
	
	//Login
	public static Login loginPayload() {
		String username=faker.name().username();
		String password=faker.internet().password();
		
		Login login=new Login(username,password);
		return login;
	}
}
