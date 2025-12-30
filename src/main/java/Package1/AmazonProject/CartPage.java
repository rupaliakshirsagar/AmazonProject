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

public class CartPage {

    // Increase item quantity
    @FindBy(xpath = "(//span[@class='a-icon a-icon-small-add'])[1]")
    private WebElement increaseNoOfItem;

    // Decrease item quantity
    @FindBy(xpath = "(//span[@class='a-icon a-icon-small-remove'])[1]")
    private WebElement decreaseNoOfItem;

    // Cart button (top nav)
    @FindBy(id = "nav-cart")
    private WebElement cartButton;

    // Items in cart (robust locator)
    @FindBy(css = "div.sc-list-item-content")
    private List<WebElement> cartItems;

    // Proceed to checkout
    @FindBy(name = "proceedToRetailCheckout")
    private WebElement proceedToBuyButton;

    // Deliver to this address button
    @FindBy(xpath = "//span[@class='a-button-inner']")
    private WebElement deliverToThisAddrs;

    // Items on checkout page
    @FindBy(xpath = "//form[@id='main-continue-form']/div")
    private List<WebElement> checkoutItems;

    // Constructor
    public CartPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Increase item count
    public void addMoreItems() {
        increaseNoOfItem.click();
    }

    // Decrease item count
    public void removeItems() {
        decreaseNoOfItem.click();
    }

    // Go to cart
    public void goToCart() {
        cartButton.click();
    }

    // Count items in cart
    public int countTotalItemInCart(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.sc-list-item-content")));
        System.out.println("DEBUG: countTotalItemInCart executed" +  cartItems.size());
        return cartItems.size();
    }

    // Proceed to checkout
    public void clickOnProceedToBuy() {
        proceedToBuyButton.click();
    }

    // Select delivery address
    public void clickOnDeliverToThisAddrs() {
        deliverToThisAddrs.click();
    }

    // Count items on checkout page
    public int totalItemOnCheckOutPage(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//form[@id='main-continue-form']/div")));
        System.out.println("DEBUG: totalItemOnCheckOutPage executed " + checkoutItems.size());
        return checkoutItems.size();
    }
}

//package Package1.AmazonProject;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class CartPage {
//	
//	@FindBy(xpath="(//span[@class='a-icon a-icon-small-add'])[1]")
//	private WebElement increaseNoOfItem;
//	
//	@FindBy(xpath="(//button[@class='a-declarative'])[1]")
//	private WebElement decreaseNoOfItem;
//	
//	@FindBy(id="nav-cart")
//	private WebElement cartButton;
//	
//	@FindBy(css="div.sc-list-item")
//	private List<WebElement> countTotalItemInCart;
//	
//	@FindBy(name="proceedToRetailCheckout")
//	WebElement proceedToBuyButton;
//	
//	@FindBy(xpath="//span[@class='a-button-inner']")
//	WebElement deliverToThisAddrs;
//	
//	@FindBy(xpath="//form[@id='main-continue-form']/child::div")
//	private List<WebElement> totalItemOnCheckOutPage;
//	
//	public void addMoreItems()
//	{
//		increaseNoOfItem.click();
//	}
//	public void removeItems()
//	{
//		increaseNoOfItem.click();
//	}
//	
//	public void goToCart()
//	{
//		cartButton.click();
//	}
//	
//	public int countTotalItemInCart(WebDriver driver)//void replace with int 
//	{
//		//int totalitemInCart=countTotalItemInCart.size();//direct method compare karat ahe mhanun 
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait.until(ExpectedConditions.visibilityOfAllElements(countTotalItemInCart));
//
//	  return countTotalItemInCart.size();	
//	}
//	
//	public void clickOnproceedToBuy()
//	{
//		proceedToBuyButton.click();
//	}
//	
//	public void clickOnDeliverToThisAddrs()
//	{
//		deliverToThisAddrs.click();
//	}
//	
//	public int totalItemOnCheckOutPage(WebDriver driver)
//	{
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait.until(ExpectedConditions.visibilityOfAllElements(countTotalItemInCart));
//
//		return totalItemOnCheckOutPage.size();
//	}
//	
//	
//}
