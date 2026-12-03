package SeleniumProject.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{

	private WebDriver driver;
	
	@FindBy(css = ".totalRow button")
	public static WebElement checkout;
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;
	
	By results = By.cssSelector(".ta-results");
	By countryImpElement = By.cssSelector("[placeholder='Select Country']");
	By countryBy = By.cssSelector(".ta-item");
	By confirmMessage = By.cssSelector(".hero-primary");

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifyProductDisplay(String productName) {
		Boolean matchProduct = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return matchProduct;
	}
	
	public CheckoutPage goToCheckoutPage(){
		checkout.click();
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		return checkoutPage;
	}
}