package SeleniumProject.stepDefinition;

import java.io.IOException;

import org.testng.Assert;

import SeleniumProject.TestComponents.BaseTest;
import SeleniumProject.pageobject.CartPage;
import SeleniumProject.pageobject.CheckoutPage;
import SeleniumProject.pageobject.ConfirmationPage;
import SeleniumProject.pageobject.LoginPage;
import SeleniumProject.pageobject.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {

	public LoginPage loginPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	String countryImp = "Can";
	String countryName = "Canada";

	@Given("I landed on Ecommerce Page")
	public void i_landed_on_ecommerce_page() throws IOException {
		loginPage = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = loginPage.loginApp(username,password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String product) {
		productCatalogue.addProductToCart(product);
	}
	
	@And("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String product) {
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean matchProduct = cartPage.verifyProductDisplay(product);
		Assert.assertTrue(matchProduct);

		CheckoutPage checkoutPage = cartPage.goToCheckoutPage();

		checkoutPage.countryInput(countryImp);
		checkoutPage.chooseCountryByName(countryName);

		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		Boolean matchConf = confirmationPage.verifyConfirmMessage(string);
		Assert.assertTrue(matchConf);
		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void message_displayed(String string) {
		Assert.assertEquals(string, loginPage.getErrorMessage());
		driver.close();
	}
}
