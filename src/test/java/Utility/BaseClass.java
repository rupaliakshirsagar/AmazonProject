package Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import java.util.logging.Logger;

public class BaseClass extends ListenersLogic
{

	@Parameters("browser")
	@BeforeMethod
	
	public void launch( String nameOfBrowser) {

		System.out.println("DEBUG: Amazon BaseClass::launch ");
		if(nameOfBrowser.equals("chrome"))
		{
			System.out.println("DEBUG: Amazon BaseClass::chrome ");
			driver=new ChromeDriver();
			
		}
		if(nameOfBrowser.equals("edge"))
		{
			driver=new EdgeDriver();
			
		}
		
		if(nameOfBrowser.equals("firefox"))
		{
			driver=new FirefoxDriver();
			
		}
		driver.manage().window().maximize();
		//ChromeOptions options=new ChromeOptions();
		//options.addArguments("start-maximized");
		
		driver.get("https://www.amazon.in");
		driver.navigate().refresh();
		System.out.println("DEBUG: BaseClass executed");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("DEBUG: Amazon BaseClass::timeouts for 10 sec ");
	}
	
	@AfterMethod
	
	public void quit()
	{
		//driver.quit();
		if (driver != null) {
            driver.quit();
        }

	}
	
}
