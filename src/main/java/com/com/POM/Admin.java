package com.com.POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Admin {
	@Test

	public void main1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name=\"Password\"]")).sendKeys("admin123");
		driver.findElement(By.cssSelector("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button").click();
		driver.findElement(By.className("oxd-main-menu-item active")).click();

driver.findElement(By.cssSelector(".oxd-button.oxd-button--medium.oxd-button--secondary")).click();

WebElement role = driver.findElement(By.xpath("//div[@class=\"oxd-select-text-input\"]"));

Select sel=new Select(role);

sel.selectByVisibleText("Admin");

driver.findElement(By.className("oxd-autocomplete-text-input--after")).sendKeys("sai123");

WebElement status = driver.findElement(By.xpath("//div[@class=\"oxd-select-text-input\"]"));

sel=new Select(status);

sel.selectByVisibleText("Enabled");

driver.findElement(By.xpath("//input[@class=\"oxd-input oxd-input--active\"]")).sendKeys("anuja");

driver.findElement(By.xpath("//input[@class=\"oxd-input oxd-input--active\"]")).sendKeys("latur");

driver.findElement(By.xpath("//input[@class=\"oxd-input oxd-input--active\"]")).sendKeys("latur");

		
		

}
}