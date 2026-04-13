package js_basics;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class JsBasics_One {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.flipkart.com/");
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File src = ts.getScreenshotAs(OutputType.FILE);
	    File dest = new File("./screenshots/img1.jpeg");
	    FileHandler.copy(src, dest);
		/*
		 * driver.findElement(By.xpath("//span[@class='b3wTlE']")).click(); WebElement
		 * element = driver.findElement(By.xpath("//div[@class='uRvp6e']")); File src1 =
		 * element.getScreenshotAs(OutputType.FILE); File dest1 = new
		 * File("./screenshots/img2.jpeg"); FileHandler.copy(src1, dest1);
		 */
	    driver.quit();

	}

}
