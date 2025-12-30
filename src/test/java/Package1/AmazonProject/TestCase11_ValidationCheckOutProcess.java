package Package1.AmazonProject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase11_ValidationCheckOutProcess extends BaseClass {
	
	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void validationOfCheckOutProcess(String userId1, String password2) throws InterruptedException
	{
		HomePage homepage = new HomePage(driver);
		//homepage.hoverOverOnAccountList(driver);
		
		homepage.clickToSignIn(driver);
		

		LoginPage loginpage = new LoginPage(driver);
		
		loginpage.enterUsername(userId1);
		loginpage.clickOnContinue();
		loginpage.enterPassword(password2);
		loginpage.clickToSignIn();
		
		CartPage cartpage=new CartPage(driver);
		cartpage.goToCart();
		cartpage.clickOnProceedToBuy();
		
		cartpage.clickOnDeliverToThisAddrs();
		
		SecureCheckOutPage securitycheckSteps=new SecureCheckOutPage(driver);
		
		securitycheckSteps.clickOnChangeAddress(driver);
		securitycheckSteps.clickOnButtonToSelectThisAdd();
		securitycheckSteps.clickToSelectAddressToDelevery();
		securitycheckSteps.clickOnuseThisPaymentMode();
		securitycheckSteps.selectPaymentOptions();
		securitycheckSteps.clickOnuseThisPaymentMode();
		JavascriptExecutor js = (JavascriptExecutor) driver;//first upcast driver to javaScriptExecutor
		Long pageHeight = (Long) js.executeScript("return document.body.scrollHeight");//- Without return, Selenium would get null because no value was explicitly passed back.

		// Scroll step size (pixels)
		int step = 200;
		// Loop through and scroll down gradually
		for (int i = 0; i < pageHeight; i += step) //i+= step mhanjech i=i+step
		{
		    js.executeScript("window.scrollBy(0," + step + ")");
		    try {
		        Thread.sleep(500); // wait half a second between scrolls
		    } catch (InterruptedException e) {
		        e.printStackTrace();
		    }

	  
		}}}



