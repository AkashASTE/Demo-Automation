package com.akash.qa.automation_project;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sauceDemoLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		WebElement UserName = driver.findElement(By.id("user-name"));
		           UserName.sendKeys("standard_user");
		WebElement Password = driver.findElement(By.id("password"));
		           Password.sendKeys("secret_sauce");
		WebElement LoginButton = driver.findElement(By.id("login-button"));
		           LoginButton.click();
		          
		    
	}

}
