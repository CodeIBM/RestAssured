package com.ibm.selfTesting;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SelftTestingRestAssured {
  @Test
  public void GetData() {
	  
	  RestAssured.baseURI = "http://localhost:3000/stocks";
	  RequestSpecification httpReq = RestAssured.given();
	  Response res = httpReq.request(Method.GET);
	  String r = res.body().asPrettyString();
	  System.out.println(r);
	  	  
  }
  
  
  @Test(dependsOnMethods = {"GetData"})
  public void PostData() {
	  
	  Map<String, Object> newData = new HashMap<>();
	  newData.put("id", "555");
	  newData.put("name", "Accenture");
	  newData.put("price", 23);
	  
	  RestAssured.given().baseUri("http://localhost:3000/stocks").contentType(ContentType.JSON).body(newData).post("").then().statusCode(201);
	  	  
  }
  
  @Test(dependsOnMethods = {"PostData"})
  public void PutData() {
	  
	  Map<String, Object> PutData = new HashMap<String, Object>();
	  PutData.put("id", "12");
	  PutData.put("name", "Jaani");
	  PutData.put("price", "000000");
	  
	  RestAssured.given().baseUri("http://localhost:3000/stocks").contentType(ContentType.JSON).body(PutData).put("/111");
	  
  }
  
  @Test(dependsOnMethods = {"PutData"})
  public void Patch() {
	  
	  Map<String, Object> PatchData = new HashMap<String, Object>();
//	  PatchData.put("id", "12");
	  PatchData.put("name", "Mhan");
//	  PatchData.put("price", "000000");
	  
	  RestAssured.given().baseUri("http://localhost:3000/stocks").contentType(ContentType.JSON).body(PatchData).patch("/15");
	  	  
  }
  
  @Test(dependsOnMethods = {"Patch"})
  public void DeleteData() {
	  
	  RestAssured.baseURI = "http://localhost:3000/stocks";
	  RequestSpecification hr = RestAssured.given();
	  Response response = hr.delete("/000000");
	  
  }

}


//*******************************************************************************************************************
//
//package com.ibm.selfTesting;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import org.testng.annotations.Test;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//import static io.restassured.RestAssured.given;
//import static org.hamcrest.Matchers.*;
//
//public class SelftTestingRestAssured {
//
//    @Test
//    public void CheckFunctionalities() {
//        RestAssured.baseURI = "http://localhost:3000";
//
//        Response res = given().log().uri()
//            .get("/stocks");
//
//        System.out.println(res.asPrettyString());
//
//        // Basic assertions
//        res.then().statusCode(anyOf(is(200), is(304)))  // adjust based on your server
//            .contentType(containsString("application/json"));
//    }
//
//    @Test
//    public void addData() {
//        // ✅ Correct generics
//        Map<String, Object> newData = new HashMap<>();
//        newData.put("id", "108");
//        newData.put("name", "Tower");
//        newData.put("price", 99999);
//
//        // ✅ Use baseUri without resource; add resource in post()
//        Response resp = given()
//            .baseUri("http://localhost:3000")
//            .contentType(ContentType.JSON) // sets Content-Type: application/json
//            .accept(ContentType.JSON)      // ask for JSON response
//            .body(newData)
//            .log().all()
//            .post("/stocks");              // ✅ string path
//
//        // ✅ Assert with the Response
//        resp.then()
//            .log().all()
//            .statusCode(anyOf(is(201), is(200)))    // many servers return 201 Created for POST
//            .body("id", equalTo("108"))
//            .body("name", equalTo("Tower"))
//            .body("price", equalTo(99999));
//    }
//}



