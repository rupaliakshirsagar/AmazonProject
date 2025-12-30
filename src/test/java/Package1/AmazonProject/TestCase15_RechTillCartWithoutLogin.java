package Package1.AmazonProject;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TestCase15_RechTillCartWithoutLogin extends BaseClass {
	
	@Test
	public void journeyTocartWithoutLogin() throws InterruptedException
	{
		
		HomePage homepage = new HomePage(driver);
		homepage.SearchingProduct();
		
		LoggedInDashboard dashboard=new LoggedInDashboard(driver);
		dashboard.productDetailPage(driver);
		dashboard.addingToCart();
		
	}

}

