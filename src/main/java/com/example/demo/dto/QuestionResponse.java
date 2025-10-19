package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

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
    
    // Constructors
    public QuestionResponse() {}
    
    public QuestionResponse(String questionId, String questionText, String questionType, 
                           List<QuestionOptionDto> options, String correctAnswer, 
                           String explanation, List<String> tags, String difficulty, 
                           LocalDateTime createdAt) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.questionType = questionType;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
        this.tags = tags;
        this.difficulty = difficulty;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public String getQuestionId() {
        return questionId;
    }
    
    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }
    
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
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
