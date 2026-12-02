package com.playwright.project.PlaywrightFramework;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class MockAPI {

	Playwright pw;
	Browser browser;
	Page pg;
	BrowserContext context;

	@BeforeMethod
	public void setup() {
		pw = Playwright.create();
		browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Default is headless mode
		// Browser browser = pw.chromium().launch(new
		// BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
		// //Channel is used to launch the browser installed in the system. Default is
		// headless mode
		// Browser browser = pw.chromium().launch();
		context = browser.newContext(); // BrowserContext is used to create a new browser context. It is used to create
										// a new incognito window
		context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
		pg = context.newPage();
		pg.setDefaultTimeout(7000); // default timeout for all actions is 5 seconds. This will set the default
									// timeout to 7 seconds for all actions.
		pg.navigate("https://eventhub.rahulshettyacademy.com/");
		PlaywrightAssertions.setDefaultAssertionTimeout(7000); // default timeout for all assertions is 5 seconds. This
																// will set the default timeout to 7 seconds for all
																// assertions.
	}

	@Test(description = "This test to verify the mock API functionality")
	public void chrome() {

		assertThat(pg).hasTitle("EventHub — Discover & Book Events");
		pg.getByLabel("Email").fill("srideepu131@gmail.com");
		// pg.getByLabel("Password").fill("Sriram@123");
		pg.getByPlaceholder("••••••").fill("Sriram@123");
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
		assertThat(pg.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

		pg.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setStatus(200)
				.setContentType("application/json").setPath(Paths.get("src\\test\\java\\resources\\mock.json"))));
		;
		pg.navigate("https://eventhub.rahulshettyacademy.com/events");
		Locator eventcards = pg.getByTestId("event-card");
		assertThat(eventcards.first()).isVisible();
		System.out.println("Number of events displayed: " + eventcards.count());
		assertThat(pg.locator(".mx-1").first()).isVisible();
		pg.waitForTimeout(10000);

		pg.route("**/api/events**", route -> route.fulfill(new Route.FulfillOptions().setStatus(200)
				.setContentType("application/json").setPath(Paths.get("src\\test\\java\\resources\\mock2.json"))));
		pg.navigate("https://eventhub.rahulshettyacademy.com/events");
		Locator eventcards1 = pg.getByTestId("event-card");
		assertThat(eventcards1.first()).isVisible();
		System.out.println("Number of events displayed: " + eventcards1.count());
		assertThat(pg.locator(".mx-1").first()).isHidden();
		pg.waitForTimeout(10000);
		
	}
		@Test(description = "This test is to verify the resume functionality of the API")
		public void Resumemock() {
		
			
		pg.getByLabel("Email").fill("srideepu131@gmail.com");
		// pg.getByLabel("Password").fill("Sriram@123");
		pg.getByPlaceholder("••••••").fill("Sriram@123");
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
			
		pg.getByTestId("nav-bookings").click();
		pg.route("**/api/bookings**", route -> route.resume(new Route.ResumeOptions().setUrl("https://api.eventhub.rahulshettyacademy.com/api/bookings/85953")));
		
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View Details")).first().click();
		
		assertThat(pg.getByText("Access Denied")).isVisible();
		}
		
		
}
