package Newproject;



	

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

	public class day4 {
	  public static void main(String[] args) {
	    try (Playwright playwright = Playwright.create()) {
	      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	        .setHeadless(false));
	      BrowserContext context = browser.newContext();
	      Page page = context.newPage();
	      page.navigate("https://www.techzarinfo.com/");
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Request Consultation")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).fill("test");
	      page.getByText("Phone Number").click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number")).fill("123456789");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email Address")).fill("123@gmail.com");
	      page.getByLabel("Country").selectOption("Azerbaijan");
	      page.getByText("Service", new Page.GetByTextOptions().setExact(true)).click();
	      page.getByLabel("Service", new Page.GetByLabelOptions().setExact(true)).selectOption("Application Development");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Your message")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Your message")).fill("test");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
	      page.navigate("https://www.techzarinfo.com/thankyou");
	       
	      
	      
	    }
	  }
	}


