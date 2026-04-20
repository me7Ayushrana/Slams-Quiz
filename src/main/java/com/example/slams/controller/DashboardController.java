package com.example.slams.controller;

import com.example.slams.model.Subject;
import com.example.slams.repository.SubjectRepository;
import com.example.slams.repository.AttemptRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final SubjectRepository subjectRepository;
    private final AttemptRepository attemptRepository;

    public DashboardController(SubjectRepository subjectRepository, AttemptRepository attemptRepository) {
        this.subjectRepository = subjectRepository;
        this.attemptRepository = attemptRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        List<Subject> subjects = subjectRepository.findAll();
        List<Object[]> stats = attemptRepository.findAverageScoresByQuiz();
        
        model.addAttribute("subjects", subjects);
        model.addAttribute("username", authentication.getName());
        model.addAttribute("stats", stats);
        
        return "dashboard";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/dashboard";
    }
}
