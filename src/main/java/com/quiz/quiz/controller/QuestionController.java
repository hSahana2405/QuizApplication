package com.quiz.quiz.controller;


import com.quiz.quiz.service.QuestionService;
import com.quiz.quiz.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestion")
    public List<Question> getQuestion(){

        return questionService.getAllQuestions();
    }


    @GetMapping("category/{category}")
    public List<Question> getAllQuestionByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category);
    }
}
