package com.example.quiz.Service;


import com.example.quiz.Entity.Question;
import com.example.quiz.Repository.QuestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuestLog {
    @Autowired
    QuestRepo questionRepo;
    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public Map<String,List<Question>> getWithCategories(){
        List<Question> questionList= questionRepo.findAll();
        Map<String,List<Question>> map= questionList.stream().collect(Collectors.groupingBy(Question::getCategory));
         map.values().forEach(list-> list.sort(Comparator.comparing(Question::getOption1)));
         return map;
    }
    public List<Question> getByCategory(String category){
//        Optional<List<Question>> questionListByCategory= Optional.of(questionRepo.findAll());
        List<Question> allQuestionList= questionRepo.findAll();
        return allQuestionList.stream().filter(list->list.getCategory().trim().equalsIgnoreCase(category.trim())).collect(Collectors.toList());
    }

    public Question addQuizQuestServices(Question question) {
        Question quest=new Question();
        quest.setCategory(question.getCategory());
        quest.setOption1(question.getOption1());
        quest.setOption2(question.getOption2());
        quest.setOption3(question.getOption3());
        quest.setOption4(question.getOption4());
        quest.setQuestion(question.getQuestion());
        quest.setDifficulty_level(question.getDifficulty_level());
        quest.setAnswer(question.getAnswer());

        return questionRepo.save(quest);
    }
}
