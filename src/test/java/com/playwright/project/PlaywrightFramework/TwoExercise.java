package com.playwright.project.PlaywrightFramework;

import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.*;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class TwoExercise {

	Playwright pw;
	Browser browser;
	Page pg;	
	BrowserContext context;
	@BeforeMethod(alwaysRun = true)
	public void setup() {
		pw = Playwright.create();
		browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //Default is headless mode
		context = browser.newContext(); //BrowserContext is used to create a new browser context. It is used to create a new incognito window
		context.tracing().start(new Tracing.StartOptions()
				  .setScreenshots(true)
				  .setSnapshots(true)
				  .setSources(true));
		
		
		pg = context.newPage(); //newPage() is used to create a new page in the browser context. It is used to create a new tab in the incognito window
		pg.navigate("https://rahulshettyacademy.com/loginpagePractise/");
	}
	
	@Test(description = "This test is to verify the title of the page and login functionality")
	public void ChildWindow() {
		Locator text = pg.locator(".blinkingText");
		Page secondpage = context.waitForPage(() -> text.first().click());
		secondpage.waitForLoadState();
		System.out.println(secondpage.title());
		String fulltext = secondpage.locator(".red").textContent();
		String mailid = fulltext.split("at")[1].trim().split(" ")[0];
		System.out.println(mailid);
		pg.getByLabel("Username:").fill(mailid);
		pg.waitForLoadState();
		System.out.println(pg.getByLabel("Username:").inputValue());
		//pg.waitForTimeout(10000);		
	}	
	
	@Test(description = "This test is to verify the title of the page and login functionality",groups = {"Smoke"})
	public void loginpage()
	{
		Locator userradio = pg.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
		userradio.click();
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
		Assert.assertTrue(userradio.isChecked());
		
		pg.getByRole(AriaRole.COMBOBOX).selectOption("consult");
		
		Locator chkbox = pg.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I agree to the terms and conditions"));;
		chkbox.check();
		Assert.assertTrue(chkbox.isChecked());
		pg.waitForTimeout(10000);
	}
	
	
	@AfterMethod
	public void teardown() {
		context.tracing().stop(new Tracing.StopOptions()
				  .setPath(Paths.get("trace.zip")));
		pw.close();
	}

}
