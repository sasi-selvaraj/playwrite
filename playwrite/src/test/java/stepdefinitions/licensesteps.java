package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class licensesteps {
	Playwright playwright = Playwright.create();
	
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
  BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
  
  Page page =  Context .newPage();
@Given("User should navigate to the License")
public void user_should_navigate_to_the_license() {
	
	page.navigate("http://82.25.104.142/?tab=license");
	new Page.NavigateOptions().setTimeout(60000);
	
}

@Given("User Click Add new button")
public void user_click_add_new_button() {
    page.locator("id=dynamicNewButton").click();
}
@Given("User select Product")
public void user_select_product() {
	 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ New").setExact(true)).click();
     page.getByLabel("Select Product *").selectOption("18");
}
@Given("User select plan")

public void user_select_plan() {
	 page.getByLabel("Select Plan *").selectOption("22");
}
@Given("User select region")
public void user_select_region() {
	 page.locator("#licenseRegionSelectBox").click();
     page.getByLabel("New License").getByText("dubai").click();
     
     page.getByLabel("New License").getByText("EU").click();
     
     page.getByRole(AriaRole.TEXTBOX).click();
}
@Given("User Select price")
public void user_select_price() {
	 page.getByPlaceholder("Enter MRP for this license").click();
	 
     page.getByPlaceholder("Enter MRP for this license").fill("1112");
}


@When("User click save button")
public void user_click_save_button() {
	 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
}


	
}
