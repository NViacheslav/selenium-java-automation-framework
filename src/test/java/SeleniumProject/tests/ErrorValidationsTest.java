package SeleniumProject.tests;

import java.io.IOException;
import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumProject.TestComponents.BaseTest;
import SeleniumProject.pageobject.CartPage;
import SeleniumProject.pageobject.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	@Test (groups = {"ErrorHandling"},retryAnalyzer = SeleniumProject.TestComponents.Retry.class)
	public void LoginErrorValidation() throws IOException {
		loginPage.loginApp("viin@gmail.com", "QwErTy120");
		Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());
	}
	
	@Test(dataProvider = "getData")
	public void ProductErrorValidation(HashMap<String,String> input) throws IOException {
		String productName = "ZARA COAT 33";
		ProductCatalogue productCatalogue = loginPage.loginApp("viin@gmail.com", "QwErTy12");
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean matchProduct = cartPage.verifyProductDisplay(productName);
		Assert.assertFalse(matchProduct);
	}
}
