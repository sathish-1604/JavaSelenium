package testNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
    @DataProvider(name="login")
	public String[][] getData() {
		String [][] data = new String [2][2];
		data[0][0] = "sathish123@gamil.com";
		data[0][1] = "sathish123";
		
		data[1][0] = "vijay123@gamil.com";
		data[1][1] = "vijay123";
		
		return data;
	}
    @Test(dataProvider = "login")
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
