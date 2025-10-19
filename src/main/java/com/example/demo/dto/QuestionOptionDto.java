package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOptionDto {
    
    @NotBlank(message = "Option text is required")
    private String optionText;
    
    @NotNull(message = "Is correct flag is required")
    private Boolean isCorrect;
}
