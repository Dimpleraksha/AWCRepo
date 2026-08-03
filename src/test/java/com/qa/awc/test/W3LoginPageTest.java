package com.qa.awc.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.awc.base.BaseTest;


public class W3LoginPageTest extends BaseTest {
	
	
	
	
	@Test(priority=1)
	public void W3LoginPageUrlTest()
	{
		
		String actualurl = loginpage.getLoginPageurl();
		Assert.assertEquals(actualurl,prop.getProperty("url").trim());
	}
	
//	@Test(priority=2)
//	public void W3LoginTest() throws Exception
//	{
//		loginpage.NavigateToSignUpPage();
//		
//	}
		
	
	
	
	
	

}
