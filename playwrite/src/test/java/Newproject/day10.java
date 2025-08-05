package Newproject;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class day10 {

	public static void main(String[] args) {
		
		 Playwright playwright = Playwright.create();
		 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		 Page page =  browser.newPage();
		 page.navigate ("https://testsheepnz.github.io/BasicCalculator.html");
		 page.pause(); 
		 page.locator  ("id=number1Field").fill("11");
		 page.locator  ("id=number2Field").fill("12");
		 page.selectOption("id=selectOperationDropdown","4");
		 page.locator ("id=calculateButton").click();
		 Locator inputbox = page.locator("id=numberAnswerField");
		 String valueFromPage = inputbox.inputValue();
		 System.out.println("Value entered and read back: " + valueFromPage);	
		 
		 
		 
	      
		 
	}


}
