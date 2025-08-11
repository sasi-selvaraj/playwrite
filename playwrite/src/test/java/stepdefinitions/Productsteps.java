package stepdefinitions;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Productsteps {
	Playwright playwright = Playwright.create();
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
   BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
   Page page =  Context .newPage();

	@Given("User should navigate to the product")
	public void user_should_navigate_to_the_product() {
	page.navigate("http://82.25.104.142/?tab=products");
	new Page.NavigateOptions().setTimeout(60000);
	
	}
	
	@Given("User Click the   Add new button")
	public void user_click_the_add_new_button() {
	   page.locator("id=dynamicNewButton").click();
	}
	@Given("User enter the Product Name")
	public void user_enter_the_product_name() {
	    page.locator("id=productName").fill("Promax");
	    
	}
	@Given("User enter the description")
	public void user_enter_the_description() {
		page.locator("id=productDescription").fill("Increased productivity with streamlined workflows");
		page.locator("#step1").getByText("Browse").click();
	      page.locator("#productModal").setInputFiles(Paths.get("77777777777.PNG"));
	    
		
	}
	@When("User click the Next button")
	public void user_click_the_next_button() {
	    
		  page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
	}
	
	@When("User Select Organisation Feature")
	public void user_select_organisation_feature() {
		 page.locator("#step2 div").filter(new Locator.FilterOptions().setHasText("Limited Features")).nth(1).click();
	      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Limited Features")).check();
	}
	@When("User Select Property Feature")
	public void user_select_property_feature() {
		 page.locator("#propertyFeatures").selectOption("Limited features to specific number of properties");
		 }
	@When("User Enter Num of Display")
	public void user_enter_num_of_display() {
		 page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number of Properties")).click();
	      page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number of Properties")).fill("12");
	}
	@When("User Select Diaplay Of Feature")
	public void user_select_diaplay_of_feature() {
		page.locator("#displayFeaturesSelect").selectOption("Limited features to unlimited displays");
	      page.locator("#displayFeaturesSelect").selectOption("Limited features to specific number of displays");
	}
	@When("User Enter No Of Display")
	public void user_enter_no_of_display() {
		 page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number of Displays")).click();
	      page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number of Displays")).fill("20");
	}
	@When("User Click Next")
	public void user_click_next() {
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
	}
	
	@When("User Select the Expiration")
	public void user_select_the_expiration() {
		 page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Limited")).check();
	      page.locator("#expiryDuration").click();
	      page.locator("#expiryDuration").fill("20");
	      page.locator("#expiryUnit").selectOption("months");
	}
	@When("User Click the Save button")
	public void user_click_the_save_button() {
		 page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	}

	
}
