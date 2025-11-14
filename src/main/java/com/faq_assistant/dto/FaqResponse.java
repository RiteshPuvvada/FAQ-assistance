package com.faq_assistant.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaqResponse {

    private Long id;
    private String question;
    private String answer;

    private CategoryDTO category;
    private UserDTO createdBy;
    private UserDTO updatedBy;

    private Set<TagDTO> tags;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
