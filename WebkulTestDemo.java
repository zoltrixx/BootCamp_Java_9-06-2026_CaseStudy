package com.SeleniumDriverCommandsCaseStudy;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


	public class WebkulTestDemo {
		WebDriver driver;
		String URL = "https://store.webkul.com/";
		int total;

		@BeforeTest
		public void SetUp() {
			driver = new ChromeDriver();
			driver.navigate().to(URL);
			driver.manage().window().maximize();
			String Title = driver.getTitle();
			System.out.println("The Title is: " + Title);

		}
		
		@Test
		public void findElementByID() throws Exception {
			Thread.sleep(5000);
			
			List<WebElement> links = driver.findElements(By.xpath("//a"));
			int linkCount = links.size();
			total = total + links.size();
			
			System.out.println("Number of links : "+ linkCount);
			for(WebElement ele :links) {
				System.out.println(ele.isDisplayed());
				System.out.println(ele.isEnabled());
				System.out.println(ele.getAttribute("href"));
			}
		}
			
		@AfterTest
		public void tearDown() {
			driver.quit();
		}
	}

		
