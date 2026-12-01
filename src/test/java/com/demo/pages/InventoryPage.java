package com.demo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {
	

    WebDriver driver;
    
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");

    private By pageTitle = By.className("title");

    private By addToCart =
            By.id("add-to-cart-sauce-labs-backpack");

    private By cart =
            By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void addProductToCart() {
        driver.findElement(addToCart).click();
    }

    public void clickCart() {
        driver.findElement(cart).click();
    }
    
    public void printProductNamesAndPrices() {

        List<WebElement> names = driver.findElements(productNames);
        List<WebElement> prices = driver.findElements(productPrices);

        for (int i = 0; i < names.size(); i++) {

            System.out.println(
                "Product Name: " + names.get(i).getText()
                + " | Price: " + prices.get(i).getText()
            );
        }
    }

}
