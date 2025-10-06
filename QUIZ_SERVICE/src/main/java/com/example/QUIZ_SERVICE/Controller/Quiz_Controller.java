package com.example.QUIZ_SERVICE.Controller;

import com.example.QUIZ_SERVICE.Entity.Quiz;
import com.example.QUIZ_SERVICE.Models.Question_Wrapper;
import com.example.QUIZ_SERVICE.Models.Quiz_DTO;
import com.example.QUIZ_SERVICE.Models.Response;
import com.example.QUIZ_SERVICE.Service.Quiz_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "quiz")
public class Quiz_Controller {

    @Autowired
    private Quiz_Service quizService;

    @PostMapping(path = "create")
    public ResponseEntity<String> createQuiz(@RequestBody Quiz_DTO quizDto){
        return quizService.createQuiz(quizDto.getCategoryName(),quizDto.getNumQuestions(),quizDto.getTitle());
    }

    @GetMapping(path = "get/{id}")
    public ResponseEntity<List<List<Question_Wrapper>>> getQuizQuestions(@PathVariable Integer id) {
        List<List<Question_Wrapper>> questions = quizService.getQuestionsForQuiz(id); // no cast
        return ResponseEntity.ok(questions); // ✅ wrap properly
    }


    @PostMapping(path = "submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id, responses);
    }

    @GetMapping(path = "getAll")
    public ResponseEntity<List<Quiz>> getAllQuizzes(){
        return quizService.getAllQuizzes();
    }
}
