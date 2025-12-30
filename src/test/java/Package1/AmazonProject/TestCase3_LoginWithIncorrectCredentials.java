//package Package1.AmazonProject;
//
//import org.testng.annotations.Listeners;
//import org.testng.annotations.Test;
//
//import Utility.BaseClass;
//import Utility.ListenersLogic;
//
//@Listeners(ListenersLogic.class)
//
//
//public class TestCase3_LoginWithIncorrectCredentials extends BaseClass{
//	
//	@Test(dataProvider="dataProviderCode")
//	public void LoginwithInvalidCred() throws InterruptedException
//	{
//		HomePage homepage = new HomePage(driver);
//		//homepage.hoverOverOnAccountList(driver);
//		
//		homepage.clickToSignIn(driver);
//		
//
//		LoginPage loginpage = new LoginPage(driver);
//		loginpage.enterUsername(dataProvider [2][0]);
//		loginpage.clickOnContinue();
//		loginpage.enterPassword();
//		loginpage.clickToSignIn();
//	}
//
//}

package Package1.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.ListenersLogic;
import Utility.TestData;

//@Listeners(ListenersLogic.class)
public class TestCase3_LoginWithIncorrectCredentials extends BaseClass {

    @Test(dataProvider="dataProviderCode", dataProviderClass=TestData.class)
    public void LoginwithInvalidCred(String userId, String password) throws InterruptedException {
        HomePage homepage = new HomePage(driver);
        homepage.clickToSignIn(driver);

        LoginPage loginpage = new LoginPage(driver);
        loginpage.enterUsername(userId);
        loginpage.clickOnContinue();
        loginpage.enterPassword(password);
        loginpage.clickToSignIn();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@class='a-alert-content'][1]")));
        String msgIs = errorMsg.getText();
        Assert.assertEquals(msgIs, "Your password is incorrect");

            
            
        

    }
}