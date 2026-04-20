package com.example.slams.repository;

import com.example.slams.model.Attempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface AttemptRepository extends JpaRepository<Attempt, Long> {
    List<Attempt> findByUserId(Long userId);

    @Query("SELECT a.quiz.title, AVG(a.score) FROM Attempt a GROUP BY a.quiz.title")
    List<Object[]> findAverageScoresByQuiz();
}
