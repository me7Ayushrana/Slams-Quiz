package com.example.slams.controller;

import com.example.slams.dto.QuizSubmission;
import com.example.slams.model.*;
import com.example.slams.repository.*;
import com.example.slams.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/quiz")
public class QuizController {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final QuizService quizService;

    public QuizController(QuizRepository quizRepository, QuestionRepository questionRepository,
            QuizService quizService) {
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.quizService = quizService;
    }

    @GetMapping("/{id}")
    public String takeQuiz(@PathVariable Long id, Model model) {
        Quiz quiz = quizRepository.findById(id).orElseThrow();
        List<Question> questions = questionRepository.findByTopicId(quiz.getTopic().getId());
        model.addAttribute("quiz", quiz);
        model.addAttribute("questions", questions);
        return "quiz";
    }

    @PostMapping("/submit")
    @ResponseBody
    public ResponseEntity<com.example.slams.dto.QuizResultResponse> submitQuiz(@RequestBody QuizSubmission submission,
            Authentication authentication) {
        Attempt attempt = quizService.submitQuiz(submission, authentication.getName());
        int score = attempt.getScore();
        int total = submission.getAnswers().size();
        return ResponseEntity.ok(new com.example.slams.dto.QuizResultResponse(score, total, attempt.getId()));
    }
}
