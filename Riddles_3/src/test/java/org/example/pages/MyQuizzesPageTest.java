package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyQuizzesPageTest extends BaseTest {
    private MyQuizzesPage myQuizzesPage;

    @BeforeEach
    public void openMyQuizzesPage() {
        driver.get("http://localhost:3000/quiz/my");
        myQuizzesPage = new MyQuizzesPage(driver);
    }

    @Test
    public void testAddNewQuizButtonOpensForm() {
        myQuizzesPage.clickAddNewButton();
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertNotNull(currentUrl);
        assertTrue(currentUrl.contains("quizform"));
    }

    @Test
    public void testEditButtonOpensForm() {
        myQuizzesPage.clickEditButton(0);
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertNotNull(currentUrl);
        assertTrue(currentUrl.contains("quizform"));
    }

    @Test
    public void testQuizCountDecreasesAfterDelete() {
        int beforeCount = myQuizzesPage.getQuizCount();
        myQuizzesPage.deleteQuiz(0, true);
        int afterCount = myQuizzesPage.getQuizCount();
        System.out.println(beforeCount);
        System.out.println(afterCount);
        assertTrue(afterCount < beforeCount);
    }

    @Test
    public void testQuizCountDoesntDecreasesAfterDismissDelete() {
        int beforeCount = myQuizzesPage.getQuizCount();
        myQuizzesPage.deleteQuiz(0, false);
        int afterCount = myQuizzesPage.getQuizCount();
        assertTrue(afterCount == beforeCount);
    }
}
