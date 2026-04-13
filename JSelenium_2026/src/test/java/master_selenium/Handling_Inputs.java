package master_selenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Inputs {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","./src/main/resources/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	    for (int i = 0; i < 5; i++) {
	    	driver.findElement(By.xpath("//*[text()='Add Element']")).sendKeys(Keys.ENTER);
			
		}
	    for (int i = 0; i < 5; i++) {
	    	driver.findElement(By.xpath("//button[@class='added-manually']")).sendKeys(Keys.ENTER);
			
		}

	}

}
