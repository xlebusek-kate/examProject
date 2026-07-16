package org.skypro.examproject;

import org.skypro.examproject.Question;
import org.skypro.examproject.QuestionService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions;

    public JavaQuestionService(Set<Question> questions) {
        this.questions = questions;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        JavaQuestionService that = (JavaQuestionService) o;
        return Objects.equals(questions, that.questions);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(questions);
    }

    public void addQuestionAndAnswerInListOfQuestion(String question, String answer) {
        if (question == null || answer == null) {
            throw new IllegalArgumentException();
        }
        Question questionForFunction = new Question(question, answer);
        if (!questions.add(questionForFunction)) throw new IllegalArgumentException();
    }

    public void addObjectOfQuestion(Question obj) {
        if (obj == null) {
            throw new IllegalArgumentException();
        }
        if (!questions.add(obj)) throw new IllegalArgumentException();
    }

    public void removeInListOfQuestion(Question obj) {
        if (obj == null) {
            throw new IllegalArgumentException();
        }
        if (!questions.remove(obj)) throw new IllegalArgumentException();

    }

    public Collection<Question> getAll() {
        if (questions.isEmpty()) throw new IllegalArgumentException();
        return questions;
    }

    public Question getRandomQuestion() {
        int randomNumber = new Random().nextInt(questions.size());
        List<Question> questionArrayList = new ArrayList<>(questions);

        if (questionArrayList.get(randomNumber) == null || questions.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return questionArrayList.get(randomNumber);
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        List<Question> questionList = new ArrayList<>(questions);
        Collection<Question> resultQuestionListWithAmount = new ArrayList<>();
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }
        if (amount <= questionList.size()) {
            for (int i = 0; i < amount; i++) {
                if (questionList.get(i) == null) continue;
                resultQuestionListWithAmount.add(questionList.get(i));
            }
        }
        return resultQuestionListWithAmount;
    }
}

