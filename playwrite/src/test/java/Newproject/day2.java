package Newproject;


import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class day2 {
	

	public static void main(String[] args) {
		
		 Playwright playwright = Playwright.create();
		 
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 
		 Page page =  browser.newPage();
		 
		 page.navigate("https://www.lambdatest.com/selenium-playground/simple-form-demo");
		 
		 page.locator("input#user-message").fill("Hellosasi");
		 
		 page.locator("id=showInput").click();
		 
		 Locator textElement = page.locator("id=message"); 
		 
	     String text = textElement.textContent();

	     
	     System.out.println("Text content: " + text);
		 
	     page.locator("id=sum1").fill("50");
	     
	     page.locator("id=sum2").fill("50");
	     
		 page.locator("//*[@id=\"gettotal\"]/button").click();
		 
		 
		 Locator textElement1 = page.locator("id=addmessage");
		 
	     String text1 = textElement1.textContent();

	     System.out.println("Text content: " + text1);
	     
	     playwright.close();
	    	   
	    
	    
	     
	}

}

