package com.com.POM;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;


public class Admin1 {




		@Test
		public void main() throws InterruptedException {
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
			
			driver.findElement(By.xpath("//button[text()=' Login ']")).click();
			driver.findElement(By.xpath("(//li[@class='oxd-main-menu-item-wrapper']/a)[1]")).click();

			driver.findElement(By.xpath("//div[@class='orangehrm-header-container']/button")).click();
		
			Actions act=new Actions(driver);
	     	driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
	     	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	     	
	     
	     	driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
	     	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	     	Random r=new Random();
	     	int num=r.nextInt(1000);
	     	String name="Anuja"+num;
	     	String pass="Anuja"+"@"+num;
	     	
	     	driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]")).sendKeys(pass);
	     	
	     	
	     	driver.findElement(By.xpath("//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']/input")).sendKeys("ab");
	     	Thread.sleep(3000);
	     	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	     	
	     	driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(name);
	     	
	     	Thread.sleep(2000);
	     	driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys(pass);
	     	
	     	driver.findElement(By.xpath("//button[@type='submit']")).click();
	     	
	     	act.scrollByAmount(0,500).perform();
	     	WebElement UserName = driver.findElement(By.xpath("//div[text()='"+name+"']"));
	     	assertTrue(UserName.isDisplayed(), "User is not created successfully");
	     	
			
		}

	
}
