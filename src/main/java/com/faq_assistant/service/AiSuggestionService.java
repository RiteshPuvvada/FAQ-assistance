package com.faq_assistant.service;

import lombok.RequiredArgsConstructor;
import okhttp3.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiSuggestionService {

    @Value("${groq.api.key}")
    private String apiKey;

    private final OkHttpClient client = new OkHttpClient();

    public String generateDraftAnswer(String question) throws Exception {

        JSONObject bodyJson = new JSONObject()
                .put("model", "llama3-8b-8192")
                .put("messages", new org.json.JSONArray()
                        .put(new JSONObject()
                                .put("role", "user")
                                .put("content", "Write a helpful FAQ answer for: " + question)
                        )
                );

        RequestBody body = RequestBody.create(
                bodyJson.toString(),
                MediaType.parse("application/json")
        );

        Request request = new Request.Builder()
                .url("https://api.groq.com/openai/v1/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .post(body)
                .build();

        Response response = client.newCall(request).execute();
        String responseText = response.body().string();

        JSONObject json = new JSONObject(responseText);
        return json.getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content");
    }
}
