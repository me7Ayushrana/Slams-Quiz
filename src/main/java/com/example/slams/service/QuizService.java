package com.example.slams.service;

import com.example.slams.dto.QuizSubmission;
import com.example.slams.model.*;
import com.example.slams.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AttemptRepository attemptRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    public QuizService(QuizRepository quizRepository, QuestionRepository questionRepository,
                       AttemptRepository attemptRepository, ResultRepository resultRepository,
                       UserRepository userRepository) {
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.attemptRepository = attemptRepository;
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Attempt submitQuiz(QuizSubmission submission, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Quiz quiz = quizRepository.findById(submission.getQuizId()).orElseThrow();

        Attempt attempt = new Attempt();
        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setStartTime(LocalDateTime.now().minusMinutes(10)); // Mocking start time
        attempt.setEndTime(LocalDateTime.now());
        
        List<Result> results = new ArrayList<>();
        int score = 0;

        for (QuizSubmission.AnswerDTO answerDTO : submission.getAnswers()) {
            Question question = questionRepository.findById(answerDTO.getQuestionId()).orElseThrow();
            boolean isCorrect = question.getCorrectOption().equalsIgnoreCase(answerDTO.getSelectedOption());
            
            if (isCorrect) score++;

            Result result = new Result();
            result.setAttempt(attempt);
            result.setQuestion(question);
            result.setChosenOption(answerDTO.getSelectedOption());
            result.setIsCorrect(isCorrect);
            results.add(result);
        }

        attempt.setScore(score);
        attempt.setResults(results);
        
        return attemptRepository.save(attempt);
    }
}
