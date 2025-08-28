package org.mohil.quizapp.service;

import org.mohil.quizapp.dao.QuestionRepo;
import org.mohil.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return ResponseEntity.ok(questionRepo.findAll());
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Question> findById(Integer id) {

        try{
            return ResponseEntity.ok(questionRepo.findById(id).orElse(null));
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String keyword) {
        try{
            return ResponseEntity.ok(questionRepo.findAllByCategoryIgnoreCase(keyword));
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Question> addQuestion(Question question) {
        try{
            return new ResponseEntity<>(questionRepo.save(question) ,HttpStatus.CREATED);
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Question> updateQuestion(Question updatedQuestion) {

        try{
            return ResponseEntity.ok(
                    questionRepo.findById(updatedQuestion.getId()).map(question -> {
                        question.setCategory(updatedQuestion.getCategory());
                        question.setDifficultyLevel(updatedQuestion.getDifficultyLevel());
                        question.setQuestionTitle(updatedQuestion.getQuestionTitle());
                        question.setOption1(updatedQuestion.getOption1());
                        question.setOption2(updatedQuestion.getOption2());
                        question.setOption3(updatedQuestion.getOption3());
                        question.setOption4(updatedQuestion.getOption4());
                        question.setRightAnswer(updatedQuestion.getRightAnswer());
                        return questionRepo.save(question);
                    }).orElse(null)
            );
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<Question> deleteById(Integer id) {
        try{
            Question question = questionRepo.findById(id).orElse(null);
            if (question != null) {
                questionRepo.deleteById(id);
            }
            return ResponseEntity.ok(question);
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}
