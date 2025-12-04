package Automation_project1;



import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrangeHRM_class {
	WebDriver driver;
	//@Test
	public static void main(String args[]) throws InterruptedException
	{
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\VICTUS\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("http://localhost/orangeHRM/orangehrm-5.8/web/index.php/auth/login");
		
		//driver.findElement(By.name("username")).click();
		
		
//		driver.findElement(By.name("username")).sendKeys("admin1234");
//		driver.findElement(By.name("password")).sendKeys("Don@orange1#2$5");
		
		
		
		
		WebElement username = driver.findElement(By.name("username"));
		Thread.sleep(2000);
		sendkeys(driver, username, 10, "admin1234");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.name("password"));
		sendkeys(driver, password, 20, "Don@orange1#2$5");
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"));
		clickOn(driver, login, 10);
		
		
		
		WebElement pim = driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a"));
		clickOn(driver, pim, 10);
		Thread.sleep(2000);
		WebElement add_emp = driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/header/div[2]/nav/ul/li[3]/a"));
		clickOn(driver, add_emp, 10);
		Thread.sleep(2000);
		
		WebElement first_name = driver.findElement(By.name("firstName"));
		sendkeys(driver, first_name, 10, "Don");
		WebElement last_name = driver.findElement(By.name("lastName"));
		sendkeys(driver, last_name, 10, "Jose");
		Thread.sleep(2000);
		WebElement save = driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]"));
		clickOn(driver, save, 10);
		Thread.sleep(2000);	
		//driver.close();
	}
	private static void sendkeys(WebDriver driver1, WebElement element, int timeout, String value)
	{
		new WebDriverWait(driver1, timeout).until(ExpectedConditions.visibilityOf(element));
		element.sendKeys(value);
	}
	private static void clickOn(WebDriver driver1, WebElement element, int timeout)
	{
		new WebDriverWait(driver1, timeout).until(ExpectedConditions.visibilityOf(element));
		element.click();
	}
 
}
//	@DataProvider(name="testdata")
	
