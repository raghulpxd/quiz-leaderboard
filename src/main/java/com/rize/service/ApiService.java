package com.rize.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

import com.rize.model.ApiResponse;
import com.rize.model.LeaderboardEntry;

public class ApiService {

    private static final String BASE_URL = "https://devapigw.vidalhealthtpa.com/srm-quiz-task";
    private static final String REG_NO = "RA2311030020152"; // <-- replace this

    private HttpClient client = HttpClient.newHttpClient();

    // Ignore unknown fields (fixes your earlier error)
    private ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    // ✅ GET API (poll messages)
    public ApiResponse getMessages(int poll) throws Exception {
        String url = BASE_URL + "/quiz/messages?regNo=" + REG_NO + "&poll=" + poll;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(response.body(), ApiResponse.class);
    }

    // ✅ POST API (submit leaderboard)
    public void submitLeaderboard(List<LeaderboardEntry> leaderboard) throws Exception {

        String url = BASE_URL + "/quiz/submit";

        // Create JSON body
        String jsonBody = mapper.writeValueAsString(
                Map.of(
                        "regNo", REG_NO,
                        "leaderboard", leaderboard
                )
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Submission Response:");
        System.out.println(response.body());
    }
}