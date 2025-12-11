package com.nttdata.steps;

import com.nttdata.page.ProductDetailsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPageSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductDetailsPageSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addQuantity(int number) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductDetailsPage.upButton));
        WebElement upButton = this.driver.findElement(ProductDetailsPage.upButton);
        if (number > 1) {
            for (int i = 1; i < number; i++) {
                upButton.click();
            }
        }
    }

    public void addToCart() {
        this.driver.findElement(ProductDetailsPage.cartButton).click();
    }
}
