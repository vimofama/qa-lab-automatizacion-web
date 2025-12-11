package com.nttdata.steps;

import com.nttdata.page.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomeSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomeSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.loginButton));
        this.driver.findElement(HomePage.loginButton).click();
    }

    public void navigateCategory(String category) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.categoryMenu));
        WebElement categoryMenu = this.driver.findElement(HomePage.categoryMenu);
        List<WebElement> categoryList = categoryMenu.findElements(By.className("dropdown-item"));
        for (WebElement item : categoryList) {
            String text = item.getText();
            if (text.equals(category.toUpperCase())) {
                item.click();
                break;
            }
        }
    }
}
