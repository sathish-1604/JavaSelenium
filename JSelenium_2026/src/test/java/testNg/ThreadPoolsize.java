package testNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadPoolsize {

	@Test(enabled = false,invocationCount = 4,threadPoolSize = 2,invocationTimeOut = 20000)
	public void bigBasket() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.findElement(By.xpath("//input[@placeholder='Search for Products...']")).sendKeys("vegetables",Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}
	 @Test (timeOut = 10000)
	    public void jioMart() {
			System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.jiomart.com/?tab=groceries");
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.findElement(By.xpath("//button[@id='btn_location_close_icon']")).click();
			driver.findElement(By.id("rel_pincode")).sendKeys("600083");
			driver.findElement(By.id("btn_pincode_submit")).click();
			driver.findElement(By.xpath("//span[@id='btn_search_list']")).click();
			driver.findElement(By.xpath("//textarea[@id='rel_search_val']")).sendKeys("Juice",Keys.TAB,Keys.TAB,Keys.ENTER);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			driver.quit();
		}
}
