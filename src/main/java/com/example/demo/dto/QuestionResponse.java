package com.example.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponse {
    
    private String questionId;
    private String questionText;
    private String questionType;
    private List<QuestionOptionDto> options;
    private String correctAnswer;
    private String explanation;
    private List<String> tags;
    private String difficulty;
    private LocalDateTime createdAt;
}
