package org.skypro.examproject;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

public class ExamServiceImlTest {
   ExamServiceIml examServiceIml;
  @Mock
    JavaQuestionService javaQuestionService;
    @Test
    public void getQuestionListWithAmount(){
        Collection<Question> questionCollection = new HashSet<>();
        questionCollection.add(new Question("1", "2"));
        questionCollection.add(new Question("2", "25"));
        questionCollection.add(new Question("3", "24"));
        when(javaQuestionService.getAll()).thenReturn(questionCollection);
       assertThrows(ResponseStatusException.class , ()-> examServiceIml.getQuestions(10));
    }


}
