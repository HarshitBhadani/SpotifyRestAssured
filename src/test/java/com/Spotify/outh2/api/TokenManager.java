package com.Spotify.outh2.api;

import java.util.HashMap;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class TokenManager {
	
	@Step
	public static String Renewtoken() {
		
		HashMap<String, String> formParam = new HashMap<>();
		formParam.put("client_id", "b9c81d726a254505a3a51a44c27c36b0");
		formParam.put("client_secret", "b856e87f338d431f909f86dc5f9d2498");
		formParam.put("refresh_token", "AQDZpfv7g1NWRJ5BIcte4QnyfM54pTMz0tEEnu8n7csTeDQDyf711EwHDE_BQETc4MxdOzPns5gvlVd31N4LscAVgXfABYGE9Pu8M8aIZIGTbWHNboGiO_D69DdxK7p_w8U");
		formParam.put("grant_type", "refresh_token");
		
		Response response = RestResource.postToken(formParam);
		return response.path("access_token");
	}

}
