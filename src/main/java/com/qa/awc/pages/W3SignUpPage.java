package com.qa.awc.pages;

import com.microsoft.playwright.Page;

public class W3SignUpPage {
	private Page page;
	
	//1.private string locators - object repository
	private String Username= "input[name='username']";
	private String Password= "input[name='password']";
	private String Signin="div#submit button";
	private String heading="//h1[@class='heading']";
	
	
	//2.page constructor
	public W3SignUpPage(Page page)
    {
    	this.page=page;
    }
	
	
	
	public W3HomePage doLogin(String emailId, String password)
	{

	    System.out.println("App Credentials: " + emailId );
	    System.out.println("App Credentials: " + password );

	    page.fill(Username, emailId);
	    page.fill(Password, password);

	    page.click(Signin);
	    page.waitForTimeout(10000);
	    
	    System.out.println("Current URL : " + page.url());
	    System.out.println("Current Title : " + page.title());

	    return new W3HomePage(page);
	}
	
	
	public String getSignUpPageTitle()
	{
		String title=page.title();
		System.out.println("SignUp Page title :"+title);
		return title;
	}
	
	
	public String getSignUpPageurl()
	{
		String url = page.url();
		System.out.println("SignUp Page url :"+url);
		return url;
	}

}
