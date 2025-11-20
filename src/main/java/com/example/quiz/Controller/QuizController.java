package com.example.quiz.Controller;


import com.example.quiz.Entity.AnswerWrapper;
import com.example.quiz.Entity.Question;
import com.example.quiz.Entity.QuestionWrapper;
import com.example.quiz.Entity.Quiz;
import com.example.quiz.Service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    QuizService quizService;

    QuizController(QuizService quizService){
        this.quizService =quizService;
    }

    @PostMapping("/create")
    public ResponseEntity<Quiz> addQuizQuestion(@RequestParam String category,
                                                @RequestParam Integer numOfQuest,
                                                @RequestParam String title){
        return quizService.getQuizQuestion(category,numOfQuest,title);
    }
    @GetMapping("/quizQuest/{id}")
    public ResponseEntity<List<QuestionWrapper>> getAllQuestion(@PathVariable Integer id){
        return quizService.getQuizQuestion(id);
    }
    @PostMapping("/countScore/{id}")
    public ResponseEntity<Integer> getScore(@RequestBody List<AnswerWrapper> answerWrapper,
                                            @PathVariable Integer id){
      return   quizService.getQuizScore(answerWrapper,id);
    }
}
