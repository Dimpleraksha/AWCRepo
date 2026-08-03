package com.qa.awc.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
	
	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;
	Properties prop;
	
	private static ThreadLocal<Playwright> tlplaywright = new ThreadLocal<Playwright>();
	private static ThreadLocal<Browser> tlbrowser = new ThreadLocal<Browser>();
	private static ThreadLocal<BrowserContext> tlbrowsercontext = new ThreadLocal<BrowserContext>();
	private static ThreadLocal<Page> tlpage = new ThreadLocal<Page>();
	
	
	public static Playwright getPlaywrite()
	{
		return tlplaywright.get();
	}
	
	public static Browser getBrowser()
	{
		return tlbrowser.get();
	}
	
	public static BrowserContext getBrowserContext()
	{
		return tlbrowsercontext.get();
	}
	
	public static Page getPage()
	{
		return tlpage.get();
	}
	
	
		
	
	

	public Page initializeBrowser(Properties prop)
	{
		String browserName = prop.getProperty("browser").trim();
		System.out.println("browser name is:" +browserName);
		
		//playwright = Playwright.create();
		
		tlplaywright.set(Playwright.create());
		
		
		//cross browser logic
		
		switch (browserName.toLowerCase()) {
		case "chromium":
			//browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			tlbrowser.set(getPlaywrite().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
			
		case "firefox":
			//browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			tlbrowser.set(getPlaywrite().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
			
		case "safari":
			//browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			tlbrowser.set(getPlaywrite().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
			
		case "chrome":
			//browser=playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));
			tlbrowser.set(getPlaywrite().chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false)));
			break;

		default:
			System.out.println("please pass the right browser name...");
			break;
		}
		
		
		tlbrowsercontext.set(getBrowser().newContext());
		tlpage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url").trim());
				
		
		
//		browsercontext = browser.newContext();
//		page=browsercontext.newPage();
//		page.setDefaultNavigationTimeout(60000);
//		page.setDefaultTimeout(60000);
//
//		page.navigate(prop.getProperty("url").trim(),
//				new Page.NavigateOptions()
//				.setWaitUntil(com.microsoft.playwright.options.WaitUntilState.COMMIT)
//		        .setTimeout(60000));
				
		return getPage();
		
	}
	
	
	/**
	 * this method is used to initialize the properties from config file
	 * @return 
	 */
	public Properties init_prop()
	{
		try {
			FileInputStream ip = new FileInputStream("./src/test/resources/config/config.properties");
			prop = new Properties();
			prop.load(ip);
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		return prop;
	}
	
	
}
