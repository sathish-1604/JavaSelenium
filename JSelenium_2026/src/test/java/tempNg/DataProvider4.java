package tempNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider4 {
   @DataProvider(name = "login",indices = {0,1},parallel = true)
   @Test
	public  String[][] getData1() {
		String[][] data = new String[2][2];
		data[0][0] ="sathish0606@gmail.com";
		data[0][1] ="Sathish123*";
		data[1][0] ="vimal123@gmail.com";
		data[1][1] ="vimal123";
		
		return data;

	}
   @Test(dataProvider = "login")
   public void demoLogin(String email,String pass) {
	   System.setProperty("webdriver.chrome.driver","./src/main/resources/chromedriver.exe");
   	   WebDriver driver = new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
       driver.get("https://demowebshop.tricentis.com/");
       driver.findElement(By.linkText("Log in")).click();
       driver.findElement(By.xpath("//label[text()='Email:']/following::input[@id='Email']")).sendKeys(email);
       driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pass);
       driver.findElement(By.xpath("//input[@value='Log in']")).click();
       driver.quit();
   }

}
