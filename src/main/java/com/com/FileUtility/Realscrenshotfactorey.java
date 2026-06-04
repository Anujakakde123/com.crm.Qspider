package com.com.FileUtility;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.crm.Data.Path;

public class Realscrenshotfactorey {
	

	    WebDriver driver;

	    @Test
	    public void realSreenShot() throws IOException {

	        // Read browser and url from properties file
	        String browser = ReadFromProperties.singleData("browser");

	        String url = ReadFromProperties.singleData("url");

	        // Create dynamic filename
	        String fileName =
	            ScreenShotFactory.createFile("dwsHome");

	        System.out.println(fileName);

	        // Browser launch
	        if(browser.equalsIgnoreCase("chrome")) {

	            driver = new ChromeDriver();
	        }

	        else if(browser.equalsIgnoreCase("firefox")) {

	            driver = new FirefoxDriver();
	        }

	        else if(browser.equalsIgnoreCase("edge")) {

	            driver = new EdgeDriver();
	        }

	        else {

	            driver = new ChromeDriver();
	        }

	        driver.manage().window().maximize();

	        driver.manage().timeouts()
	              .implicitlyWait(Duration.ofSeconds(15));

	        driver.get(url);

	        // Screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;

	        File from = ts.getScreenshotAs(OutputType.FILE);

	        File to = new File(
	            Path.getScreenPath() + fileName + ".png"
	        );

	        FileHandler.copy(from, to);

	        System.out.println("Screenshot captured successfully");

	        driver.close();
	    }
	}


