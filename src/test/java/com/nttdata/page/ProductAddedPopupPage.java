package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductAddedPopupPage {

    public static By modalTitle = By.className("modal-title");
    public static By priceLabel = By.className("product-price");
    public static By quantityLabel = By.xpath("/html/body/div[1]/div/div/div[2]/div/div[1]/div/div[2]/span[3]/strong");
    public static By totalPrice = By.xpath("/html/body/div[1]/div/div/div[2]/div/div[2]/div/p[4]/span[2]");
    public static By buyButton = By.xpath("/html/body/div[1]/div/div/div[2]/div/div[2]/div/div/a");

}
