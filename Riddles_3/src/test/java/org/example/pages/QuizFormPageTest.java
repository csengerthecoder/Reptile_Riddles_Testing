package org.example.pages;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuizFormPageTest extends BaseTest {
    private QuizFormPage quizFormPage;
    private MyQuizzesPage myQuizzesPage;
    private int beforeCount;

    @BeforeEach
    public void openQuizForm() {
        driver.get("http://localhost:3000/quiz/my");
        myQuizzesPage = new MyQuizzesPage(driver);
        beforeCount = myQuizzesPage.getQuizCount();
        myQuizzesPage.clickAddNewButton();
        quizFormPage = new QuizFormPage(driver);
    }

    @Test
    public void testAddNewQuestionWithAnswers() throws IOException {
        Path path = Paths.get("src/test/resources/formTestCases.csv");
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",", 5);
            String questionTitle = parts[0].trim();
            String questionText = parts[1].trim();
            int timeLimit = Integer.parseInt(parts[2].trim());
            List<String> answers = Arrays.asList(parts[3].replace("\"", "").split(";"));
            int correctIndex = Integer.parseInt(parts[4].trim());

            quizFormPage.addNewQuestion(questionTitle, questionText, timeLimit, answers, correctIndex);
        }
        int afterCount = myQuizzesPage.getQuizCount();
        assertTrue(afterCount > beforeCount);
    }

    @Test
    public void testAddAndDeleteQuiz() {
        quizFormPage.deleteQuiz();
        int afterCount = myQuizzesPage.getQuizCount();
        assertTrue(afterCount == beforeCount);
    }

    @Test
    public void testSaveQuizWithoutAnyQuestion() throws IOException {
        Path path = Paths.get("src/test/resources/formTestCases.csv");
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",", 5);
            String questionTitle = parts[0].trim();

            quizFormPage.addNewQuizWithoutQuestion(questionTitle);
        }
        int afterCount = myQuizzesPage.getQuizCount();
        System.out.println(afterCount);
        System.out.println(beforeCount);
        assertTrue(afterCount == beforeCount);
    }

    @Test
    public void testSaveQuizWithoutTitle() {
        quizFormPage.addNewQuizWithoutName();
        int afterCount = myQuizzesPage.getQuizCount();
        System.out.println(afterCount);
        System.out.println(beforeCount);
        assertTrue(afterCount == beforeCount);
    }

    @Test
    public void testSaveQuestionWithoutAnswers() throws IOException {
        Path path = Paths.get("src/test/resources/formTestCases.csv");
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",", 5);
            String questionTitle = parts[0].trim();
            String questionText = parts[1].trim();
            int timeLimit = Integer.parseInt(parts[2].trim());

            quizFormPage.addNewQuestionWithoutAnswers(questionTitle, timeLimit, questionText);
        }
        int afterCount = myQuizzesPage.getQuizCount();
        System.out.println(afterCount);
        System.out.println(beforeCount);
        assertTrue(afterCount == beforeCount);
    }
}
