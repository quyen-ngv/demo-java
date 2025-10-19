package com.example.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.List;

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
    
    // Constructors
    public CreateQuestionRequest() {}
    
    // Getters and Setters
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public String getQuestionType() {
        return questionType;
    }
    
    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }
    
    public List<QuestionOptionDto> getOptions() {
        return options;
    }
    
    public void setOptions(List<QuestionOptionDto> options) {
        this.options = options;
    }
    
    public String getCorrectAnswer() {
        return correctAnswer;
    }
    
    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
    
    public String getExplanation() {
        return explanation;
    }
    
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
    
    public List<String> getTags() {
        return tags;
    }
    
    public void setTags(List<String> tags) {
        this.tags = tags;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    public Long getQuizId() {
        return quizId;
    }
    
    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }
}
