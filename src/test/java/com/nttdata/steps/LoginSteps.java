package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void typeEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.emailInput));
        WebElement emailInputElement = driver.findElement(LoginPage.emailInput);
        emailInputElement.sendKeys(email);
    }

    public void typePassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.passwordInput));
        WebElement passwordInputElement = driver.findElement(LoginPage.passwordInput);
        passwordInputElement.sendKeys(password);
    }

    public void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.submitButton));
        this.driver.findElement(LoginPage.submitButton).click();
    }

}
