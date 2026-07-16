package org.skypro.examproject;

import org.skypro.examproject.Question;

import java.util.Collection;

public interface QuestionService {
    Collection<Question> getQuestions(int amount);
}
