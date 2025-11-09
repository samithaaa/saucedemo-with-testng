package org.ictkerala.test.testcases;

import org.ictkerala.test.base.TestBase;
import org.ictkerala.test.pages.AutomationConstants;
import org.ictkerala.test.pages.Loginpage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {
	
	Loginpage obj;
	@BeforeClass
	public void objinit()
	{
		obj=new Loginpage(driver);
	}
	@Test
	public void tc001()
	{	obj.setUsername("Sam");
		obj.setPassword("asdf");
		obj.setClick();
		String err=obj.errmsg();
		Assert.assertEquals(err,AutomationConstants.loginerr);
	}
	
	
	
}
