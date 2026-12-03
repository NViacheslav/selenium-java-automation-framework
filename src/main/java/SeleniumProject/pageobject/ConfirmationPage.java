package SeleniumProject.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{

	@FindBy(css = ".hero-primary")
	WebElement confirmMessage;
	
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	By confirmMessageBy = By.cssSelector(".hero-primary");

	public Boolean verifyConfirmMessage(String confMessage) {
		waitForElementToAppear(confirmMessageBy);
		Boolean matchConf = ((WebElement) confirmMessage).getText().equalsIgnoreCase(confMessage);
		return matchConf;
	}
}