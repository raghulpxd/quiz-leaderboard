QUIZ LEADERBOARD SYSTEM

Overview

This project implements a backend system that interacts with an external quiz API to generate a leaderboard.
It polls data multiple times, handles duplicate responses, aggregates scores, and submits the final result.
The assignment simulates real-world distributed system behavior where duplicate API responses may occur.


Objective

* Poll the API 10 times (poll index 0–9)
* Handle duplicate data correctly
* Aggregate scores per participant
* Generate a leaderboard sorted by total score
* Compute total score across all users
* Submit the final leaderboard

Tech Stack

* Java (JDK 17+)
* Maven
* Jackson (for JSON parsing)
* Java HttpClient (for API calls)

Workflow

1. Polling API

   * Endpoint: `/quiz/messages`
   * Called 10 times with `poll=0` to `poll=9`
   * Maintains a 5-second delay between calls

2. Deduplication

   * Each event is uniquely identified using:

     ```
     roundId + participant
     ```
   * Duplicate events are ignored

3. Score Aggregation

   * Scores are summed per participant using a HashMap

4. Leaderboard Generation

   * Converted into a list
   * Sorted in descending order of total score

5. Submission

   * Endpoint: `/quiz/submit`
   * Sends:

     * regNo
     * leaderboard (participant + totalScore)


Project Structure

quiz-leaderboard/
 ├── src/main/java/com/rize/
 │    ├── Main.java
 │    ├── model/
 │    │    ├── Event.java
 │    │    ├── ApiResponse.java
 │    │    └── LeaderboardEntry.java
 │    └── service/
 │         └── ApiService.java
 ├── pom.xml
 └── README.md

How to Run

Option 1: Using VS Code

* Open project folder
* Run `Main.java`

Option 2: Using Maven


mvn compile
mvn exec:java

Key Concepts

  Deduplication Logic

  To avoid double counting:

    String key = roundId + "_" + participant;

  A Set is used to track processed entries.


API Handling

* GET requests for polling data
* POST request for submission
* JSON parsing handled via Jackson

Important Notes

* Duplicate API responses are expected and handled
* Submission should be done only once
* A delay of 5 seconds between API calls is mandatory

Output

* Leaderboard printed in console
* Total score displayed
* Submission response received from API

Example Output

Leaderboard:

Alice → 100
Bob → 120

Total Score: 220

Conclusion

This project demonstrates:

* API integration
* Handling duplicate data in distributed systems
* Data aggregation and sorting
* Clean project structuring using Java and Maven

Author

  RAGHUL PREMANAND
  RA2311030020152
