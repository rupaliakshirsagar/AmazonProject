package Package1.AmazonProject;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SecureCheckOutPage {
	
	@FindBy(id="checkout-change-shipaddressselect")
	private WebElement changeAddressForDelivery;
	
	public void clickOnChangeAddress(WebDriver driver) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement changeLink = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[@aria-label='Change delivery address']")
	    ));

	    // Click
	    changeLink.click();	    
	}

	
	@FindBy(xpath="(//div[@class='a-radio a-radio-fancy'])[2]")
	private WebElement selectionOfAddress;
	
	public void clickToSelectAddressToDelevery()
	{
		selectionOfAddress.click();
		
	}
	
	@FindBy(xpath="(//input[@type='submit'])[2]")
	private WebElement clickOnDeliveryToThisAddress;
	
	public void clickOnButtonToSelectThisAdd()
	{
		clickOnDeliveryToThisAddress.click();
	}

	@FindBy(xpath="//div[@class='a-section pmts-portal-component pmts-portal-components-pp-C3MadZ-17']/child::div")
	private List<WebElement> paymentOptions;
	
	public void selectPaymentOptions()
	{
		Iterator<WebElement> paymentmodes=paymentOptions.iterator();
		while (paymentmodes.hasNext()) {
	        WebElement option = paymentmodes.next();
	         option.click();
	         try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }

	}
	
	@FindBy(xpath="//span[@id='checkout-primary-continue-button-id-announce']")
	private WebElement useThisPaymentMode;
	
	public void clickOnuseThisPaymentMode()
	{
		useThisPaymentMode.click();
	}
	
	@FindBy(xpath="(//div[@class='a-column a-span4 a-text-right a-spacing-base a-span-last'])[3]")
	private WebElement reviewItems;
	
	public void clickOnReviewItemLink()
	{
		reviewItems.click();
	}
	
	public SecureCheckOutPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
