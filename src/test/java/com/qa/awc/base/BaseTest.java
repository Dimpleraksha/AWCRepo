package com.qa.awc.base;

import java.util.Properties;

import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;
import com.qa.awc.factory.PlaywrightFactory;
import com.qa.awc.pages.W3LoginPage;
import com.qa.awc.pages.W3SignUpPage;

public class BaseTest {
	
	
	
	PlaywrightFactory pf;
	Page page;
	protected Properties prop;
	
	protected W3LoginPage loginpage;
	protected W3SignUpPage signuppage;
	
	
	
	@BeforeMethod
	public void setup()
	{
		pf = new PlaywrightFactory();
		prop = pf.init_prop();
		page = pf.initializeBrowser(prop);
		loginpage = new W3LoginPage(page);
		
		System.out.println("BaseTest loginpage = " + loginpage);
		
	}
	
	
	
//	@AfterMethod
//	public void tearDown()
//	{
//		page.context().browser().close();
//	}

}
