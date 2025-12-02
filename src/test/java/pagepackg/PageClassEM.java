package pagepackg;
import java.io.File;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PageClassEM {

		WebDriver driver;
		
		@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
		WebElement login;
		
		@FindBy(xpath="//*[@id=\"CustomerEmail\"]")
		WebElement email;
		
		@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
		WebElement pass;
		
		@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
		WebElement signin;
		
		@FindBy(xpath="//*[@id=\"velaMegamenu\"]/nav/ul/li[1]/a[1]/span")
		WebElement collection;
		
		@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[3]/div/div[1]/div/a")
		WebElement perfume;
		
		@FindBy(xpath="/html/body/div[3]/main/div[4]/div/div/div/div[2]/div/div[2]/div/div/div[1]/div/button")
		WebElement sortby;
		
		@FindBy(xpath="/html/body/div[3]/main/div[4]/div/div/div/div[2]/div/div[2]/div/div/div[1]/div/ul/li[1]/button")
		WebElement newarrival;
		
		@FindBy(xpath="//*[@id=\"sort-option-3\"]/button")
		WebElement pricedesc;
		
		@FindBy(xpath="//*[@id=\"7918711275574\"]/div[1]/div[2]/div/div/a")
		WebElement prod;
		
		@FindBy(xpath="//*[@id=\"7918711275574\"]/div[1]/div[2]/div/div/div[2]/button")
		WebElement addcart;
		
		@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[3]/div/div[11]/div/a")
		WebElement year;
		
		@FindBy(xpath="//*[@id=\"AddToCartText\"]")
		WebElement yearadd;
		
		@FindBy(xpath="//*[@id=\"monster-cart-wrapper\"]/div")
		WebElement allct;
		
		public PageClassEM(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		public void titleVeri()
		{
			String exp="Best Body Perfume Brand for Men and Women Online in India – House of EM5";
			String act=driver.getTitle();
			System.out.println(act);
			Assert.assertEquals(act, exp);
		}

		public void logincli()
		{
			login.click();
		}
		
		public void signup(String emal,String passwrd)
		{
			email.sendKeys(emal);
			pass.sendKeys(passwrd);
		}
		
		public void signcli()
		{
			signin.click();
		}
		
		public void loginveri()
		{
			String exp="https://www.houseofem5.com/account";
			String act=driver.getCurrentUrl();
			System.out.println(act);
			Assert.assertEquals(act, exp);
		}
		
		public void collect()
		{
			Actions act=new Actions(driver);
			act.moveToElement(collection).perform();
		}
		
		public void firstcollclick()
		{
			perfume.click();
		}
		
		public void sort()
		{
			sortby.click();
		}
		
		public void priceclick()
		{
			pricedesc.click();
		}
		
		public void newArr()
		{
			sortby.click();
		}
		
		public void moveprod()
		{
			Actions act=new Actions(driver);
			act.moveToElement(prod).perform();
		}
		
		public void addcart()
		{
			addcart.click();
		}
		
		public void moveback()
		{
			driver.navigate().back();
			driver.navigate().back();
			driver.navigate().back();
			driver.navigate().back();
		}
		
		public void movecoll()
		{
			Actions act=new Actions(driver);
			act.moveToElement(collection).perform();
		}
		
		public void scrolldown()
		{
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,500)","");
		}
		
		public void yearly()
		{
			year.click();
		}
		
		public void cart()
		{
			yearadd.click();
			
		}
		
		public void screenshot() throws Exception
		{
					
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
			allct.click();
			File screenshotsem = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenshotsem,new File("./Screenshot/screenshotsem.png"));
		}
		
}
