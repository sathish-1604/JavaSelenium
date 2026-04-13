package tempNg;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossB1 {
	WebDriver driver;
	@Parameters({"emailId","password","browser"})
    @Test
	public  void crossBrowser(String email,String pass, String browser) {
		switch (browser) {
		case "chrome":
			     System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
			     driver = new ChromeDriver();
			break;
		case "msedge":
			System.setProperty("webdriver.edge.driver", "./src/main/resources/msedgedriver.exe");
			driver = new EdgeDriver();
		break;

		default:
			System.err.println("Provide a valid browser name?");
			break;
		}
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.xpath("//label[text()='Email:']/following::input[@id='Email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pass);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

	}

}
