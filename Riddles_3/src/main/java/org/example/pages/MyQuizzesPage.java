package org.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MyQuizzesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[1]/button")
    private WebElement addNewButton;

    @FindBy(xpath = "//button[contains(text(),'Edit')]")
    private List<WebElement> editButtons;

    @FindBy(xpath = "//button[contains(text(),'Delete')]")
    private List<WebElement> deleteButtons;

    @FindBy(xpath = "//button[contains(text(),'Play')]")
    private List<WebElement> playButtons;


    public MyQuizzesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public QuizFormPage clickAddNewButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/div[2]/div/div[1]/button")));
        addNewButton.click();

        wait.until(ExpectedConditions.urlContains("quizform"));
        return new QuizFormPage(driver);
    }


    public void deleteQuiz(int index, boolean accept) {
        wait.until(ExpectedConditions.visibilityOfAllElements(deleteButtons));
        if (!deleteButtons.isEmpty()) {
            deleteButtons.get(index).click();
        } else {
            throw new IllegalStateException("No quizzes found to delete.");
        }
        handleAlertIfPresent(driver, accept);
    }

    public void clickEditButton(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(editButtons));
        if (!editButtons.isEmpty()) {
            editButtons.get(index).click();
        }
        wait.until(ExpectedConditions.urlContains("quizform"));
    }

    public int getQuizCount() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//button[contains(.,'Edit')]")
        ));
        return editButtons.size();
    }

    public void clickPlayButton(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(playButtons));
        if (!playButtons.isEmpty()) {
            playButtons.get(index).click();
        }
    }

    private void handleAlertIfPresent(WebDriver driver, boolean accept) {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());

            if (accept) {
                alert.accept();
                System.out.println("Alert accepted.");
            } else {
                alert.dismiss();
                System.out.println("Alert dismissed.");
            }
        } catch (TimeoutException | NoAlertPresentException ignored) {
            System.out.println("No alert present.");
        }
    }
}
