package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import io.cucumber.java.en.Given;

public class Plansteps {
	Playwright playwright = Playwright.create();
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
    Page page =  Context .newPage();
    
	@Given("User should navigate to the plan")
	public void user_should_navigate_to_the_plan() {
	page.navigate("http://82.25.104.142/?tab=plans");
	 new Page.NavigateOptions().setTimeout(60000);
	
	}
	
	@Given("User Click the  Plan Add new button")
	public void user_click_the_plan_add_new_button() {
	page.locator("id=dynamicNewButton").click();
	
	}
	
	@Given("User enter the Plan name")
	public void user_enter_the_plan_name() {
	page.locator("xpath=//*[@id=\"planForm\"]/div[2]/div[1]/input").fill("Yearly");

	}
	
	@Given("User enter Validityperiod")
	public void user_enter_validityperiod() {
		 
	      page.locator("#planForm div").filter(new Locator.FilterOptions().setHasText("Validity Period")).nth(2).click();
	      page.locator("input[name=\"validity_period\"]").fill("12");
	      
	      page.locator("select[name=\"validity_type\"]").selectOption("Month");
	     
	     
	    }
	    
	@Given("User Enter the Auto Renewal Duration")
	public void user_enter_the_auto_renewal_duration() {
		 page.locator("input[name=\"renewal_limit\"]").click();
		 
	      page.locator("input[name=\"renewal_limit\"]").fill("12");
	      
	      page.locator("select[name=\"renewal_type\"]").selectOption("Month");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	}

}
