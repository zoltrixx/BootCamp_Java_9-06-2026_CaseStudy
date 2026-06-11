package com.SeleniumDriverCommandsCaseStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EasyCalculationTest {

	WebDriver driver;
	String url = "https://www.login.hiox.com/login?referrer=easycalculation.com";

	@BeforeTest
	public void setup() {
		
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();

	}

	@Test
	public void LocatorsTest() throws Exception{

        // ✅ Perform Login
        driver.findElement(By.id("log_email")).sendKeys("9470143764");
        driver.findElement(By.id("log_password")).sendKeys("Ayush@11");
        driver.findElement(By.xpath("//input[@name='log_submit']")).click();
        
        Thread.sleep(3000);
        
        String Title = driver.getTitle();
        System.out.println(Title);
        
        
        // ✅ Get Page Source
        String pageSource = driver.getPageSource();
        System.out.println("----- PAGE SOURCE START -----");
        System.out.println(pageSource);
        System.out.println("----- PAGE SOURCE END -----");

        // ✅ Get Page Source Length
        int pageLength = pageSource.length();
        System.out.println("Page Source Length: " + pageLength);
		}
		
		
	@AfterTest
	public void TearDown() {

		//driver.quit();
	}
}


