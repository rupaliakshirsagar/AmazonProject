package Package1.AmazonProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductDetailPage {
	
	@FindBy(xpath="//span[@id='productTitle']")
	private WebElement productDescription;
	
	public void verifyDescription()
	{
		String atualDescription=productDescription.getText();
		//Assert.assertEquals(atualDescription, "  E-Commerce Masters Manual: Ultimate Guide to Selling Anything Online – Build, Scale & Automate Your Ecom Brand | By Amar Bedi ","description not matched");
	//or
		Assert.assertFalse(atualDescription.isEmpty(),"Description is empty so failed" );
		
		}
	
	@FindBy(id="acrCustomerReviewText")
	private WebElement reviewCount;
	
	public void checkReviews(WebDriver driver)
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("acrCustomerReviewText")));

	        //Assert.assertTrue(reviewCount.isDisplayed(), "Review count element should be visible");

	        List<WebElement> reviews = driver.findElements(By.id("acrCustomerReviewText"));//findElements karan he jar element nasla tar empty list return karel crash honya peksha element ast tar fail hote
	        if (reviews.isEmpty()) {
	            System.out.println("No reviews present for this product");
	        } else {
	            Assert.assertTrue(reviews.get(0).isDisplayed(), "Review count element should be visible");
	        }

		
		//Assert.assertTrue(reviewCount.isDisplayed(), "Review count element should be visible");

	}
	
	@FindBy(xpath="(//span[@class='a-price-whole'])[1]")
	private WebElement price;
	
	public void verifyingPriceIsPresent()
	{   String actualPrice=price.getText();
		Assert.assertFalse(actualPrice.isEmpty(), "Price is empty so failed tc");
	}

	
	
	public ProductDetailPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	/* findElement → throws NoSuchElementException if nothing is found.
	findElements → returns an empty list if nothing is found.
	That’s why your code safely checks reviews.isEmpty() instead of crashing.*/

}
