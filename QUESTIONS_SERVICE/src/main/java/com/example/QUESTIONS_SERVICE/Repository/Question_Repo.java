package com.example.QUESTIONS_SERVICE.Repository;

import com.example.QUESTIONS_SERVICE.Entity.Question;
import feign.Param;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface Question_Repo extends JpaRepository<Question , Integer> {

    List<Question> findByCategory(String category);

//    @Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :num", nativeQuery = true)
//    List<Integer> findRandomQuestionsByCategory( String category,  int num);

    @Query(value = "SELECT q.id FROM Question q WHERE q.category = :category ORDER BY function('RANDOM')")
    List<Integer> findRandomQuestionsByCategory(@Param("category") String category, Pageable pageable);

}
