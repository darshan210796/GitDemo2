package rahulshettyacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	@FindBy(xpath = "//button[normalize-space()='Checkout']")
	 WebElement checkoutEle;
	
	@FindBy(css = ".cartSection h3")
	 List<WebElement> productTitles;
	
	
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean VerifyProductDisplay(String productName)
	{
		Boolean match = productTitles.stream().anyMatch(Product -> Product.getText().equalsIgnoreCase(productName.trim()));
		return match;
		

	}
	
	public CheckoutPage goToCheckout()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOf(checkoutEle));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
		 wait.until(ExpectedConditions.elementToBeClickable(checkoutEle));
		 try { Thread.sleep(200); } catch (InterruptedException e) {}

		    // Click using JavaScript (most reliable)
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutEle);

		    return new CheckoutPage(driver);
		
//		checkoutEle.click();
//		return new CheckoutPage(driver);
		
	}

}
