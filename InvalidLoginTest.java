package com.ecommerce;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class InvalidLoginTest extends BaseTest {
	@Test
	public void invalidLoginTest() {
		driver.findElement(By.id("user-name")).sendKeys("Wrong_user"); //username field
		driver.findElement(By.id("password")).sendKeys("Wrong_password"); //password field
		driver.findElement(By.id("login-button")).click(); //login button
		String errorMessage= driver.findElement(By.className("error-message-container")).getText();
		System.out.println("Actual Error Message:"+errorMessage);
		Assert.assertTrue(errorMessage.contains("Username and password do not match"));
	}

	
}