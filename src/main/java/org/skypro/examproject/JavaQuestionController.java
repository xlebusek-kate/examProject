package org.skypro.examproject;

import org.skypro.examproject.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RequestMapping("/skyProject/java")
@RestController

public class JavaQuestionController {
    JavaQuestionService javaQuestionService;
    Question question;

    @Autowired
    public JavaQuestionController(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @PostMapping("/add")
    public void add(@RequestParam String question, @RequestParam String answer) {
        javaQuestionService.addQuestionAndAnswerInListOfQuestion(question, answer);
    }

    @DeleteMapping("/remove")
    public void remove(@RequestParam String question, @RequestParam String answer){
        javaQuestionService.removeInListOfQuestion(new Question(question,answer));
    }

    @GetMapping("")
    public Collection<Question> getAllQuestions(){
        return javaQuestionService.getAll();
    }


}

