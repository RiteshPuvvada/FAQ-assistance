package com.faq_assistant.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateFaqRequest {

    @NotBlank
    private String question;

    private String answer; // can be null when using AI

    @NotNull
    private Long categoryId;

    @NotNull
    private Long createdBy;

    @NotNull
    private Long updatedBy;

    private Set<Long> tagIds;
}
