package com.faq_assistant.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateFaqRequest {

    @NotBlank
    private String question;

    private String answer;

    private Long categoryId;

    private Long updatedBy;

    private Set<Long> tagIds;
}
