package sample.copy;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class VehicleDashboard {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
	  
	  // Setting up the Base URL
      RestAssured.baseURI="https://api.dev.c6insights.com";
      
      // Token to validate all the api's
      String token="Bearer eyJhbGciOiJIUzM4NCJ9.eyJfdSI6ImQ2NDZhY2JhLTlhYzgtNDMyOS1iZWY4LTgzNWE1MzI1Njg1OSIsIl9uIjoiUGVuc2tlOiBHZW90YWIiLCJfdXQiOiJTVVBFUl9VU0VSIiwiX3B0IjoiRlJFRSIsIl9jIjoyNTA2MTQxLCJfY24iOiJQZW5za2UgKEdlb3RhYikiLCJfb3kiOjIwMjUsIl9hIjpbIkNVXzEyMzQiLCJVUl8xMjM0IiwiVkVfMTIzNCIsIkRCXzEyMzQiLCJPUl8xMjM0IiwiUkxfMTIzNCIsIlJQXzEyMzQiLCJJTl8xMjM0IiwiU01fMTIzNCIsIk1SXzEyMzQiLCJQQl8xMjM0IiwiVFNQXzEyMzQiXSwiX2lpZCI6ImQzZDg5Y2FkLTEwNTctNGI5MS1hZTYxLTY0MGE1NjEyNjdjOCIsIl9pYnkiOiJ2aXNoYWwiLCJqdGkiOiJkNTRkMWRhMS04NjY4LTRlZjktYjQ2ZC03ZTZmNzBlZWFjMDIiLCJpYXQiOjE3NjI3NTQ1MDUsImV4cCI6MTc2MjgzODUwNX0.1v1h1MtXCd7__vD-BDAFCWcz0YHjucxKzbSvC29b4pV8kmwhYYIKNFf3ietApiHm";
      
      // Calling the API
      callapi("v1/users/me",token, "Me API");
     
	}

	private static void callapi(String endPoint, String token, String apiName)
	{
		// TODO Auto-generated method stub
		
		//printing the API
		System.out.println("**********************************************");
	    System.out.println("Calling : " + apiName);
	    
	    
	    // Gets the detailed logs for the apiName
	    Response response=given()
	    		.log().all()
	    		.header("Authorization",token)
	    		.when().get(endPoint);

	    // To get the response body and the status code 
	    int statusCode=response.getStatusCode();
//	    String responseBody=response.getBody().asPrettyString();
//	    
//	    //printing the status code and the response body
//	    System.out.println("Status code :" + statusCode);
//	    System.out.println("Response Body :" + responseBody);
	    
	    // Checking code
	    if(statusCode==200)
	    {
	    	System.out.println("\n" + apiName + " Passed Succesfully with status code " + statusCode + "\n");
	    }
	    else
	    {
	    	System.out.println("\n" + apiName + " Failed to execute with status code " + statusCode + "\n");
	    }

	}

}
