package com.qa.awc.pages;

import com.microsoft.playwright.Page;

public class W3LoginPage {
	
	private Page page;
	
	//1.private string locators - object repository
	private String w3idPassword= "div[id='credsDiv']";
	
	//2.page constructor
    public W3LoginPage(Page page)
    {
    	this.page=page;
    }
    
    //3.Page action or methods
    public String getLogininPageTitle()
    {
    	String title = page.title();
    	System.out.println("Page title is :"+title);
    	return title;
    }
    
    public String getLoginPageurl()
    {
    	String url = page.url();
    	System.out.println("Page url is :"+url);
    	return url;
    }
    
    
    public W3SignUpPage NavigateToSignUpPage() throws Exception
    {
      	page.locator(w3idPassword).click();
     	return new W3SignUpPage(page) ; 	
    }   
     
    
    
    
}
