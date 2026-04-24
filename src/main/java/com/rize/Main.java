package com.rize;

import java.util.*;
import com.rize.model.*;
import com.rize.service.ApiService;

public class Main {

    public static void main(String[] args) throws Exception {

        ApiService api = new ApiService();

        Set<String> seen = new HashSet<>();
        Map<String, Integer> scores = new HashMap<>();

        for (int i = 0; i < 10; i++) {
            ApiResponse res = api.getMessages(i);

            for (Event e : res.events) {
                String key = e.roundId + "_" + e.participant;

                if (!seen.contains(key)) {
                    seen.add(key);

                    scores.put(
                        e.participant,
                        scores.getOrDefault(e.participant, 0) + e.score
                    );
                }
            }

            Thread.sleep(5000); // required delay
        }

        List<LeaderboardEntry> leaderboard = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            leaderboard.add(new LeaderboardEntry(entry.getKey(), entry.getValue()));
        }

        leaderboard.sort((a, b) -> b.totalScore - a.totalScore);

        int total = scores.values().stream().mapToInt(Integer::intValue).sum();

        System.out.println("Leaderboard:");
        for (LeaderboardEntry l : leaderboard) {
            System.out.println(l.participant + " → " + l.totalScore);
        }

        System.out.println("Total Score: " + total);
        
        api.submitLeaderboard(leaderboard);
    }
}