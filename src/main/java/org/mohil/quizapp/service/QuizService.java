package org.mohil.quizapp.service;

import org.mohil.quizapp.dao.QuestionRepo;
import org.mohil.quizapp.dao.QuizRepo;
import org.mohil.quizapp.model.Question;
import org.mohil.quizapp.model.QuestionWrapper;
import org.mohil.quizapp.model.Quiz;
import org.mohil.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(
            String category,
            int numQ,
            String title
    ) {

        try{
            List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ);

            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);

            quizRepo.save(quiz);
            return ResponseEntity.ok("Quiz Created! with " +  questions.size() + " questions");
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizById(Integer id) {

        try{
            Optional<Quiz> quiz = quizRepo.findById(id);

            List<Question> questionsFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionForUser = new ArrayList<>();
            for (Question q: questionsFromDB) {
                QuestionWrapper qw = new QuestionWrapper(
                        q.getId(),
                        q.getQuestionTitle(),
                        q.getOption1(),
                        q.getOption2(),
                        q.getOption3(),
                        q.getOption4()
                );
                questionForUser.add(qw);
            }

            return ResponseEntity.ok(questionForUser);
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<String> calculateResult(Integer id, List<Response> responses) {

        try{
            Quiz quiz = quizRepo.findById(id).get();
            List<Question> questions = quiz.getQuestions();

            int correct = 0;
            int i = 0;

            for(Response r: responses) {
                if(r.getResponse().equals(questions.get(i).getRightAnswer())) {
                    correct++;
                }
                i++;
            }

            return ResponseEntity.ok("Your Score: " + correct);
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}
