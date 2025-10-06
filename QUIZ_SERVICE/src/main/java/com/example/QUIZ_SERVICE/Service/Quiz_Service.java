package com.example.QUIZ_SERVICE.Service;

import com.example.QUIZ_SERVICE.Entity.Question;
import com.example.QUIZ_SERVICE.Entity.Quiz;
import com.example.QUIZ_SERVICE.Feign.Quiz_Interface;
import com.example.QUIZ_SERVICE.Models.Question_Wrapper;
import com.example.QUIZ_SERVICE.Models.Response;
import com.example.QUIZ_SERVICE.Repository.Quiz_Repo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class Quiz_Service {

    @Autowired
    private Quiz_Repo quizRepo;

    private final Quiz_Interface quizInterface;

    public ResponseEntity<String> createQuiz(String categoryName, Integer numQuestions, String title) {
        List<Integer> questionIds = quizInterface.getQuestionsForQuiz(categoryName, numQuestions).getBody();

        if (questionIds == null || questionIds.isEmpty()) {
            return new ResponseEntity<>("No questions found for category", HttpStatus.BAD_REQUEST);
        }

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionIds);

        quizRepo.save(quiz);

        return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
    }

    public List<List<Question_Wrapper>> getQuestionsForQuiz(Integer quizId) {
        System.out.println("Fetching questions for quiz ID: " + quizId);
        Quiz quiz = quizRepo.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        return quiz.getQuestionIds().stream()
                .map(id -> quizInterface.getQuestionsFromId(Collections.singletonList(id)).getBody())
                .filter(Objects::nonNull)
                .collect(Collectors.toList()).reversed();
    }



//    public ResponseEntity<List<Question_Wrapper>> getQuestions(Integer id) {
//        Quiz quiz = quizRepo.findById(id).get();
//        List<Integer> questionIds = quiz.getQuestionIds();
//        quizInterface.getQuestionsFromId(questionIds);
//        ResponseEntity <List<Question_Wrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
//
//
//        return  questions;
//    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

        return quizInterface.getScore(responses);
    }

    public ResponseEntity<List<Quiz>> getAllQuizzes() {
        try {
            return new ResponseEntity<>(quizRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
    }
}
