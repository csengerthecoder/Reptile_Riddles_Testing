package org.example.pages;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;
    protected Dotenv dotenv = Dotenv.load();

    @BeforeEach
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:3000/login");
        loginPage = new LoginPage(driver);
        loginPage.successfullyLogin(dotenv.get("NAME"), dotenv.get("PASSWORD"));
        Thread.sleep(2000);
        System.out.println("Current URL after login: " + driver.getCurrentUrl());
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            //driver.quit();
        }
    }
}
