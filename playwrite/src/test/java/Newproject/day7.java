package Newproject;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class day7 {

	public static void main(String[] args) {
		
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext Context = browser.newContext();
        
        Page page =  Context .newPage();
        page.navigate("https://opensource-demo.orangehrmlive.com/");
        page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input").fill("Admin");
        page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input").fill("admin123");
        page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button").click();
        
        BrowserContext Context1 = browser.newContext();
        Page page1 =  Context1 .newPage();
        page1.navigate("https://opensource-demo.orangehrmlive.com/");
        
        
        
        
       
       
        
        
	}

	 
}
