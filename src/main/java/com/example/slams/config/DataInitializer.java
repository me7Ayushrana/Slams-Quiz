package com.example.slams.config;

import com.example.slams.model.*;
import com.example.slams.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;
    private final TopicRepository topicRepository;
    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, SubjectRepository subjectRepository,
            TopicRepository topicRepository, QuestionRepository questionRepository,
            QuizRepository quizRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.subjectRepository = subjectRepository;
        this.topicRepository = topicRepository;
        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // 1. Create Default User
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .role("ROLE_ADMIN")
                    .build();
            userRepository.save(admin);
        }

        // 2. Create Subjects, Topics, and Quizzes if empty
        if (subjectRepository.count() == 0) {
            // Subject 1: Java
            Subject java = createSubject("Java Programming", "Master the core concepts of Java and Spring Boot.");
            Topic spring = createTopic("Spring Framework", java);
            createQuiz("Spring Fundamentals", spring, List.of(
                    createQuestion("What does @SpringBootApplication annotation do?",
                            "Configures only Spring MVC",
                            "Enables auto-configuration, component scan, and configuration",
                            "Connects to the database automatically", "Compiles the code", "B", spring),
                    createQuestion("Which tool is used for dependency management in Java?",
                            "NPM", "Pip", "Maven", "Composer", "C", spring)));

            // Subject 2: Web Development
            Subject web = createSubject("Web Development", "Build modern, responsive websites.");
            Topic frontend = createTopic("Frontend Basics", web);
            createQuiz("HTML & CSS Quiz", frontend, List.of(
                    createQuestion("What does HTML stand for?",
                            "HyperText Markup Language", "Hyperlink Text Management Language",
                            "Home Tool Markup Language", "Hyperlink and Text Markup Language", "A", frontend),
                    createQuestion("Which CSS property controls text size?",
                            "font-style", "text-size", "font-size", "text-style", "C", frontend),
                    createQuestion("What is the correct HTML element for the largest heading?",
                            "<head>", "<h6>", "<heading>", "<h1>", "D", frontend)));

            // Subject 3: Databases
            Subject db = createSubject("Databases", "Relational and Non-Relational database management.");
            Topic sql = createTopic("SQL Fundamentals", db);
            createQuiz("SQL Hero Quiz", sql, List.of(
                    createQuestion("Which SQL statement is used to extract data from a database?",
                            "GET", "OPEN", "SELECT", "EXTRACT", "C", sql),
                    createQuestion("Which SQL keyword is used to sort the result-set?",
                            "SORT BY", "ORDER", "ORDER BY", "GROUP BY", "C", sql),
                    createQuestion("What is a PRIMARY KEY?",
                            "A key that can be null", "A unique identifier for a record", "A foreign key index",
                            "A field that allows duplicates", "B", sql)));
        }
    }

    private Subject createSubject(String name, String desc) {
        Subject s = new Subject();
        s.setName(name);
        s.setDescription(desc);
        return subjectRepository.save(s);
    }

    private Topic createTopic(String name, Subject s) {
        Topic t = new Topic();
        t.setName(name);
        t.setSubject(s);
        return topicRepository.save(t);
    }

    private void createQuiz(String title, Topic t, List<Question> questions) {
        Quiz q = new Quiz();
        q.setTitle(title);
        q.setTopic(t);
        quizRepository.save(q);
        for (Question question : questions) {
            question.setTopic(t);
            questionRepository.save(question);
        }
    }

    private Question createQuestion(String text, String o1, String o2, String o3, String o4, String correct, Topic t) {
        Question q = new Question();
        q.setQuestionText(text);
        q.setOptionA(o1);
        q.setOptionB(o2);
        q.setOptionC(o3);
        q.setOptionD(o4);
        q.setCorrectOption(correct);
        q.setTopic(t);
        return q;
    }
}
