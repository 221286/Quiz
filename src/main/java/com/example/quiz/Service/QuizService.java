package com.example.quiz.Service;

import com.example.quiz.Controller.Quest;
import com.example.quiz.Entity.AnswerWrapper;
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

import javax.swing.text.html.parser.Entity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public ResponseEntity<Integer> getQuizScore(List<AnswerWrapper> answerWrapper,Integer id) {
       Optional<Quiz> quiz = quizRepo.findById(id);
       List<Question> quest=quiz.get().getQuestions();
        Map<Integer,String> userMap=answerWrapper.stream().collect(Collectors.toMap(AnswerWrapper::getId,AnswerWrapper::getAnswer));
       int count =(int) quest.stream().filter((n)->{
           String userAnswer=userMap.get(n.getId());
           return userAnswer!=null &&userAnswer.equalsIgnoreCase(n.getAnswer());
       }).count();
    return  new ResponseEntity<>(count, HttpStatus.OK);
    }
}
