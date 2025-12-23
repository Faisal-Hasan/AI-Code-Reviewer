package com.example.aicodereview.controller;

import com.example.aicodereview.model.CodeSubmission;
import com.example.aicodereview.service.CodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
public class CodeReviewController {

    @Autowired
    private CodeService codeService;

    @GetMapping("/hello")
    public String sayHello(){
        return "code submitted";
    }

    @PostMapping("/upload")
    public ResponseEntity<CodeSubmission> uploadCode(@RequestBody CodeSubmission codeSubmission){
       return new ResponseEntity<>(codeService.createSubmission(codeSubmission), HttpStatus.CREATED) ;
    }

}
