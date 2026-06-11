package com.SeleniumDriverCommandsCaseStudy;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EasyCalculationTest3 {

	public class LinksCount {

		WebDriver driver;
		int Total = 0;
		String url = "https://www.easycalculation.com/";

		@BeforeTest
		public void setup() {
			
			driver = new ChromeDriver();
			driver.navigate().to(url);
			driver.manage().window().maximize();

		}

		@Test
		public void LocatorsTest() throws Exception {

			driver.findElement(By.xpath("//a[normalize-space()='Calculators']")).click();
			Thread.sleep(10000);
			

			List<WebElement> links = driver.findElements(By.xpath("a"));
			int linkCount = links.size();
			Total = Total + links.size();

			System.out.println("Number of links : " + linkCount);
			for (int i = 1; i < links.size(); i++) {
				System.out.println(links.get(i).getText());
			}
		}

		@AfterTest
		public void TearDown() {

			//driver.quit();
		}
	}
}
