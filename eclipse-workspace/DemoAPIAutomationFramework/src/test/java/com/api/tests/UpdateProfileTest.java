package com.api.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.base.UsermanagementProfile;
import com.api.models.request.LoginRequest;
import com.api.models.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class UpdateProfileTest {
 
	@Test
	public void UpdateProfileTest() {
		AuthService authService = new AuthService();
		Response response = authService.login(new LoginRequest("Prarthana", "Prarthu28@R"));
		LoginResponse loginRes = response.as(LoginResponse.class);
		System.out.println(response.asPrettyString());
		
		System.out.println("-------------------------------------------------");
		
		UsermanagementProfile UserManagementProfile = new UsermanagementProfile();
		response = UserManagementProfile.getProfile(loginRes.getToken());
		System.out.println(response.asPrettyString());
		UserProfileResponse UserProfileresponse =   response.as(UserProfileResponse.class);
		assertEquals(UserProfileresponse, "Prarthana");
		
		System.out.println("-------------------------------------------------");

		ProfileRequest profileRequest = new ProfileRequest.Builder()
				.firstName("shalu")
				.lastName("vikas")
				.email("prarthanaraman57@gmail.com")
				.mobileNumber("67472728728")
				.build();
		
		response = UserManagementProfile.UpdateProfile(loginRes.getToken(), profileRequest);
		
		System.out.println(response.asPrettyString());
	}
}
