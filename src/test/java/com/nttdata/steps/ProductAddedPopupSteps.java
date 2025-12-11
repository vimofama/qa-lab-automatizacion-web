package com.nttdata.steps;

import com.nttdata.page.ProductAddedPopupPage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;

public class ProductAddedPopupSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductAddedPopupSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean getModal() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".modal.fade.in")));
            wait.until(ExpectedConditions.presenceOfElementLocated(ProductAddedPopupPage.modalTitle));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public BigDecimal getPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductAddedPopupPage.priceLabel));
        String cleanPrice = this.driver.findElement(ProductAddedPopupPage.priceLabel).getText().replaceAll("[^0-9,.]", "").replace(",", ".");
        return new BigDecimal(cleanPrice);
    }

    public int getQuantity() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductAddedPopupPage.quantityLabel));
        String quantity = this.driver.findElement(ProductAddedPopupPage.quantityLabel).getText();
        return Integer.parseInt(quantity);
    }

    public BigDecimal getTotalPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductAddedPopupPage.totalPrice));
        String cleanTotal = this.driver.findElement(ProductAddedPopupPage.totalPrice).getText().replaceAll("[^0-9,.]", "").replace(",", ".");
        return new BigDecimal(cleanTotal);
    }

    public void buyProduct() {
        this.driver.findElement(ProductAddedPopupPage.buyButton).click();
    }


}
