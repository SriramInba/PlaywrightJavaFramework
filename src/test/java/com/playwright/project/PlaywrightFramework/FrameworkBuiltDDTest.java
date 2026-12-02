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
import utills.Jsonutil;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;

public class FrameworkBuiltDDTest extends BaseTest {

	//String eventtitle = "POM Event";
	
	@DataProvider(name = "eventbookingdata")
	public Object[][] eventbookingdata() throws IOException {
		//return Jsonutil.jsondata("\\src\\test\\java\\resources\\eventbooking.json");
		return Jsonutil.jsondata("/src/test/java/resources/eventbooking.json");
	}
	
	@Test(dataProvider = "eventbookingdata",description = "This test is to verify the event booking functionality",groups = {"Smoke"})
	public void chrome(HashMap<String, String> data) {
		Loginpage lp = new Loginpage(pg,url);
		Dashboardpage dp =   lp.logineventhub();
		dp.verifydashboard();
		Admineventpage adminpage = new Admineventpage(pg);
		//adminpage.gotoevent();
		adminpage.createevent(
				data.get("titlePrefix"), 
				data.get("description"),
				data.get("category"), 
				data.get("city"), 
				data.get("venue"), 
				data.get("dateTime"), 
				data.get("price"), 
				data.get("totalSeats"));
		Eventpage ep = new Eventpage(pg);
		ep.goToEventPage();
		Locator targetcard = ep.findevent(data.get("titlePrefix"));
		int seatbefore = ep.getseats(targetcard);	
		Bookingpage bp = ep.gotobooking(targetcard);
		bp.viewbooking(data.get("fullName"), data.get("email"), data.get("phone"));
		ep.goToEventPage();
		Locator targetcard1 = ep.findevent(data.get("titlePrefix"));
		int seatafter = ep.getseats(targetcard1);
		Assert.assertTrue(seatafter < seatbefore);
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
