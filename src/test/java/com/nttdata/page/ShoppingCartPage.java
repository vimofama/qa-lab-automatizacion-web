package com.nttdata.page;

import org.openqa.selenium.By;

public class ShoppingCartPage {

    public static By titleLabel = By.xpath("/html/body/main/section/div/div/div/section/div/div[1]/div/div[1]/h1");
    public static By quantityInput = By.className("js-cart-line-product-quantity");
    public static By priceLabel = By.className("price");
    public static By totalPriceLabel = By.xpath("/html/body/main/section/div/div/div/section/div/div[2]/div[1]/div[1]/div[2]/div[2]/span[2]");

}
