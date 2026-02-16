package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

@Listeners(com.api.listners.TestListeners.class)
public class LoginAPITest {

	
	@Test(description = "verify that the login page is working correctly")
	public void LoginTest() {
		LoginRequest loginRequest = new LoginRequest("uday@123", "uday@123");
		AuthService authService = new AuthService();
		Response response = authService.login(loginRequest); //payload(body of API)
		LoginResponse loginResponse = response.as(LoginResponse.class); 
		System.out.println(response.asPrettyString());
		System.out.println(loginResponse.getToken());
		
		Assert.assertTrue( loginResponse.getToken() != null	);
		Assert.assertEquals(loginResponse.getEmail(), "uday123@gmail.com");
		Assert.assertEquals(loginResponse.getId(), 1007);
	}
	
	
}
