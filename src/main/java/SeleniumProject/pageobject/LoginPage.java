package SeleniumProject.pageobject;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LoginPage extends AbstractComponent {
	
	private WebDriver driver;

	@FindBy(id = "userEmail")
	WebElement userEmailElement;
	@FindBy(id = "userPassword")
	WebElement passwordElement;
	@FindBy(id = "login")
	WebElement sumbitElement;
	@FindBy(css="[class*=flyInOut]")
	WebElement errorMessagElement;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ProductCatalogue loginApp(String email, String password) {
		userEmailElement.sendKeys(email);
		passwordElement.sendKeys(password);
		sumbitElement.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}
	
	public String getErrorMessage() {
		waitForElementToAppear(errorMessagElement);
		return errorMessagElement.getText();
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
}
