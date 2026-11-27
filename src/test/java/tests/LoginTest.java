package tests;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
public class LoginTest {
	@Test
	public void verifyLogin()
	{
		WebDriver d=new ChromeDriver();
		d.get("https://the-internet.herokuapp.com/login");
		d.manage().window().maximize();
		LoginPage p=new LoginPage(d);
		p.enterUsername("tomsmith");
		p.enterPassword("SuperSecretPassword!");
		p.clickOnLogin();
		WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("flash"), 
				"You logged into a secure area!"));
		Assert.assertTrue(true, "You logged into a secure area!");
		System.out.println("login successfully...");
		d.quit();
		
		
	}

}
