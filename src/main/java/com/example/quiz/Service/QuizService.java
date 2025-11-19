package com.example.quiz.Service;

import com.example.quiz.Entity.Question;
import com.example.quiz.Entity.QuestionWrapper;
import com.example.quiz.Entity.Quiz;
import com.example.quiz.Repository.QuestRepo;
import com.example.quiz.Repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizRepo quizRepo;
    @Autowired
    QuestRepo questRepo;

    public ResponseEntity<Quiz> getQuizQuestion(String category, Integer numOfQuest, String title){
        List<Question> quest= questRepo.findRandomQuestionsByCategoryAndLimit(category,numOfQuest);
        Quiz quiz= new Quiz();
        quiz.setQuizName(title);
        quiz.setQuestions(quest);
        quizRepo.save(quiz);
        return new ResponseEntity<>(quiz, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(Integer id) {
        Optional<Quiz> quiz=quizRepo.findById(id);
        List<Question> quest=quiz.get().getQuestions();
        List<QuestionWrapper> questionWrappers=new ArrayList<>();
        for(Question q:quest){
            QuestionWrapper qq= new QuestionWrapper(q.getId(),q.getQuestion(),q.getOption1(),
                    q.getOption2(),q.getOption3(),q.getOption4(),q.getAnswer());
            questionWrappers.add(qq);
        }
        return new ResponseEntity<List<QuestionWrapper>>(questionWrappers,HttpStatus.OK);
    }
}
