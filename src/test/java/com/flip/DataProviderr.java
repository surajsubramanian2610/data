package com.flip;

	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
   

	public class DataProviderr {
		
		@DataProvider(name="mobile")
		public Object[][] mobilename() {
			 return new Object[][] {{"realme"}};
		}
		static WebDriver driver;
		static long start;		
		
		@BeforeClass(groups="default")
		public static void browserlaunch() {
			System.out.println("BROWSERLAUNCH");
			WebDriverManager.chromedriver().setup();
			 @SuppressWarnings("unused")
			 ChromeDriver driver=new ChromeDriver();
		    		 
		}
		@AfterClass(groups="default")
		public static void browserquit() {
			System.out.println("BROWSERQUIT");
			driver.quit();
		}
		
		@BeforeMethod(groups="default")
		public  void starttime() {
		 start=System.currentTimeMillis();
			System.out.println("BEFORE");
		}

		@AfterMethod
			public void endTime() {
			long end=System.currentTimeMillis();
			System.out.println("runningtime"+(end-start));
		}
		
		@Parameters("URL")
		@Test
		//@Test(groups="smoke")
		public void login( @Optional ("https://www.flipkart.com")String url) {
			System.out.println("method1");
			 driver.get(url);
			 driver.manage().window().maximize();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));			 	

			

		}
		
		@Test//(priority=1, dataProvider="mobile")
		//@Test(groups="smoke")
		public void search(String name) {
			System.out.println("method2");
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys(name,Keys.ENTER);
			
			
		}
		//@Ignore //ignore specific method
		
		@Test
		//@Test(priority=2, enabled=false)
		public void windowshandling() {
			System.out.println("method3");
			
		}
		
		@Test
		//@Test(priority=3, invocationCount=2)
		public void getproduct() {
			System.out.println("method4");
		}
		
		@Test
		//@Test(priority=5)
		public void validation() {
			System.out.println("method5");
	
		}
			

		}


		

