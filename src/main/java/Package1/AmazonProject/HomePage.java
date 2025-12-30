package Package1.AmazonProject;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage {

	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountslist;
	
	@FindBy(xpath="//span[text()='Sign in']")
	private WebElement signin;
	

	@FindBy(id = "twotabsearchtextbox")
	private WebElement search;

	@FindBy(xpath="//button[text()='Continue shopping']")
	WebElement continueShopping;
	
	public void hoverOverOnAccountList(WebDriver driver)
	{
		
		Actions a1=new Actions(driver);
		
		a1.moveToElement(accountslist).perform();
	}
	public void clickToSignIn(WebDriver driver)
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		  if (driver.findElements(By.xpath("//span[@class='nav-line-2 ']")).size() > 0) 
		  {
		       
		        hoverOverOnAccountList(driver);
		        signin.click();
		  } 
		  else 
		  {
		        
		        continueShopping.click();
		        hoverOverOnAccountList(driver);
		        signin.click();		        
		  }
	}
	public void SearchingProduct() throws InterruptedException
	{
		
		search.sendKeys("Shoes"+Keys.ENTER);
		Thread.sleep(2000);
	}
	
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}

