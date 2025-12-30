package Package1.AmazonProject;

import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase10_UpdatequantityInCart extends BaseClass {
	
	@Test(dataProvider = "dataProviderCode", dataProviderClass = TestData.class)
	public void modifyQuantityInCart(String userId1, String password2) throws InterruptedException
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
		dashboard.addingToCart();
		
		CartPage cartpage=new CartPage(driver);
		
		cartpage.addMoreItems();
		cartpage.addMoreItems();
		cartpage.removeItems();
	}

}
