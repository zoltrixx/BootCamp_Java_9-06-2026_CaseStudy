package com.SeleniumDriverCommandsCaseStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EasyCalculationTest2 {

	WebDriver driver;
	String URL = "https://www.login.hiox.com/login?referrer=easycalculation.com/";

	@BeforeTest
	public void SetUp() throws Exception {
		driver = new ChromeDriver();
		driver.navigate().to(URL);
		driver.manage().window().maximize();
	}

	@Test
	public void WebsiteTest() throws Exception {

		driver.findElement(By.id("log_email")).sendKeys("9470143764");
		driver.findElement(By.id("log_password")).sendKeys("Ayush@11");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		
		 Thread.sleep(5000);

		String Title = driver.getTitle();
		System.out.println(Title);

		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

		int length = pageSource.length();
		System.out.println("Length: " + length);

		driver.findElement(By.name("q")).sendKeys("Bangalore");
		driver.findElement(By.xpath("//button[@class='search_button']")).click();

	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
