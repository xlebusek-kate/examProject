package org.skypro.examproject;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.examproject.JavaQuestionService;
import org.skypro.examproject.Question;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class JavaQuestionServiceTest {
    @Mock
    JavaQuestionService javaQuestionService;

    @Test
    public void removeQuestionInNullCollection() {
        when(javaQuestionService.getAll()).thenReturn(Collections.emptySet());
        assertThrows(IllegalArgumentException.class , ()-> javaQuestionService.removeInListOfQuestion(new Question("","")));
    }

    @Test
    public void getAllQuestionsInNullCollection(){
        when(javaQuestionService.getAll()).thenReturn(Collections.emptySet());
        assertThrows(IllegalArgumentException.class, ()-> javaQuestionService.getAll());
    }

    @Test
    public void getQuestionsWith_O_Amount(){
        when (javaQuestionService.getQuestions(0)).thenReturn(Collections.emptyList());
        assertThrows(IllegalArgumentException.class , ()-> javaQuestionService.getQuestions(0));
    }

    @Test
    public void addQuestionAndAnswerInListOfQuestion(){
        Set<Question> questionsSet = new HashSet();
        questionsSet.add(new Question("как дела?", "Хорошо"));
        JavaQuestionService javaQuestionService1 = new JavaQuestionService(questionsSet);
        javaQuestionService1.addQuestionAndAnswerInListOfQuestion("как дела?", "Хорошо");
        assertThrows(IllegalArgumentException.class , ()-> javaQuestionService1.
                addQuestionAndAnswerInListOfQuestion("как дела?", "Хорошо"));
    }

    @Test
    public  void  addObjectOfQuestionImListQuestion(){
        Set<Question> questionsSet = new HashSet();
        questionsSet.add(new Question("как дела?", "Хорошо"));
        JavaQuestionService javaQuestionService1 = new JavaQuestionService(questionsSet);
        Question question = new Question("как дела?","Хорошо");
        questionsSet.add(question);
        javaQuestionService1.addObjectOfQuestion(question);
        assertThrows(IllegalArgumentException.class , ()-> javaQuestionService1.
                addObjectOfQuestion(question));

    }


}

