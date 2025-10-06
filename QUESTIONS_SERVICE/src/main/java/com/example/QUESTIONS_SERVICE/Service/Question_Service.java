package com.example.QUESTIONS_SERVICE.Service;

import com.example.QUESTIONS_SERVICE.Entity.Question;
import com.example.QUESTIONS_SERVICE.Model.Question_Wrapper;
import com.example.QUESTIONS_SERVICE.Model.Response;
import com.example.QUESTIONS_SERVICE.Repository.Question_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import java.util.ArrayList;
import java.util.List;

@Service
public class Question_Service {

    @Autowired
    private Question_Repo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionRepo.findByCategory(category),HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try{questionRepo.save(question);
            return new ResponseEntity<>("Success",HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Error",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
        Pageable pageable = PageRequest.of(0, numQuestions); // No casting needed
        List<Integer> questionIds = questionRepo.findRandomQuestionsByCategory(categoryName, pageable); // Remove wrong cast
        return new ResponseEntity<>(questionIds, HttpStatus.OK);
    }


    public ResponseEntity<Question> getQuestionById(Integer id) {
        Question question = questionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        return new ResponseEntity<>(question, HttpStatus.OK);
    }

    public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<Question_Wrapper> wrappers = new ArrayList<>();

        List<Question> questions = new ArrayList<>();
        for(Integer id: questionIds){
            questions.add(questionRepo.findById(id).get());
        }

        for(Question question : questions){
            Question_Wrapper wrapper = new Question_Wrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrappers.add(wrapper);
        }

        System.out.println(wrappers);
        return new ResponseEntity<>(wrappers,HttpStatus.OK);

    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {

        int right = 0;

        for(Response response:responses){
            Question question = questionRepo.findById(response.getId()).get();

            if(response.getResponse().equals(question.getRightAnswer())){
                right++;
            }

        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
