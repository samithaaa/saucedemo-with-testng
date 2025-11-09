package org.ictkerala.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {
	
	WebDriver driver;
    public Loginpage(WebDriver driver) {
		this.driver=driver;
	}

	public void setUsername(String uname) {
		
		WebElement user=driver.findElement(By.id("user-name"));
		user.clear();
		user.sendKeys(uname);
		
	}
	
	public void setPassword(String pass){
		
	WebElement passw=driver.findElement(By.id("password"));
	passw.clear();
	passw.sendKeys(pass);
	
	}
	
	public void setClick() {
		
		WebElement clkbtn=driver.findElement(By.id("login-button"));
		clkbtn.click();
		
	}
	
	public String errmsg() {

		WebElement err=driver.findElement(By.tagName("h3"));
		String acterr=err.getText();
		return acterr;
	}
	
	


}
