package com.playwright.project.PlaywrightFramework;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;

public class Basics {
	
	Playwright pw;
	Browser browser;
	Page pg;
	BrowserContext context;
	@BeforeMethod
	public void setup() {
		pw = Playwright.create();
		browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //Default is headless mode
		//Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false)); //Channel is used to launch the browser installed in the system. Default is headless mode
		//Browser browser = pw.chromium().launch();
		context = browser.newContext(); //BrowserContext is used to create a new browser context. It is used to create a new incognito window
		context.tracing().start(new Tracing.StartOptions()
				  .setScreenshots(true)
				  .setSnapshots(true)
				  .setSources(true));
		pg = context.newPage();
		pg.setDefaultTimeout(7000); //default timeout for all actions is 5 seconds. This will set the default timeout to 7 seconds for all actions.
		pg.navigate("https://eventhub.rahulshettyacademy.com/");
		PlaywrightAssertions.setDefaultAssertionTimeout(7000); //default timeout for all assertions is 5 seconds. This will set the default timeout to 7 seconds for all assertions.
	}
	
	@Test(description = "This test is to verify the title of the page and login functionality")
	public void chrome() {

		
		assertThat(pg).hasTitle("EventHub — Discover & Book Events");
		pg.getByLabel("Email").fill("srideepu131@gmail.com");
		//pg.getByLabel("Password").fill("Sriram@123");
		pg.getByPlaceholder("••••••").fill("Sriram@123");
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
		assertThat(pg.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
		pg.navigate("https://eventhub.rahulshettyacademy.com/admin/events");      
		pg.locator("#event-title-input").fill("Srideepu Event"); //css selector
		pg.locator("#admin-event-form textarea").fill("This is a test event created by Srideepu");
		//pg.getByPlaceholder("Describe the event…").fill("This is a test event created by Srideepu");
		pg.getByLabel("Category").selectOption("Concert");
		pg.getByLabel("City").fill("Bangalore");
		pg.getByLabel("Venue").fill("MG Road");
		pg.getByLabel("Event Date & Time").fill("2026-12-03T00:33");
		pg.getByLabel("Price ($)").fill("1000");
		pg.locator("#total-seats").fill("100");
		//pg.waitForTimeout(10000);
		pg.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(10000)); //default timeout for all actions is 5 seconds. This will set the timeout to 10 seconds for this action.
		assertThat(pg.getByText("Event created!")).isVisible();
		
		
		//navigate to events page and verify the event is created
		pg.locator("#nav-events").click();
		Locator eventcards = pg.getByTestId("event-card");
		Locator targetcard = eventcards.filter(new Locator.FilterOptions().setHasText("Srideepu Event"));
		assertThat(targetcard).isVisible();
		String seatnum = targetcard.getByText("seats").innerText();
		int seatbefore = Integer.parseInt(seatnum.split(" ")[0]);
		System.out.println("Seats available: " + seatnum);
		targetcard.getByTestId("book-now-btn").click();
		
		pg.getByLabel("Full Name").fill("Sriram");
		pg.getByLabel("Email").fill("srideepu131@gmail.com");
		pg.getByLabel("Phone Number").fill("8792583669");
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
		assertThat(pg.getByText("Booking Confirmed! 🎉")).isVisible();
		String ref = pg.locator(".booking-ref").innerText();
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View My Bookings")).click();
		pg.waitForTimeout(2000);
		
		//verify the booking is present in the bookings page
		Locator Bookingcard = pg.locator("#booking-card");
		Locator targetBookingcard = Bookingcard.filter(new Locator.FilterOptions().setHasText(ref));
		assertThat(targetBookingcard).isVisible();
		
		
		//seats available after booking
		pg.locator("#nav-events").click();
		pg.waitForTimeout(2000);
		Locator eventcards1 = pg.getByTestId("event-card");
		Locator targetcard1 = eventcards.filter(new Locator.FilterOptions().setHasText("Srideepu Event"));
		assertThat(targetcard1).isVisible();
		String seatnum1 = targetcard.getByText("seats").innerText();
		System.out.println("Seats available: " + seatnum1);
		int seatafter = Integer.parseInt(seatnum1.split(" ")[0]);
		Assert.assertTrue(seatafter < seatbefore);		
	}
	@AfterMethod
	public void teardown() {
		context.tracing().stop(new Tracing.StopOptions()
				  .setPath(Paths.get("trace.zip")));
		pw.close();
		
	}
	@Test
	public void firefox() {
		Playwright pw = Playwright.create();
		//Browser browser = pw.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Default is headless mode
		Browser browser = pw.firefox().launch();
		Page pg = browser.newPage();
		pg.navigate("https://www.google.com/");
		System.out.println(pg.title());
		System.out.println("Hello World firefox");
		assertThat(pg).hasTitle("Google");
	}
	@Test
	public void webkit() {

		Playwright pw = Playwright.create();
		//Browser browser = pw.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)); // Default is headless mode
		Browser browser = pw.webkit().launch();
		Page pg = browser.newPage();
		pg.navigate("https://www.google.com/");
		System.out.println(pg.title());
		System.out.println("Hello World Webkit");
		assertThat(pg).hasTitle("Google");

	}
}
