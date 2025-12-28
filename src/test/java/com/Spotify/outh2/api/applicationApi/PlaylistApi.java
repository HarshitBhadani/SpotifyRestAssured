package com.Spotify.outh2.api.applicationApi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import com.Spotify.outh2.api.RestResource;
import com.Spotify.outh2.api.SpecBuilder;
import com.Spotify.outh2.pojo.Playlist;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class PlaylistApi {
	
	@Step
	public static Response post(Playlist requestPlaylist) {
		return RestResource.post(requestPlaylist, "/users/31ytd5ljatwpnfuxrtpna6fap7i4/playlists");
	}
	
	@Step
	public static Response get(String playListId) {
		return RestResource.get("playlists/"+playListId);
	}
	
	@Step
	public static Response update(Playlist requestPlaylist,String playListId) {
		return RestResource.update(requestPlaylist, "/playlists/"+playListId);
	}

}
