package Package1.AmazonProject;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utility.BaseClass;
import Utility.TestData;

public class TestCase12_EnsureTotalItemInCartAndCheckoutPage extends BaseClass {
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
	
	
	CartPage cartpage=new CartPage(driver);
	cartpage.goToCart();
	//cartpage.clickOnProceedToBuy();
	//cartpage.clickOnDeliverToThisAddrs();
	System.out.println("total item in cart are:-"+cartpage.countTotalItemInCart(driver));
	System.out.println("total item in cart are:-"+cartpage.totalItemOnCheckOutPage(driver));
	Assert.assertEquals(cartpage.countTotalItemInCart(driver), cartpage.totalItemOnCheckOutPage(driver), "List contents are not equal!");

	
	
}
}