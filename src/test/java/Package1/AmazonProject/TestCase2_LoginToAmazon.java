package Package1.AmazonProject;
//
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.ListenersLogic;
import Utility.TestData;
@Listeners(ListenersLogic.class)

public class TestCase2_LoginToAmazon extends BaseClass

{
	//@Test(retryAnalyzer = RetryLogic.class)
	//@Test()
	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void withValidCredentials(String userId1, String password2) throws InterruptedException {
		
		HomePage homepage = new HomePage(driver);
		//homepage.hoverOverOnAccountList(driver);
		
		homepage.clickToSignIn(driver);
		

		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(userId1);
		loginpage.clickOnContinue();
		loginpage.enterPassword(password2);
		loginpage.clickToSignIn();

	}
}


