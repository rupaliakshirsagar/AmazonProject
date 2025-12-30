package Package1.AmazonProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoggedInDashboard {
	//WebDriver mDriver;//member variable
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountAndLists;
	
	public void hoverOver1(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountAndLists).perform();
	}
	
	@FindBy(xpath="//button[text()='Manage Profiles']")
	private WebElement manageAccountOption;
	
	public void clickOnManageAccount()
	{
		manageAccountOption.click();
	}
	
	@FindBy(xpath="//a[text()='View']")
	private WebElement viewOption;
	
	public void ClickOnView()
	{
		viewOption.click();
	}

	@FindBy(xpath="//div[text()='Hair Care and Styling']")
	private WebElement haircareInterest;
	
	public void addInterest(WebDriver driver)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs("Profile Hub"));
		
		Point p1=haircareInterest.getLocation();
		int x=p1.getX();//give coordinates of haircareInterest we will scroll with respect to this
		int y=p1.getY();//give coordinates of haircareInterest we will scroll with respect to this
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,"+y+")");
		//haircareInterest.click();
		
	}
	
	@FindBy(xpath="//button[text()='Save']")
	private WebElement saveButton;
	
	public void clickOnSave()
	{
		saveButton.click();
	}
	
	@FindBy(xpath="(//button[@class='pill-container selected'])[1]")
	private WebElement checkedInterest;
	

	//@FindBy(xpath="//div[text()='Your interests have been saved']")
	//private WebElement urInetestSavedMsg;
	
	public void interestSavedConfirmation( )
	{
		//Assert.assertEquals(urInetestSavedMsg.getText(), "Your interests have been saved");
		
		String isChecked = checkedInterest.getAttribute("aria-checked");

		Assert.assertEquals(checkedInterest.getAttribute("aria-pressed"), "true");
		Assert.assertEquals(isChecked, "true", "haircareInterest  should be checked");
	}
	//................SearchProduct Locators and methods
	
	
	@FindBy(id="searchDropdownBox")//drop down category
	private WebElement dropDownSelectCategory;
	
	public void selectCategory()//category selection
	{
		//dropDownSelectCategory.sendKeys(Keys.ENTER);
		Select s1=new Select(dropDownSelectCategory);
		//s1.selectByVisibleText("Books");
		s1.selectByValue("search-alias=stripbooks");
	}
	
	@FindBy(id="twotabsearchtextbox")//after selected category search in search box
	private WebElement searchbox;
	
	public void typeToSearch()
	{
		searchbox.sendKeys("Shoes"+Keys.ENTER);
	}
	
	
	@FindBy(xpath="(//a[@class='a-link-normal s-navigation-item'])[15]")
	private WebElement priceRangeFilter;
	
	public void selectfilterPriceRange(WebDriver driver)
	{
		//priceRangeFilter.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement priceRangeFilter = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='a-link-normal s-navigation-item'])[15]"))
		);
		priceRangeFilter.click();

	}
	
	//Product Detail page=============================================================================
	@FindBy(xpath="//div[@class='puisg-col-inner']")
	private List<WebElement> allProducts;//as it will store all products from search result
	
	public void productDetailPage(WebDriver driver) throws InterruptedException
	{
		allProducts.get(1).click();
		Set<String>ParentChildWindows=driver.getWindowHandles();
		
		Iterator<String> toIterateWindows=ParentChildWindows.iterator();
		String ParentWindow=toIterateWindows.next();
		String ChildWindow=toIterateWindows.next();
		driver.switchTo().window(ChildWindow);
		Thread.sleep(10);
		
		
	}
	//Add to cart==================================================================
	@FindBy(xpath="//input[@id='add-to-cart-button']")
	private WebElement addToCartButton;

	public void addingToCart()
	{
		addToCartButton.click();
	}
	
	
	@FindBy(css="span.a-button-text")
	private List<WebElement> sortingDropDown;
	
	public void clickSort()
	{
		sortingDropDown.get(1).click();//select second option as indexing starts from 0 and click on that
	}
	
	//Low to high==========================================
	@FindBy(xpath="//a[text()='Price: Low to High']")
	private WebElement lowToHigh;
	
	public void selectingLowToHighSorting(WebDriver driver)
	{
		lowToHigh.click();
		
	    // Wait until the product prices are visible after sorting
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.a-price-whole")));

		
		List<WebElement> priceElements = driver.findElements(By.cssSelector("span.a-price-whole"));//After do low to high taking all element in this list
	    List<Integer> prices = new ArrayList<>();//declare empty array to store prices after sorting 
	    for (WebElement priceElement : priceElements)//for each loop from all store element taking one by one for removing , from price and checking price is present or not for each element
	    {
	        String priceText = priceElement.getText().replace(",", "").trim();//for each element getting its text and removing commas and extra spaces
	        if (!priceText.isEmpty())//if price is not empty then covert text to int and save in prices Array which we create above
	        {
	            prices.add(Integer.parseInt(priceText));
	        }
	    }

	    // Create a copy and sort it mag yawar sort waprayach 
	    List<Integer> sortedPrices = new ArrayList<>(prices);
	    Collections.sort(sortedPrices);

	    // Assert that original list equals sorted list
	   // Assert.assertEquals(prices, sortedPrices, "Products are not sorted Low to High!");
	    
	 // Pairwise comparison: check each price <= next price
	    for (int i = 0; i < prices.size() - 1; i++) {
	        Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
	            "Sorting failed at index " + i + ": " + prices.get(i) + " > " + prices.get(i+1));
	    }

	}
//=============================High to low
	@FindBy(xpath="//a[text()='Price: High to Low']")
	private WebElement highToLow;

	public void selectingHighToLowSorting(WebDriver driver) {
	    highToLow.click();

	    // Wait until the product prices are visible after sorting
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.a-price-whole")));

	    // Collect product prices
	    List<WebElement> priceElements = driver.findElements(By.cssSelector("span.a-price-whole"));
	    List<Integer> prices = new ArrayList<>();

	    for (WebElement priceElement : priceElements) {
	        String priceText = priceElement.getText().replace(",", "").trim();
	        if (!priceText.isEmpty()) {
	            prices.add(Integer.parseInt(priceText));
	        }
	    }

	    // Create a copy and sort it in descending order
	    List<Integer> sortedPrices = new ArrayList<>(prices);
	    Collections.sort(sortedPrices, Collections.reverseOrder());

	    // Assert that original list equals sorted list
	    // Assert.assertEquals(prices, sortedPrices, "Products are not sorted High to Low!");

	    // Pairwise comparison: check each price >= next price
	    for (int i = 0; i < prices.size() - 1; i++) {
	        Assert.assertTrue(prices.get(i) >= prices.get(i + 1),
	            "Sorting failed at index " + i + ": " + prices.get(i) + " < " + prices.get(i+1));
	    }
	}

	
	
	
	public LoggedInDashboard(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}


