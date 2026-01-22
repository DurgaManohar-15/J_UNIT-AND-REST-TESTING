package com;

import org.junit.jupiter.api.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiTesting {
	@Test
	void apiTest() {
		Response r = RestAssured
		.given() //this is for response block
			.get("https://jsonplaceholder.typicode.com/posts")
		.then()	// this is for response block
			.statusCode(200)
			.extract()
			.response();
			
		System.out.println(r.asPrettyString());
	};
}
