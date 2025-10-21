package org.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class QuizFormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id='name']")
    private WebElement titleInput;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[1]/button")
    WebElement addNewQuestionButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/button[2]")
    private WebElement deleteButton;

    @FindBy(xpath = "//*[@id=\"-1question\"]")
    private WebElement questionInput;

    @FindBy(xpath = "//div[@class='answers-section']//input[@type='text']")
    List<WebElement> answerInputs;

    @FindBy(xpath = "//div[@class='answers-section']//input[@type='checkbox']")
    private List<WebElement> checkboxes;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/div[2]/div/div[3]/div[4]/button")
    private WebElement addNewAnswerButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/div[2]/div/div[4]/button[1]")
    private WebElement saveQuestionButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/div[2]/div/div[4]/button[2]")
    private WebElement deleteQuestionButton;

    @FindBy(xpath = "//*[@id=\"-1time\"]")
    private WebElement timeInput;

    @FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div/div[2]/button[1]")
    private WebElement saveQuizButton;

    @FindBy(css = "a[href='/quiz/my']")
    private WebElement backToQuizzesButton;


    public QuizFormPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void deleteQuiz() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
        handleAlertIfPresent(driver, true);
        navigateBack();
    }

    public void addNewQuestion(String title, String question, int timeLimit, List<String> answers, int indexOfCorrectAnswer) {
        wait.until(ExpectedConditions.visibilityOf(titleInput)).sendKeys(title);
        wait.until(ExpectedConditions.elementToBeClickable(addNewQuestionButton)).click();
        wait.until(ExpectedConditions.visibilityOf(questionInput)).sendKeys(question);
        wait.until(ExpectedConditions.visibilityOf(timeInput));
        timeInput.clear();
        timeInput.sendKeys(Integer.toString(timeLimit));

        if (answers.size() > 2) {
            for (int i = 2; i < answers.size(); i++) {
                wait.until(ExpectedConditions.elementToBeClickable(addNewAnswerButton)).click();
            }
        }
        for (String answer : answers) {
            addNewAnswer(answer);
        }
        List<WebElement> checkboxes = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//*[@id=\"root\"]/div/div[2]/div/div[2]/div[2]/div/div[3]//input[@type='checkbox']"))
        );
        checkboxes.get(indexOfCorrectAnswer).click();

        wait.until(ExpectedConditions.elementToBeClickable(saveQuestionButton)).click();
        handleAlertIfPresent(driver, true);
        wait.until(ExpectedConditions.elementToBeClickable(saveQuizButton)).click();
        handleAlertIfPresent(driver, true);
        navigateBack();
    }


    public void addNewAnswer(String answer) {
        List<WebElement> answerInputs = driver.findElements(By.cssSelector("input[id^='answer-']"));
        for (WebElement answerInput : answerInputs) {
            if (Objects.requireNonNull(answerInput.getAttribute("value")).isEmpty()) {
                answerInput.sendKeys(answer);
                break;
            }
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


    public void addNewQuizWithoutQuestion(String title) {
        wait.until(ExpectedConditions.visibilityOf(titleInput)).sendKeys(title);
        saveQuizButton.click();
        handleAlertIfPresent(driver, true);
        navigateBack();
    }

    public void addNewQuizWithoutName() {
        wait.until(ExpectedConditions.elementToBeClickable(saveQuizButton)).click();
        handleAlertIfPresent(driver, true);
        navigateBack();
    }

    public void addNewQuestionWithoutAnswers(String title, int timeLimit, String question) {
        wait.until(ExpectedConditions.visibilityOf(titleInput)).sendKeys(title);
        wait.until(ExpectedConditions.elementToBeClickable(addNewQuestionButton)).click();
        wait.until(ExpectedConditions.visibilityOf(questionInput)).sendKeys(question);
        wait.until(ExpectedConditions.visibilityOf(timeInput));
        timeInput.clear();
        timeInput.sendKeys(Integer.toString(timeLimit));
        wait.until(ExpectedConditions.elementToBeClickable(saveQuestionButton)).click();
        handleAlertIfPresent(driver, true);
        wait.until(ExpectedConditions.elementToBeClickable(saveQuizButton)).click();
        handleAlertIfPresent(driver, true);
        navigateBack();
    }

    private void navigateBack() {
        wait.until(ExpectedConditions.elementToBeClickable(backToQuizzesButton)).click();
    }
}

