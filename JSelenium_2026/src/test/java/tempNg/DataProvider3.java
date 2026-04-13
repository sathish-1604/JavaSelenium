package tempNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import utils.ArrDataProvider3;


public class DataProvider3 extends ArrDataProvider3{
	@Test(dataProvider = "getData1")
	public void demoLogin(String data[]) {
		System.setProperty("webdriver.chrome.driver","./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.xpath("//label[text()='Email:']/following::input[@id='Email']")).sendKeys(data[0]);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(data[1]);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}
