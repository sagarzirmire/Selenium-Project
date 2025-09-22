package restAssured.restAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class FirstRestAssuredProgram {

	@Test
	public void getMethod() {
		
		RestAssured.baseURI="https://reqres.in/";
		
		String response =given().header("x-api-key","reqres-free-v1").
		when().get("api/users?page=2").
		then().assertThat().statusCode(200).
		extract().response().asString();
		
		System.out.println(response);
		
		
	}
}
