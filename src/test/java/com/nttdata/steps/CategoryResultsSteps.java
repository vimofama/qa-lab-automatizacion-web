package com.nttdata.steps;

import com.nttdata.page.CategoryResultsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CategoryResultsSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    public CategoryResultsSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectSubcategory(String subCategory) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CategoryResultsPage.subcategoryList));
        List<WebElement> subcategoryList = this.driver.findElements(CategoryResultsPage.subcategoryList);
        for (WebElement subItem : subcategoryList) {
            WebElement subCategoryElement = subItem.findElement(By.className("subcategory-name"));
            if (subCategoryElement.getText().equals(subCategory.toUpperCase())) {
                subCategoryElement.click();
            }
        }
    }

    public void selectProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(CategoryResultsPage.productList));
        List<WebElement> productList = this.driver.findElements(CategoryResultsPage.productList);
        if (!productList.isEmpty()) {
            WebElement product = productList.get(0).findElement(By.className("product-thumbnail"));
            product.click();
        }
    }
}
