package Package1.AmazonProject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	@FindBy(name="email")
	private WebElement username;
	
	@FindBy(id="continue")
	private WebElement continuebutton;


	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement loginSingIn;
	
	@FindBy(xpath="//button[text()='Continue shopping']")
	WebElement continueShopping;
	
	
	public void enterUsername(String username2)
	{
		//username.sendKeys("automationbytanay@gmail.com");
		username.sendKeys(username2);
	}
	public void clickOnContinue()
	{
		continuebutton.click();
	}
	public void enterPassword(String password2) throws InterruptedException 
	{
		//password.sendKeys("Test@001122");
		password.sendKeys(password2);
	}
	public void clickToSignIn() throws InterruptedException
	{
		try {
			
			loginSingIn.click();
		
		}
		catch(Exception e)
		{
			
			continueShopping.click();
			
		}
		
		

	}
	
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}