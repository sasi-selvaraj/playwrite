package Newproject;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

public class day9 {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext();
		context.tracing().start(new Tracing.StartOptions()
				.setScreenshots(true)
				.setSnapshots(true)
				.setSources(true));
		 Page page =  context.newPage();
		 page.navigate ("https://testsheepnz.github.io/BasicCalculator.html");
		 page.locator  ("id=number1Field").fill("11");
		 page.locator  ("id=number2Field").fill("12");
		 page.selectOption ("id=selectOperationDropdown","4");
		 page.locator  ("id=calculateButton").click();
		 Locator inputbox = page.locator("id=numberAnswerField");
		 String valueFromPage = inputbox.inputValue();
		 System.out.println("Value entered and read back: " + valueFromPage);	 
		    page.navigate("https://opensource-demo.orangehrmlive.com/");
	        page.locator ("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input").fill("Admin");
	        page.locator ("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input").fill("admin123");
	        page.locator ("xpath=//*[@id=\"ap65edp\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button").click();
	        context.tracing().stop(new Tracing.StopOptions()
	    		 .setPath(Paths.get("trace.zip")));
	       context.close();
	       
	       
	       
	       
	       
	       
	       
		       
	       
	       
	     
		
	}

}

