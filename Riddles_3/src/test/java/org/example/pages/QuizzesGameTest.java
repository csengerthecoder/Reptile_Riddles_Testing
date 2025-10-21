package org.example.pages;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuizzesGameTest extends BaseTest {
    private QuizzesPage quizzesPage;
    private GamesPage gamesPage;

    @Test
    public void playerCanCreateLobby() {
        quizzesPage = new QuizzesPage(driver);
        quizzesPage.createLobby(1);

        assertTrue(quizzesPage.isStartButtonPresent());
    }

    @Test
    public void playerCanJoinGame() {
        gamesPage = new GamesPage(driver);
        gamesPage.joinGame(1);
        gamesPage.clickLobbyJoinButton();

        assertTrue(gamesPage.isGoodLuckTextVisible());
    }

    @Test
    public void playerCannotJoinSameGameTwice() {
        gamesPage = new GamesPage(driver);
        gamesPage.joinGame(1);
        gamesPage.clickLobbyJoinButton();

        String url = driver.getCurrentUrl();
        driver.get(url);
        gamesPage.clickLobbyJoinButton();

        assertFalse(gamesPage.isGoodLuckTextVisible());
    }

//    @Test
//    public void loggedOutPlayerCannotJoinGame() {
//        gamesPage = new GamesPage(driver);
//        gamesPage.joinGame(1);
//
//        String currentUrl = driver.getCurrentUrl();
//
//        assertTrue(currentUrl.contains("login"));
//    }
}
