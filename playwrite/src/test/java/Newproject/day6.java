package Newproject;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class day6 {

	public static void main(String[] args) {
		
		 Playwright playwright = Playwright.create();
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
         BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
         Page page =  Context .newPage();
         page.navigate("https://the-internet.herokuapp.com/basic_auth");
         
         System.out.println(page.locator("h3").textContent());
         
         
         
         
         
         
         
         
         
	}
}
