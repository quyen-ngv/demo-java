package com.example.demo.repository;

import com.example.demo.entity.Question;
import com.example.demo.entity.Quiz;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    
    List<Question> findByUser(User user);
    
    List<Question> findByUserId(Long userId);
    
    List<Question> findByQuiz(Quiz quiz);
    
    List<Question> findByQuizId(Long quizId);
    
    Optional<Question> findByIdAndUser(Long id, User user);
    
    @Query("SELECT q FROM Question q WHERE q.user.id = :userId AND (:tag IS NULL OR :tag MEMBER OF q.tags)")
    List<Question> findByUserIdAndTag(@Param("userId") Long userId, @Param("tag") String tag);
    
    @Query("SELECT q FROM Question q WHERE q.user.id = :userId AND q.difficulty = :difficulty")
    List<Question> findByUserIdAndDifficulty(@Param("userId") Long userId, @Param("difficulty") Question.Difficulty difficulty);
}
