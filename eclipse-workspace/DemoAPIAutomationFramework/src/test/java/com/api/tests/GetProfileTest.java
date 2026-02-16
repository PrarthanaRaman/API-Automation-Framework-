package com.api.tests;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UsermanagementProfile;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class GetProfileTest {
	
	@Test
	public void GetProfileInfoTest() {
		AuthService authService = new AuthService();
		Response response = authService.login(new LoginRequest("Prarthana", "Prarthu28@R"));
		LoginResponse loginRes = response.as(LoginResponse.class);
		System.out.println(loginRes.getToken());
		
		UsermanagementProfile UserManagementProfile = new UsermanagementProfile();
		response = UserManagementProfile.getProfile(loginRes.getToken());
		System.out.println(response.asPrettyString());
		
		System.out.println("==================================");
		
		UserProfileResponse userProfileResponse = response.as(UserProfileResponse.class);
		System.out.println(userProfileResponse.getUsername());
		
	} 

}

