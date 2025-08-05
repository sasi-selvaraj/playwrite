package Newproject;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class day5 {

	public static void main(String[] args) {
		 Playwright playwright = Playwright.create();
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 Page page =  browser.newPage();
		 page.navigate("https://letcode.in/alert");
		 
		 page.onDialog(dialog -> { 
			 System.out.println(dialog.message());
			 System.out.println(dialog.defaultValue());
			 dialog.accept("sasi");
				 
		 });
		 
		 page.locator("id=accept").click();
		 page.locator("id=prompt").click();
		 
		 System.out.println(page.locator("#myname").textContent());
		 
		 
		 
		 
	
	}

}
