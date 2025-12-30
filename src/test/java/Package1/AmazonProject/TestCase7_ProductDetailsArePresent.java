package Package1.AmazonProject;

import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase7_ProductDetailsArePresent extends BaseClass{
	
	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void verifyingProductDetails(String userId1, String password2) throws InterruptedException
	{
		HomePage homepage = new HomePage(driver);
		//homepage.hoverOverOnAccountList(driver);
		
		homepage.clickToSignIn(driver);
		

		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername(userId1);
		loginpage.clickOnContinue();
		loginpage.enterPassword(password2);
		loginpage.clickToSignIn();
		
		LoggedInDashboard dashboard=new LoggedInDashboard(driver);
		dashboard.typeToSearch();
		dashboard.productDetailPage(driver);
		
		
		ProductDetailPage productdetail=new ProductDetailPage(driver);
		
		productdetail.verifyDescription();
		productdetail.checkReviews(driver);
		productdetail.verifyingPriceIsPresent();
	}

}
