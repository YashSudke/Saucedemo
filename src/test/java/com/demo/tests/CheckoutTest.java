package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demo.base.BaseTest;
import com.demo.pages.CartPage;
import com.demo.pages.CheckoutPage;
import com.demo.pages.InventoryPage;
import com.demo.pages.LoginPage;

public class CheckoutTest extends BaseTest{
	
	 @Test
	    public void verifyEndToEndCheckout() {

	   
	        LoginPage login = new LoginPage(driver);
	        login.login("standard_user", "secret_sauce");

	        InventoryPage inventory = new InventoryPage(driver);
	        Assert.assertEquals(inventory.getPageTitle(), "Products");

	        inventory.addProductToCart();
	        inventory.clickCart();

	        CartPage cart = new CartPage(driver);
	        Assert.assertEquals(cart.getCartTitle(), "Your Cart");

	        cart.clickCheckout();
	        CheckoutPage checkout = new CheckoutPage(driver);

	        checkout.enterCustomerDetails("John", "Smith", "500001");
	        checkout.clickContinue();

	        checkout.finishOrder();

	        Assert.assertEquals(checkout.getConfirmationMessage(),"Thank you for your order!" );
	    }
	 
	 @Test
	 public void verifyProductNamesAndPrices() {

	     LoginPage loginPage = new LoginPage(driver);
	     InventoryPage inventoryPage = new InventoryPage(driver);

	     loginPage.login("standard_user", "secret_sauce");

	     Assert.assertEquals(
	         inventoryPage.getPageTitle(),
	         "Products"
	     );

	     inventoryPage.printProductNamesAndPrices();
	 }

}
