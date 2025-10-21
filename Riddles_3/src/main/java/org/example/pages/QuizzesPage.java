package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class QuizzesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public QuizzesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void createLobby(int testNumber) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/quiz/all']"))).click();

        List<WebElement> playButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[text()='Play']")));
        playButtons.get(testNumber).click();

        driver.findElement(By.xpath("//button[text()='Create game lobby']")).click();
    }

    public boolean isStartButtonPresent() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Start']"))).isDisplayed();
    }
}
