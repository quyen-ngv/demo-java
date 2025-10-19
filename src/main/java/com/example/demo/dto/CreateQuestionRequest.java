package com.example.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateQuestionRequest {
    
    @NotBlank(message = "Question text is required")
    private String questionText;
    
    @NotBlank(message = "Question type is required")
    @Pattern(regexp = "multiple_choice|pronunciation|fill_in_the_blank", 
             message = "Question type must be one of: multiple_choice, pronunciation, fill_in_the_blank")
    private String questionType;
    
    @Valid
    private List<QuestionOptionDto> options;
    
    private String correctAnswer;
    
    private String explanation;
    
    private List<String> tags;
    
    @Pattern(regexp = "easy|medium|hard", 
             message = "Difficulty must be one of: easy, medium, hard")
    private String difficulty;
    
    private Long quizId;
}
