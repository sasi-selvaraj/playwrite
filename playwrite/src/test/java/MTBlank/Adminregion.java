
package MTBlank;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;


import java.util.regex.Pattern;
public class Adminregion {
	
 public static void main(String[] args) {
	   
	 Playwright playwright = Playwright.create();
	 Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
     BrowserContext Context = browser.newContext(new Browser.NewContextOptions().setHttpCredentials("admin","admin"));
     Page page =  Context .newPage();
     
          page.navigate("http://82.25.104.142/?tab=region");
	      page.locator("id=dynamicNewButton").click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Name *")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Name *")).fill("Europe");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Code (Optional)")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Code (Optional)")).fill("ISS 336");
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("FR");
	      page.getByLabel("New Region").getByText("France").click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	      page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("cab");
          page.getByLabel("New Region").getByText("Cabo Verde").click();
	       page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).click();
	       page.locator("#selectedItems").getByRole(AriaRole.TEXTBOX).fill("cos");
	      page.getByLabel("New Region").getByText("Costa Rica").click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("new Ns Cuba")).getByRole(AriaRole.BUTTON).click();
	      page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("Cuba Edit Details")).getByRole(AriaRole.BUTTON).click();
	      page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("new Ns Cuba")).getByRole(AriaRole.BUTTON).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Name *")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Name *")).fill("Europe region");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Code (Optional)")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Region Code (Optional)")).fill("446 ISSO");
	      page.locator("#editCountriesSelectBox").click();
	      page.getByLabel("Edit Region").getByText("Italy").click();
	      page.getByLabel("Edit Region").getByText("Israel").click();
	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Israel ×$"))).locator("span").click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      
	      page.getByText("Products").click();
	      page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Plans$"))).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ New")).click();
	      page.getByPlaceholder("Enter plan name").click();
	      page.getByPlaceholder("Enter plan name").fill("New Plan");
	      page.locator("input[name=\"validity_period\"]").click();
	      page.locator("input[name=\"validity_period\"]").fill("5");
	      page.locator("input[name=\"validity_period\"]").click(new Locator.ClickOptions()
	        .setClickCount(3));
	      page.locator("input[name=\"validity_period\"]").fill("11");
	      page.locator("input[name=\"validity_period\"]").click();
	      page.locator("input[name=\"validity_period\"]").fill("70");
	      page.locator("select[name=\"validity_type\"]").selectOption("Month");
	      page.locator("input[name=\"renewal_limit\"]").click();
	      page.locator("input[name=\"renewal_limit\"]").click();
	      page.locator("select[name=\"renewal_type\"]").selectOption("Month");
	      page.getByText("Plan Name * Validity Period").click();
	      page.locator("#planModal").dblclick();
	      page.getByText("Enable Auto Renewal? Yes No").click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter plan name")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter plan name")).fill("New Plans");
	      page.locator("#editPlanForm input[name=\"validity_period\"]").click();
	      page.locator("#editAutoRenewalLimitSection").getByRole(AriaRole.SPINBUTTON).click();
	      page.locator("#editAutoRenewalLimitSection").getByRole(AriaRole.SPINBUTTON).fill("1");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Update")).click();
	      page.getByText("Licenses").click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ New")).click();
	      page.getByLabel("Select Product *").selectOption("17");
	      page.getByLabel("Select Plan *").selectOption("21");
	      page.getByRole(AriaRole.TEXTBOX).click();
	      page.getByLabel("New License").getByText("Eu").click();
	      page.getByLabel("New License").getByText("Eu", new Locator.GetByTextOptions().setExact(true)).click();
	      page.getByLabel("New License").getByText("Eu").click();
	      page.getByText("Choose one or more regions... Eu ×").click();
	      page.getByPlaceholder("Enter MRP for this license").click();
	      page.getByPlaceholder("Enter MRP for this license").fill("12");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
	      page.getByLabel("Select Plan", new Page.GetByLabelOptions().setExact(true)).selectOption("21");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      page.getByText("Sales Team", new Page.GetByTextOptions().setExact(true)).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ New")).click();
	      page.getByPlaceholder("Enter the email address").click();
	      page.getByPlaceholder("Enter the email address").press("CapsLock");
	      page.getByPlaceholder("Enter the email address").fill("T");
	      page.getByPlaceholder("Enter the email address").press("CapsLock");
	      page.getByPlaceholder("Enter the email address").fill("Test@gmail");
	      page.getByLabel("Assign Region *").selectOption("103");
	      page.getByPlaceholder("Type the number of people").click();
	      page.getByPlaceholder("Type the number of people").fill("12");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
	      
	      
	    }
	  
 
	}



