package SeleniumProject.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	private WebDriver driver;

	@FindBy(css = ".ta-item")
	List<WebElement> countries;
	@FindBy(css = ".action__submit")
	WebElement placeOrder;
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	By results = By.cssSelector(".ta-results");
	By countryInpElement = By.cssSelector("[placeholder='Select Country']");
	By countryBy = By.cssSelector(".ta-item");

	public void countryInput(String countryImp) {
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(countryInpElement), countryImp).build().perform();
		waitForElementToAppear(results);
	}

	public List<WebElement> getCountryList() {
		waitForElementToAppear(countryBy);
		return countries;
	}

	public void chooseCountryByName(String countryName) {
		WebElement countr = getCountryList().stream()
				.filter(country -> country.findElement(By.cssSelector(".ng-star-inserted")).getText().equals(countryName))
				.findFirst().orElse(null);
		countr.click();
	}

	public ConfirmationPage submitOrder() {
		placeOrder.click();
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		return confirmationPage;
	}
}