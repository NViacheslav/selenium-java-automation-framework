package SeleniumProject.tests;

import java.io.IOException;
import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumProject.TestComponents.BaseTest;
import SeleniumProject.pageobject.CartPage;
import SeleniumProject.pageobject.CheckoutPage;
import SeleniumProject.pageobject.ConfirmationPage;
import SeleniumProject.pageobject.OrdersPage;
import SeleniumProject.pageobject.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	
	private final String COUNTRY_INPUT = "Can";
	private final String COUNTRY_NAME = "Canada";
	private final String CONFIRM_MESSAGE = "Thankyou for the order.";
	
	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {

		ProductCatalogue productCatalogue = loginPage.loginApp(input.get("email"), input.get("password"));

		productCatalogue.addProductToCart(input.get("product"));

		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean matchProduct = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(matchProduct);

		CheckoutPage checkoutPage = cartPage.goToCheckoutPage();

		checkoutPage.countryInput(COUNTRY_INPUT);
		checkoutPage.chooseCountryByName(COUNTRY_NAME);

		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		Boolean matchConfirm = confirmationPage.verifyConfirmMessage(CONFIRM_MESSAGE);
		Assert.assertTrue(matchConfirm);
	}
	
	@Test(dataProvider = "getData", dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest(HashMap<String,String> input) {
		ProductCatalogue productCatalogue = loginPage.loginApp(input.get("email"), input.get("password"));
		OrdersPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(input.get("product")));		
	}
}
