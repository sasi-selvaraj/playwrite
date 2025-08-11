package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class salesinvite {
	Playwright playwright = Playwright.create();
	
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
 BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
 
 Page page =  Context .newPage();
	
	@Given("User should navigate to the salesinvite")
	public void user_should_navigate_to_the_salesinvite() { 
			page.navigate("http://82.25.104.142/?tab=license");
	
	new Page.NavigateOptions().setTimeout(60000);      }

	@Given("User Click to Add new")
	public void user_click_to_add_new() {
		page.locator("id=dynamicNewButton");
			


	}
	
	@Given("User enter the Email Address")
	public void user_enter_the_email_address() {
	    page.locator("id=email").fill("salesteam@gmail.com");
	    
	}
	
	@Given("User Select the Assign Region")
	public void user_select_the_assign_region() {
		       page.getByLabel("Assign Region *").selectOption("105");       
	          
	          
	}
	
	@Given("User Enter No of People")
	public void user_enter_no_of_people() {
	       
	        page.getByPlaceholder("Type the number of people").click(); 
	     page.getByPlaceholder("Type the number of people").fill("12");
	          page.getByPlaceholder("Type the number of people").click();                             
	               page.getByPlaceholder("Type the number of people").click(new Locator.ClickOptions()
	               .setClickCount(7));   
	               
	               }    
	
	@When("User Select Save button.")
	public void user_select_save_button() {
	 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	   
	}

}
