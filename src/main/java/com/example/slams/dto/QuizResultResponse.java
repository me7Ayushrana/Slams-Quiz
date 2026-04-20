package com.example.slams.dto;

public class QuizResultResponse {
    private int score;
    private int totalQuestions;
    private Long attemptId;

    public QuizResultResponse(int score, int totalQuestions, Long attemptId) {
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.attemptId = attemptId;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public Long getAttemptId() {
        return attemptId;
    }
}
