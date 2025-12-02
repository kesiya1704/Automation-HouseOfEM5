package testpackg;
import org.testng.annotations.Test;
import basepackg.BaseClassEM;
import pagepackg.PageClassEM;

public class TestClassEM extends BaseClassEM{
	
	@Test
	public void testCreate() throws Exception
	{
		PageClassEM ob = new PageClassEM(driver);
		ob.titleVeri();
		ob.logincli();
		ob.signup("Demouserbot07@gmail.com", "123123");
		ob.signcli();
		ob.loginveri();
		ob.collect();
		ob.firstcollclick();
		ob.sort();
		ob.priceclick();
		ob.newArr();
		ob.moveprod();
		ob.addcart();
		ob.moveback();
		ob.movecoll();
		ob.scrolldown();
		ob.yearly();
		ob.cart();
		ob.screenshot();
		
		
		
	}
	
}
