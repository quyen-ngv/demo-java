package com.example.demo.service;

import com.example.demo.dto.CreateQuestionRequest;
import com.example.demo.dto.UpdateQuestionRequest;
import com.example.demo.dto.QuestionOptionDto;
import com.example.demo.dto.QuestionResponse;
import com.example.demo.entity.*;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.repository.QuizRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuestionService {
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private QuizRepository quizRepository;
    
    public QuestionResponse createQuestion(CreateQuestionRequest request, Long userId) {
        // Validate user exists
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Validate quiz if provided
        Quiz quiz = null;
        if (request.getQuizId() != null) {
            quiz = quizRepository.findByIdAndUser(request.getQuizId(), user)
                .orElseThrow(() -> new RuntimeException("Quiz not found or access denied"));
        }
        
        // Validate question type and options
        Question.QuestionType questionType = Question.QuestionType.fromValue(request.getQuestionType());
        validateQuestionData(request, questionType);
        
        // Create question entity
        Question question = new Question();
        question.setQuestionText(request.getQuestionText());
        question.setQuestionType(questionType);
        question.setCorrectAnswer(request.getCorrectAnswer());
        question.setExplanation(request.getExplanation());
        question.setTags(request.getTags());
        question.setUser(user);
        question.setQuiz(quiz);
        
        if (request.getDifficulty() != null) {
            question.setDifficulty(Question.Difficulty.fromValue(request.getDifficulty()));
        }
        
        // Save question first to get ID
        question = questionRepository.save(question);
        
        // Create options if provided
        List<QuestionOption> options = new ArrayList<>();
        if (request.getOptions() != null && !request.getOptions().isEmpty()) {
            for (QuestionOptionDto optionDto : request.getOptions()) {
                QuestionOption option = new QuestionOption();
                option.setOptionText(optionDto.getOptionText());
                option.setIsCorrect(optionDto.getIsCorrect());
                option.setQuestion(question);
                options.add(option);
            }
            question.setOptions(options);
        }
        
        // Save question with options
        question = questionRepository.save(question);
        
        return mapToResponse(question);
    }
    
    public List<QuestionResponse> getUserQuestions(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Question> questions = questionRepository.findByUser(user);
        return questions.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    public QuestionResponse getQuestionById(Long questionId, Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Question question = questionRepository.findByIdAndUser(questionId, user)
            .orElseThrow(() -> new RuntimeException("Question not found or access denied"));
        
        return mapToResponse(question);
    }
    
    public QuestionResponse updateQuestion(Long questionId, UpdateQuestionRequest request, Long userId) {
        // Validate user exists
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find existing question and validate ownership
        Question existingQuestion = questionRepository.findByIdAndUser(questionId, user)
            .orElseThrow(() -> new RuntimeException("Question not found or access denied"));
        
        // Validate quiz if provided
        Quiz quiz = null;
        if (request.getQuizId() != null) {
            quiz = quizRepository.findByIdAndUser(request.getQuizId(), user)
                .orElseThrow(() -> new RuntimeException("Quiz not found or access denied"));
        }
        
        // Update fields if provided
        if (request.getQuestionText() != null && !request.getQuestionText().trim().isEmpty()) {
            existingQuestion.setQuestionText(request.getQuestionText());
        }
        
        if (request.getQuestionType() != null) {
            Question.QuestionType questionType = Question.QuestionType.fromValue(request.getQuestionType());
            existingQuestion.setQuestionType(questionType);
            
            // Validate question data with new type
            validateUpdateQuestionData(request, questionType);
        }
        
        if (request.getCorrectAnswer() != null) {
            existingQuestion.setCorrectAnswer(request.getCorrectAnswer());
        }
        
        if (request.getExplanation() != null) {
            existingQuestion.setExplanation(request.getExplanation());
        }
        
        if (request.getTags() != null) {
            existingQuestion.setTags(request.getTags());
        }
        
        if (request.getDifficulty() != null) {
            existingQuestion.setDifficulty(Question.Difficulty.fromValue(request.getDifficulty()));
        }
        
        if (quiz != null) {
            existingQuestion.setQuiz(quiz);
        }
        
        // Update options if provided
        if (request.getOptions() != null) {
            // Clear existing options
            existingQuestion.getOptions().clear();
            
            // Add new options
            List<QuestionOption> newOptions = new ArrayList<>();
            for (QuestionOptionDto optionDto : request.getOptions()) {
                QuestionOption option = new QuestionOption();
                option.setOptionText(optionDto.getOptionText());
                option.setIsCorrect(optionDto.getIsCorrect());
                option.setQuestion(existingQuestion);
                newOptions.add(option);
            }
            existingQuestion.setOptions(newOptions);
        }
        
        // Validate the updated question
        if (request.getQuestionType() != null || request.getOptions() != null) {
            validateCompleteQuestion(existingQuestion);
        }
        
        // Save updated question
        Question updatedQuestion = questionRepository.save(existingQuestion);
        
        return mapToResponse(updatedQuestion);
    }
    
    private void validateUpdateQuestionData(UpdateQuestionRequest request, Question.QuestionType questionType) {
        switch (questionType) {
            case MULTIPLE_CHOICE:
                if (request.getOptions() != null) {
                    if (request.getOptions().isEmpty()) {
                        throw new IllegalArgumentException("Multiple choice questions must have options");
                    }
                    
                    long correctCount = request.getOptions().stream()
                        .mapToLong(option -> option.getIsCorrect() ? 1 : 0)
                        .sum();
                    
                    if (correctCount == 0) {
                        throw new IllegalArgumentException("Multiple choice questions must have at least one correct option");
                    }
                }
                break;
                
            case PRONUNCIATION:
            case FILL_IN_THE_BLANK:
                if (request.getCorrectAnswer() != null && request.getCorrectAnswer().trim().isEmpty()) {
                    throw new IllegalArgumentException(questionType.getValue() + " questions must have a correct answer");
                }
                break;
        }
    }
    
    private void validateCompleteQuestion(Question question) {
        switch (question.getQuestionType()) {
            case MULTIPLE_CHOICE:
                if (question.getOptions() == null || question.getOptions().isEmpty()) {
                    throw new IllegalArgumentException("Multiple choice questions must have options");
                }
                
                long correctCount = question.getOptions().stream()
                    .mapToLong(option -> option.getIsCorrect() ? 1 : 0)
                    .sum();
                
                if (correctCount == 0) {
                    throw new IllegalArgumentException("Multiple choice questions must have at least one correct option");
                }
                break;
                
            case PRONUNCIATION:
            case FILL_IN_THE_BLANK:
                if (question.getCorrectAnswer() == null || question.getCorrectAnswer().trim().isEmpty()) {
                    throw new IllegalArgumentException(question.getQuestionType().getValue() + " questions must have a correct answer");
                }
                break;
        }
    }
    
    private void validateQuestionData(CreateQuestionRequest request, Question.QuestionType questionType) {
        switch (questionType) {
            case MULTIPLE_CHOICE:
                if (request.getOptions() == null || request.getOptions().isEmpty()) {
                    throw new IllegalArgumentException("Multiple choice questions must have options");
                }
                
                long correctCount = request.getOptions().stream()
                    .mapToLong(option -> option.getIsCorrect() ? 1 : 0)
                    .sum();
                
                if (correctCount == 0) {
                    throw new IllegalArgumentException("Multiple choice questions must have at least one correct option");
                }
                break;
                
            case PRONUNCIATION:
            case FILL_IN_THE_BLANK:
                if (request.getCorrectAnswer() == null || request.getCorrectAnswer().trim().isEmpty()) {
                    throw new IllegalArgumentException(questionType.getValue() + " questions must have a correct answer");
                }
                break;
        }
    }
    
    private QuestionResponse mapToResponse(Question question) {
        List<QuestionOptionDto> optionDtos = null;
        if (question.getOptions() != null && !question.getOptions().isEmpty()) {
            optionDtos = question.getOptions().stream()
                .map(option -> new QuestionOptionDto(option.getOptionText(), option.getIsCorrect()))
                .collect(Collectors.toList());
        }
        
        return new QuestionResponse(
            question.getId().toString(),
            question.getQuestionText(),
            question.getQuestionType().getValue(),
            optionDtos,
            question.getCorrectAnswer(),
            question.getExplanation(),
            question.getTags(),
            question.getDifficulty() != null ? question.getDifficulty().getValue() : null,
            question.getCreatedAt()
        );
    }
}
