package com.example.AUTH_SERVICE.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataController {

    @GetMapping("/getData")
    public ResponseEntity<String> getData() {
        return ResponseEntity.ok("Welcome QUIZ APP BY Ganesh!");
    }
}

