package org.skypro.examproject;

import org.skypro.examproject.ExamServiceIml;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ExamController {

    @Autowired
    ExamServiceIml examServiceIml;

    public ExamController(ExamServiceIml examServiceIml) {
        this.examServiceIml = examServiceIml;
    }

    @GetMapping("/exam/get/{amount}")
    public Collection<Question> getForAmount(@PathVariable int amount) {
        if (amount < 0) throw new IllegalArgumentException();
        return examServiceIml.getQuestions(amount);
    }
}
