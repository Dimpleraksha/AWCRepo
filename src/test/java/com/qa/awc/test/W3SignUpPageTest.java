package com.qa.awc.test;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.awc.base.BaseTest;
import com.qa.awc.constants.AppConstants;

public class W3SignUpPageTest extends BaseTest {
			
	
	@Test(priority=1)
	public void signUpPageNavigationTest() throws Exception
	{
		System.out.println("Test loginpage = " + loginpage);
		signuppage = loginpage.NavigateToSignUpPage();
		String actsignuppagetitle = signuppage.getSignUpPageTitle();
		System.out.println("Page actual title :"+actsignuppagetitle);
		Assert.assertEquals(actsignuppagetitle, AppConstants.SIGNUP_PAGE_HEADING);
		
		
	}
	
	@Test(priority=2)
	public void W3SignPageLoginTest() throws Exception
	{
		signuppage = loginpage.NavigateToSignUpPage();
		signuppage.doLogin(prop.getProperty("username").trim(),prop.getProperty("password").trim());
		
		
	}
	
		
//	@Test(priority=3)
//	public void W3SignUpPageUrlTest()
//	{
//		String actualurl = signuppage.getSignUpPageurl();
//		Assert.assertEquals(actualurl, prop.getProperty("SignUpurl"));
//	}
	
	

}
