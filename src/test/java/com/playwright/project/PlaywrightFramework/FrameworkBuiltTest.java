package com.playwright.project.PlaywrightFramework;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import pages.Admineventpage;
import pages.Bookingpage;
import pages.Dashboardpage;
import pages.Eventpage;
import pages.Loginpage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;

public class FrameworkBuiltTest extends BaseTest {

	String eventtitle = "POM Event";
	
	@Test(description = "This test is to verify the title of the page and login functionality")
	public void chrome() {
		Loginpage lp = new Loginpage(pg,url);
		Dashboardpage dp =   lp.logineventhub();
		dp.verifydashboard();
		Admineventpage adminpage = new Admineventpage(pg);
		adminpage.gotoevent();
		adminpage.createevent(eventtitle, "This is a test event created by Srideepu POM", "Concert", "Bangalore", "MG Road", "2026-12-03T00:33", "1000", "100");
		Eventpage ep = new Eventpage(pg);
		ep.goToEventPage();
		Locator targetcard = ep.findevent(eventtitle);
		int seatbefore = ep.getseats(targetcard);	
		Bookingpage bp = ep.gotobooking(targetcard);
		bp.viewbooking("SriramDeepak","sriraminba03@gmail.com","8792583669");
		ep.goToEventPage();
		Locator targetcard1 = ep.findevent(eventtitle);
		int seatafter = ep.getseats(targetcard1);
		Assert.assertTrue(seatafter < seatbefore);
	}
	@AfterMethod
	public void teardown() {
		context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("trace.zip")));
		pw.close();

	}
	@Test
	public void firefox() {
		Playwright pw = Playwright.create();
		// Browser browser = pw.firefox().launch(new
		// BrowserType.LaunchOptions().setHeadless(false)); // Default is headless mode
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
		// Browser browser = pw.webkit().launch(new
		// BrowserType.LaunchOptions().setHeadless(false)); // Default is headless mode
		Browser browser = pw.webkit().launch();
		Page pg = browser.newPage();
		pg.navigate("https://www.google.com/");
		System.out.println(pg.title());
		System.out.println("Hello World Webkit");
		assertThat(pg).hasTitle("Google");

	}
}
