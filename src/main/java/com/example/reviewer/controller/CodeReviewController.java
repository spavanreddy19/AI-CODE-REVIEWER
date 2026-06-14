package com.example.reviewer.controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class CodeReviewController {

    private final String API_KEY =
            "YOUR_API_KEY";

   @PostMapping("/review")
public String reviewCode(@RequestBody String code) {

    try {

        String prompt =
    "You are an expert Java code reviewer. " +
    "Analyze the following code and provide:\\n" +
    "1. Bugs or errors\\n" +
    "2. Explanation\\n" +
    "3. Optimized code\\n" +
    "4. Short improvement tips\\n\\n" +
    "Code:\\n" + code;

        String escapedPrompt = prompt
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");

        String body = """
        {
          "model": "llama-3.1-8b-instant",
          "messages": [
            {
              "role": "user",
              "content": "%s"
            }
          ]
        }
        """.formatted(escapedPrompt);

        HttpRequest request =
                HttpRequest.newBuilder()

                .uri(URI.create(
                        "https://api.groq.com/openai/v1/chat/completions"
                ))

                .header(
                        "Content-Type",
                        "application/json"
                )

                .header(
                        "Authorization",
                        "Bearer " + API_KEY
                )

                .POST(
                        HttpRequest.BodyPublishers
                                .ofString(body)
                )

                .build();

        HttpClient client =
                HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers
                                .ofString()
                );

        String responseBody = response.body();

      int start =
        responseBody.indexOf("\"content\":\"")
                + 11;

int end =
        responseBody.indexOf("\"}", start);

String aiResponse =
        responseBody.substring(start, end);

        aiResponse = aiResponse
        .replace("\\n", "\n")
        .replace("\\\"", "\"")
        .replace("\\u003c", "<")
        .replace("\\u003e", ">")
        .replace("\\u0026", "&");

        return aiResponse;

    } catch (Exception e) {

        return e.getMessage();
    }
}
}