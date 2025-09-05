package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
  //step 1
	@FindBy(id="email")
	WebElement un;
	
	@FindBy(id="pass")
	WebElement pwd;
	
	@FindBy(name="login")
	WebElement login;
	
	//step2
	public void userName()
	{
		un.sendKeys("emailid@gmail.com");
	}
	public void password()
	{
		pwd.sendKeys("pwd123");
	}
	public void loginWithValidCrendentials()
	{
		login.click();
	}
	//step3
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
}
