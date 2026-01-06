package com.ibm.climate;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CityClimateTest {
	
	
  @Test
  public void GetCityClimateDetails() {
	  
	  RestAssured.baseURI = "https://demoqa.com/utilities/weather/city";
	  
	  RequestSpecification httpReq = RestAssured.given();
	  Response resp = httpReq.request(Method.GET, "/Asansol");
	  String responce = resp.body().asString();
//	  System.out.println(responce);
//	  System.out.println(resp.time());
//	  System.out.println(resp.asPrettyString());
//	  System.out.println(resp.getStatusCode());
//	  System.out.println(resp.contentType());
	  
	  

	  Headers headers = resp.headers();
	  for(Header h : headers) {
		  System.out.println("Header name : " + h.getName() + " | Value : " + h.getValue());
	  }
	  //System.out.println(resp.jsonPath());
	  
  }
}
