package com.quiz.quiz.service;

import com.quiz.quiz.Question;
import com.quiz.quiz.dao.QuestionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDAO  questionDAO;
    public List<Question> getAllQuestions() {
    return questionDAO.findAll();

    }

    public List<Question> getQuestionByCategory(String category) {
        return questionDAO.findByCategory(category);
    }
}
