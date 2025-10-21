package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GameLobbyPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public GameLobbyPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//*[@id=\"root\"]/div/button")
    private WebElement createLobbyButton;

    public void createLobby() {
        wait.until(ExpectedConditions.elementToBeClickable(createLobbyButton)).click();
    }
}
