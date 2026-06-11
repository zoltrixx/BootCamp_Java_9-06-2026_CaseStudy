package com.SeleniumDriverCommandsCaseStudy;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AutmationTestDemo {

		WebDriver driver;
		int count = 0;
		String URL = "http://automationpractice.com/index.php/";

		@BeforeTest
		public void SetUp() {
			driver = new ChromeDriver();
			driver.navigate().to(URL);
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//input[@name='proceed']")).click();
			String Title = driver.getTitle();
			System.out.println("The Title is: " + Title);
			int length = Title.length();
			System.out.println("Title Length: " + length);
			String URL1 = driver.getCurrentUrl();
			if (URL == URL1) {
				System.out.println("SAME PAGE");
				
			}
			else {
				System.out.println("NOT SAME PAGE");
			}
			String pageSource = driver.getPageSource();
			System.out.println(pageSource);
			int pageSourcelength = driver.getPageSource().length();
			System.out.println(pageSourcelength);
		}
		
		@Test
		public void findElementByID() throws Exception {
			List<WebElement> links = driver.findElements(By.xpath("//a"));
			int linkCount = links.size();
			count = count + links.size();
			System.out.println("Number of links: " + linkCount);

			for (WebElement ele : links) {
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
	

