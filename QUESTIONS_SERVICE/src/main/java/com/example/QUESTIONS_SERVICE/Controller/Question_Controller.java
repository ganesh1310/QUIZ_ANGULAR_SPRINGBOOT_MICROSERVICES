package com.example.QUESTIONS_SERVICE.Controller;

import com.example.QUESTIONS_SERVICE.Entity.Question;
import com.example.QUESTIONS_SERVICE.Model.Question_Wrapper;
import com.example.QUESTIONS_SERVICE.Model.Response;
import com.example.QUESTIONS_SERVICE.Service.Question_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "question")
public class Question_Controller {

    @Autowired
    private Question_Service questionService;

    @GetMapping(path = "allquestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping(path = "category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    // Generate
    @GetMapping(path = "generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz( String categoryName,Integer numQuestions){
        return questionService.getQuestionsForQuiz(categoryName,numQuestions);
    };

    // Give the questions for the Quiz (questionId)
    @PostMapping(path = "getQuestions")
    public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId(@RequestBody List<Integer>questionIds){
//        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    // Get Score
    @PostMapping(path = "getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }

}
