package com.example.quiz.Controller;


import com.example.quiz.Entity.Question;
import com.example.quiz.Service.QuestLog;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Quest {
    QuestLog quizLog;

    Quest(QuestLog quizLog){
        this.quizLog=quizLog;

    }

    @GetMapping("/quizQuestion")
    public ResponseEntity<List<Question>> getQuizQuestion(){

        return quizLog.getAllQuestions() ;
    }
    @GetMapping("/quizQuestion/{category}")
    public List<Question> getQuizQuestionBYCategory(@PathVariable String category){
        return quizLog.getByCategory(category);

    }

    @PostMapping("quizQuestion/addQuestion")
    public ResponseEntity<Question> addQuizQuestion(@RequestBody Question question){
        Question saved= quizLog.addQuizQuestServices(question);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
