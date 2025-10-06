package com.example.QUIZ_SERVICE.Repository;

import com.example.QUIZ_SERVICE.Entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Quiz_Repo extends JpaRepository<Quiz , Integer> {
}
