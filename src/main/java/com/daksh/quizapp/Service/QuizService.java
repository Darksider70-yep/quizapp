package com.daksh.quizapp.Service;

import com.daksh.quizapp.Model.Question;
import com.daksh.quizapp.Model.Quiz;
import com.daksh.quizapp.Repo.QuestionRepository;
import com.daksh.quizapp.Repo.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.awt.desktop.QuitResponse;
import java.util.List;

@Service
public class QuizService {


    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    public QuizService(QuizRepository quizRepository, QuestionRepository questionRepository){
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
    }

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questionRepository.findRandomQuestionByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);

        quizRepository.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }
}
