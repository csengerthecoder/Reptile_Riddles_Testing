package org.example.pages;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameLobbyPageTest extends BaseTest {
    private MyQuizzesPage myQuizzesPage;
    private GameLobbyPage gameLobbyPage;

    @BeforeEach
    public void openMyQuizzesPage() {
        driver.get("http://localhost:3000/quiz/my");
        myQuizzesPage = new MyQuizzesPage(driver);
        myQuizzesPage.clickPlayButton(0);
        gameLobbyPage = new GameLobbyPage(driver);
    }

    @Test
    public void testGameLobbyCreation() {
        gameLobbyPage.createLobby();
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertNotNull(currentUrl);
        assertTrue(currentUrl.contains("lobby"));
    }
}
