package org.mohil.quizapp.controller;

import org.mohil.quizapp.model.Question;
import org.mohil.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestion(){
        return questionService.getAllQuestions();
    }

    @GetMapping("{id}")
    public ResponseEntity<Question> findById(@PathVariable("id") Integer id){
        return questionService.findById(id);
    }

    @GetMapping("category/{keyword}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable("keyword") String keyword){
        return questionService.getQuestionsByCategory(keyword);
    }

    @PostMapping("addQuestion")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @PutMapping("updateQuestion")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question){
        return questionService.updateQuestion(question);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Question> deleteQuestion(@PathVariable("id") Integer id){
        return questionService.deleteById(id);
    }
}
