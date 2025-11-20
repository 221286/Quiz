package com.example.quiz.Entity;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class AnswerWrapper {
    @Id
    private Integer id;
    private String answer;
}
