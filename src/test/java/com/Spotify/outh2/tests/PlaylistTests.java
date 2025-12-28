package com.Spotify.outh2.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.Spotify.outh2.api.SpecBuilder;
import com.Spotify.outh2.api.applicationApi.PlaylistApi;
import com.Spotify.outh2.pojo.Playlist;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.*;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

@SuppressWarnings("unused")
@Epic("Spotify API automation oauth")
@Feature("PlayList API")
public class PlaylistTests {
	
	@SuppressWarnings("unlikely-arg-type")
	@Test(description = "Create a Spotify playlist using RestAPI")
	@Issue("Issue-1")
	@TmsLink("TMSLink-1")
	@Story("STRY-3902")
	public void createPlaylist() {
		Playlist requestPlaylist = new Playlist().
				setName("Testing Playlist1").
				setDescription("New playlist description").
				setPublic(false);
		 
		Response response = PlaylistApi.post(requestPlaylist);
		assertThat(response.getStatusCode(), is(201));
		
		Playlist responsePlaylist = response.as(Playlist.class);
		
		System.out.println("Get Name :"+responsePlaylist.getName()+" : "+requestPlaylist.getName());
		System.out.println("Get Desc :"+responsePlaylist.getDescription()+" : "+requestPlaylist.getDescription());
		
		assertThat(responsePlaylist.getName().trim(), is(requestPlaylist.getName()));
		assertThat(responsePlaylist.getDescription().trim(), is(requestPlaylist.getDescription()));
	}
	
	@Description("Spotify API Automation")
	@Test(description = "Get Details of a Spotify playlist")
	@Issue("Issue-2")
	@TmsLink("TMSLink-2")
	@Story("STRY-3903")
	public void getPlaylist() {
		
		Response response = PlaylistApi.get("3zeZmt3QdaivUTFF4iJT5v");
		assertThat(response.getStatusCode(), is(200));
		
		Playlist responsePlaylist = response.as(Playlist.class);
		assertThat(responsePlaylist.getId(), is("3zeZmt3QdaivUTFF4iJT5v"));
		
	}
	
	@Description("Spotify API Automation")
	@Test(description = "Update a existing Spotify playlist")
	@Issue("Issue-3")
	@TmsLink("TMSLink-3")
	@Story("STRY-3904")
	public void updatePlaylist() {
		Playlist requestPlaylist = new Playlist().
				setName("New Playlist1").
				setDescription("Updated playlist description").
				setPublic(false);
		Response response = PlaylistApi.update(requestPlaylist, "3zeZmt3QdaivUTFF4iJT5v");
		assertThat(response.getStatusCode(), is(200));
		
	}
	
	@Description("Spotify API Automation")
	@Test(description = "Create a playlist with no name")
	@Issue("Issue-4")
	@TmsLink("TMSLink-4")
	@Story("STRY-3905")
	public void nullPlaylist() {
		Playlist requestPlaylist = new Playlist().
				setName("").
				setDescription("New playlist description").
				setPublic(false);
		
		Response response = PlaylistApi.post(requestPlaylist);
		assertThat(response.getStatusCode(), is(400));
		
	}
	
	@Description("Spotify API Automation")
	@Test(description = "Create a playlist with invalid token")
	@Issue("Issue-5")
	@TmsLink("TMSLink-5")
	@Story("STRY-3906")
	public void invalidToken() {
		given().
			baseUri("https://api.spotify.com/v1/").
			header("Authorization","Bearer "+"abc").
			contentType(ContentType.JSON).
			when().get("playlists/3zeZmt3QdaivUTFF4iJT5v").
			then().spec(SpecBuilder.getResponseSpec()).
			assertThat().
			statusCode(401).
			body("error.status", equalTo(401));
	}
	
	
}
