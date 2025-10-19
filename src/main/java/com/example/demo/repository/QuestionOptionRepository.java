package com.example.demo.repository;

import com.example.demo.entity.QuestionOption;
import com.example.demo.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionOptionRepository extends JpaRepository<QuestionOption, Long> {
    
    List<QuestionOption> findByQuestion(Question question);
    
    List<QuestionOption> findByQuestionId(Long questionId);
    
    List<QuestionOption> findByQuestionAndIsCorrect(Question question, Boolean isCorrect);
}
