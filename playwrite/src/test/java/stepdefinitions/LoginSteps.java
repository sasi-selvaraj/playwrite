package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	 Playwright playwright = Playwright.create();
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
     BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
     Page page =  Context .newPage();

	
	@Given("User should navigate to the Application")
	public void user_should_navigate_to_the_application() {
	page.navigate ("https://opensource-demo.orangehrmlive.com/");
	
	
	}
	
	
	@Given("User enter the username")
	public void user_enter_the_username() {

		 page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input").fill("Admin");
	   	
	}
	
	@Given("User enter the password")
	public void user_enter_the_password() {
		
		 page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input").fill("admin123");

	}
	
	@When("User click the login button")
	public void user_click_the_login_button() {
		
		page.locator("xpath=//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button").click();
        System.out.println("lanching my web app");
	  
	}



}
