package com.nttdata.steps;

import com.nttdata.page.ShoppingCartPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;

public class ShoppingCartSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public ShoppingCartSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ShoppingCartPage.titleLabel));
        return this.driver.findElement(ShoppingCartPage.titleLabel).getText();
    }

    public int getQuantity() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ShoppingCartPage.quantityInput));
        String quantity = this.driver.findElement(ShoppingCartPage.quantityInput).getAttribute("value");
        return Integer.parseInt(quantity);
    }

    public BigDecimal getPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ShoppingCartPage.priceLabel));
        String cleanPrice = this.driver.findElement(ShoppingCartPage.priceLabel).getText().replaceAll("[^0-9,.]", "").replace(",", ".");
        return new BigDecimal(cleanPrice);
    }

    public BigDecimal getTotalPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ShoppingCartPage.totalPriceLabel));
        String cleanTotal = this.driver.findElement(ShoppingCartPage.totalPriceLabel).getText().replaceAll("[^0-9,.]", "").replace(",", ".");
        return new BigDecimal(cleanTotal);
    }
}
