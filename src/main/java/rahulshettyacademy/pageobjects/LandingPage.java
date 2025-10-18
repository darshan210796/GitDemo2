package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".mb-3")
	 List<WebElement>products;
	

	
	@FindBy(id="userEmail")
	 WebElement userEmail;
	
	@FindBy(id="userPassword")
	 WebElement PasswordEle;
	
	@FindBy(id="login")
	 WebElement submit;
	
	@FindBy(css = "[class*='flyInOut']")
	 WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email, String password)
	{
	//	waitForElementToAppear(userEmail);
		userEmail.sendKeys(email);
		PasswordEle.sendKeys(password);
	//	waitForElementToAppear(submit);
		submit.click();
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
//		return new ProductCatalogue(driver);
	}
	
	public String geterrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	 public List<WebElement> getProducts() {
	        return products;
	    }
	
	
	
	
	
	

}
