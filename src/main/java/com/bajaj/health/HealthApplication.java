package com.bajaj.health;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@SpringBootApplication
public class HealthApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(HealthApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("--- STARTING TASK ---");

        RestTemplate restTemplate = new RestTemplate();
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        // TODO: Replace with your actual data
        Map<String, Object> requestBody = Map.of(
                "name", "Your Name",
                "regNo", "REC12347",
                "email", "yourname@example.com"
        );

        try {
            System.out.println("Step 1: Registering...");
            ResponseEntity<Map> response = restTemplate.postForEntity(url, requestBody, Map.class);

            String webhookUrl = (String) response.getBody().get("webhook");
            String token = (String) response.getBody().get("accessToken");

            System.out.println("Step 2: Webhook received -> " + webhookUrl);

            // TODO: Replace with your solved SQL query
            String myQuery = "SELECT * FROM students WHERE marks > 80";

            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> finalRequest = new HttpEntity<>(
                    Map.of("finalQuery", myQuery), headers
            );

            System.out.println("Step 3: Submitting to " + webhookUrl);
            ResponseEntity<String> finalResponse = restTemplate.postForEntity(
                    "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA",
                    finalRequest,
                    String.class
            );

            System.out.println("Step 4: Done! Status: " + finalResponse.getStatusCode());

        } catch (Exception e) {
            System.out.println("ERROR OCCURRED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}