package com.faq_assistant.controller;

import com.faq_assistant.AbstractPostgresTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
public class FaqControllerTest extends AbstractPostgresTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetFaqById() throws Exception {
        mockMvc.perform(get("/faqs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testSearchFaqs() throws Exception {
        mockMvc.perform(get("/faqs")
                        .param("search", "password")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateFaq() throws Exception {
        String json = """
                {
                    "question": "How do I change email?",
                    "answer": "Go to settings.",
                    "categoryId": 1,
                    "createdBy": 1,
                    "updatedBy": 1,
                    "tagIds": [1,2]
                }
                """;

        mockMvc.perform(post("/faqs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.question").value("How do I change email?"));
    }
}
