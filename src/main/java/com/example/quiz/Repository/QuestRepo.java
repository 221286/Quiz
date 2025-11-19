package com.example.quiz.Repository;

import com.example.quiz.Entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestRepo extends JpaRepository<Question,Integer> {

    @Query(value = "Select * from Question q where q.category=:category ORDER BY RANDOM() LIMIT :numb",nativeQuery = true)
    List<Question> findRandomQuestionsByCategoryAndLimit(String category,Integer numb);

}
