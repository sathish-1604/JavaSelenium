package mini_projects;


import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import org.testng.annotations.Test;

import utils.SignUpGen;


public class SignUpGenius  {
	

	@Test(dataProvider = "getdata",dataProviderClass = SignUpGen.class)
	public  void logIn(String email, String pass) {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebDriverWait wait = new WebDriverWait(driver, 10);
		driver.get("https://www.signupgenius.com/");
		driver.findElement(By.xpath("//button[@type='button']/following::a[text()='Log In']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Got it!']"))).click();
		//driver.findElement(By.xpath("//a[text()='Got it!']")).click()
		driver.findElement(By.xpath("//input[@name='loginemail']")).sendKeys(email);
		driver.findElement(By.xpath("//label[text()='Password']/following::input[@name='pword' and @id='pword']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@name='submit'][@value='Log in']")).click();
		String text = driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]")).getText();
		System.out.println(text);
		driver.quit();
	}



}
