package com.example.demo.controller;

import com.example.demo.dto.CreateQuestionRequest;
import com.example.demo.dto.UpdateQuestionRequest;
import com.example.demo.dto.ErrorResponse;
import com.example.demo.dto.QuestionResponse;
import com.example.demo.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {
    
    @Autowired
    private QuestionService questionService;
    
    @PostMapping
    public ResponseEntity<?> createQuestion(
            @Valid @RequestBody CreateQuestionRequest request,
            @RequestHeader(value = "User-Id", defaultValue = "1") Long userId,
            BindingResult bindingResult) {
        
        try {
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                String errorMessage = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .collect(Collectors.joining(", "));
                return ResponseEntity.badRequest()
                    .body(new ErrorResponse(errorMessage, HttpStatus.BAD_REQUEST.value()));
            }
            
            QuestionResponse response = questionService.createQuestion(request, userId);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST.value()));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found") || e.getMessage().contains("access denied")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.UNAUTHORIZED.value()));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getUserQuestions(
            @RequestHeader(value = "User-Id", defaultValue = "1") Long userId) {
        
        try {
            List<QuestionResponse> questions = questionService.getUserQuestions(userId);
            return ResponseEntity.ok(questions);
            
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.UNAUTHORIZED.value()));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    
    @GetMapping("/{questionId}")
    public ResponseEntity<?> getQuestionById(
            @PathVariable Long questionId,
            @RequestHeader(value = "User-Id", defaultValue = "1") Long userId) {
        
        try {
            QuestionResponse question = questionService.getQuestionById(questionId, userId);
            return ResponseEntity.ok(question);
            
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found") || e.getMessage().contains("access denied")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.UNAUTHORIZED.value()));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    
    @PutMapping("/{questionId}")
    public ResponseEntity<?> updateQuestion(
            @PathVariable Long questionId,
            @Valid @RequestBody UpdateQuestionRequest request,
            @RequestHeader(value = "User-Id", defaultValue = "1") Long userId,
            BindingResult bindingResult) {
        
        try {
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                String errorMessage = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .collect(Collectors.joining(", "));
                return ResponseEntity.badRequest()
                    .body(new ErrorResponse(errorMessage, HttpStatus.BAD_REQUEST.value()));
            }
            
            // Validate that at least one field is provided for update
            if (isUpdateRequestEmpty(request)) {
                return ResponseEntity.badRequest()
                    .body(new ErrorResponse("At least one field must be provided for update", HttpStatus.BAD_REQUEST.value()));
            }
            
            QuestionResponse response = questionService.updateQuestion(questionId, request, userId);
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST.value()));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.NOT_FOUND.value()));
            }
            if (e.getMessage().contains("access denied")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.UNAUTHORIZED.value()));
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value()));
        }
    }
    
    private boolean isUpdateRequestEmpty(UpdateQuestionRequest request) {
        return request.getQuestionText() == null &&
               request.getQuestionType() == null &&
               request.getOptions() == null &&
               request.getCorrectAnswer() == null &&
               request.getExplanation() == null &&
               request.getTags() == null &&
               request.getDifficulty() == null &&
               request.getQuizId() == null;
    }
}
