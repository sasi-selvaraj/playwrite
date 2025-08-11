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

public class Regionsteps {
 
	
	 Playwright playwright = Playwright.create();
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
     BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
     Page page =  Context .newPage();
     @Given("User should navigate to the Application")
     public void user_should_navigate_to_the_application() {
    	 
    	 page.navigate ("http://82.25.104.142/?tab=region");
    	    new Page.NavigateOptions().setTimeout(60000);
     }
	@Given("User Click the Add new button")
	public void user_click_the_add_new_button() {
   
    
    page.locator("id=dynamicNewButton").click();
	    
	}
	
	@Given("User enter the Region name")
	public void user_enter_the_region_name() {
		page.locator("id=regionName").fill("South Korea");
		
	
	    	}
	@Given("User enter the Region Code")
	public void user_enter_the_region_code() {
		page.locator("id=regionCode").fill("+82");
	    	}
	
	
	@Given("User Select Countires")
	public void user_select_countires() {
	
		
		  page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("dom");
	      page.getByLabel("New Region").getByText("Dominica", new Locator.GetByTextOptions().setExact(true)).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("bra");
	      page.getByLabel("New Region").getByText("Brazil").click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("cos");
	      page.getByLabel("New Region").getByText("Costa Rica").click();
	      
         }
     
	@When("User click the Save button")
	public void user_click_the_save_button() {
		page.locator("type=submit").click();
	    
	}
	
}
