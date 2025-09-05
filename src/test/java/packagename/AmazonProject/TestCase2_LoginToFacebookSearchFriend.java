package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase2_LoginToFacebookSearchFriend
{
	WebDriver driver;
		@Test
	public void withValidCredentails()
	{
	 driver=new ChromeDriver();	
	 driver.get("https://www.facebook.com");
	 driver.manage().window().maximize();
	 LoginPage loginpage=new LoginPage(driver);
	 loginpage.userName();
	 loginpage.password();
	 loginpage.loginWithValidCrendentials();
	 
	 
	}
}
