package testNg;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Pro2 {
	@Test
	public  void faceBook() {
		System.setProperty("webdriver.chrome.driver","./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("sathishvelu1234@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("qweAsd123");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		driver.quit();

	}
}
