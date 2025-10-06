package com.example.QUIZ_SERVICE.Feign;

import com.example.QUIZ_SERVICE.Entity.Question;
import com.example.QUIZ_SERVICE.Models.Question_Wrapper;
import com.example.QUIZ_SERVICE.Models.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "QUESTION-SERVICE")
public interface Quiz_Interface {

    @GetMapping(path = "question/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(
            @RequestParam String categoryName,
            @RequestParam Integer numQuestions);

    @GetMapping("/question/{id}")
    ResponseEntity<Question> getQuestionById(@PathVariable Integer id);


    // Give the questions for the Quiz (questionId)
    @PostMapping(path = "question/getQuestions")
    public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId(@RequestBody List<Integer>questionIds);

    // Get Score
    @PostMapping(path = "question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);

}
