package Package1.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.ListenersLogic;
import Utility.TestData;
@Listeners(ListenersLogic.class)

public class TestCase4_EditProfile extends BaseClass{

	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void editInfoSuccessfully(String userId1, String password2) throws InterruptedException
	{
		HomePage homepage = new HomePage(driver);
		//homepage.hoverOverOnAccountList(driver);
		
		homepage.clickToSignIn(driver);
		

		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(userId1);
		loginpage.clickOnContinue();
		loginpage.enterPassword(password2);
		loginpage.clickToSignIn();
		 
		
		LoggedInDashboard logindashboard=new LoggedInDashboard(driver);
		logindashboard.hoverOver1(driver);
		logindashboard.clickOnManageAccount();
		logindashboard.ClickOnView();
		logindashboard.addInterest(driver);
		logindashboard.clickOnSave();
		driver.navigate().refresh();
		logindashboard.interestSavedConfirmation();
		
	}
}
