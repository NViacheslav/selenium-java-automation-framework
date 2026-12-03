package SeleniumProject.pageobject;

import java.util.List;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent{

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productNames;
	
	public OrdersPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifyOrderDisplay(String productName) {
		Boolean matchProduct = productNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		return matchProduct; 
	}
	
}