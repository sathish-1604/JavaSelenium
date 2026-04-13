package testNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import utils.DataUtils;

//extends DataUtils

     public class DataProvider2  extends DataUtils{
	    @Test(dataProvider = "getData")
	    public void login(String email, String pass) {
	    	System.setProperty("webdriver.chrome.driver","./src/main/resources/chromedriver.exe");
	    	WebDriver driver = new ChromeDriver();
	    	driver.get("https://www.facebook.com/");
			driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
			driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email);
			driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(pass);
			driver.findElement(By.xpath("//span[text()='Log in']")).click();
			driver.quit();
	    }
	
}
