package org.skypro.examproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class ExamServiceIml implements QuestionService {
    private final QuestionService examservice;
    private final JavaQuestionService javaQuestionService;

    public ExamServiceIml(QuestionService examservice, JavaQuestionService javaQuestionService) {
        this.examservice = examservice;
        this.javaQuestionService = javaQuestionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (javaQuestionService.getAll().size() < amount)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Запрос не удовлетворяет условию");
        List<Question> questionSet = new ArrayList<>();
        Collections.shuffle(questionSet);
        return questionSet.subList(0, amount);
    }
}
