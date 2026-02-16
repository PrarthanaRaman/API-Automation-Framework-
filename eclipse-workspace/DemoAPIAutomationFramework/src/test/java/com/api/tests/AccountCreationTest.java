package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.SignUpRequest;

import io.restassured.internal.common.assertion.Assertion;
import io.restassured.response.Response;

public class AccountCreationTest {
	@Test
	
	public void createAccountTest() {
		SignUpRequest signUpRequest = new SignUpRequest.Builder()
		.userName("1Prarthu")
		.email("Prathu123@1gmail.com")
		.firstName("Prathu1")
		.password("123Prarthu11")
		.lastName("raman")
		.mobileNumber("1234567670")
		.build();
		
		AuthService authService = new AuthService();
		Response response = authService.signup(signUpRequest);
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
	}
	
	

}
