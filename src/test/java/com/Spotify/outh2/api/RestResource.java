package com.Spotify.outh2.api;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import com.Spotify.outh2.pojo.Playlist;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RestResource {
	
	
	public static Response postToken(HashMap<String , String> formParam) {
		Response response = RestAssured.given().
			baseUri("https://accounts.spotify.com").
			contentType(ContentType.URLENC).
			formParams(formParam).
			when().post("/api/token").
			then().extract().response();
		
		return response;
	}
	
	public static Response post(Object requestPlaylist,String path) {
		Response response = given(SpecBuilder.getRequestSpec()).
				body(requestPlaylist).
				when().post(path).
				then().spec(SpecBuilder.getResponseSpec()).
				extract().
				response();
		return response;
	}
	
	public static Response get(String path) {
		Response response = given(SpecBuilder.getRequestSpec()).
				when().get(path).
				then().spec(SpecBuilder.getResponseSpec()).
				extract().response();
		return response;
	}
	
	public static Response update(Playlist requestPlaylist,String path) {
		Response response = given(SpecBuilder.getRequestSpec()).
				body(requestPlaylist).
				when().put(path).
				then().spec(SpecBuilder.getResponseSpec()).
				extract().response();
		return response;
	}
	
	

}
