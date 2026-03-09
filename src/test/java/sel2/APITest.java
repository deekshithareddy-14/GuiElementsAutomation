package sel2;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
 
@SuppressWarnings("unused")
public class APITest
{
 
	@Test
	
	public void getUserTest()
	{
			given()
			.when().get("https://dummyjson.com/products")
			.then()
			.statusCode(200)
			.body("data.id", equalTo(2));
		
	}
	
}
 