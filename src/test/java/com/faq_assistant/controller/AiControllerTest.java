package com.faq_assistant.controller;

import com.faq_assistant.AbstractPostgresTest;
import com.faq_assistant.service.AiSuggestionService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
public class AiControllerTest extends AbstractPostgresTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AiSuggestionService aiService;

    @Test
    void testAiSuggestAnswer() throws Exception {

        Mockito.when(aiService.generateDraftAnswer("How to reset password?"))
                .thenReturn("You can reset your password by clicking 'Forgot Password'.");

        String json = """
                {
                    "question": "How to reset password?"
                }
                """;

        mockMvc.perform(post("/faqs/suggest-answer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.draftAnswer").exists());
    }
}
