package com.playwright.project.PlaywrightFramework;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;


public class ThirdExercise {

	Playwright pw;
	Browser browser;
	Page pg;	
	BrowserContext context;
	@BeforeMethod(alwaysRun = true)
	public void setup() {
		pw = Playwright.create();
		browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //Default is headless mode
		pg = browser.newPage(); //newPage() is used to create a new page in the browser context. It is used to create a new tab in the incognito window
		pg.navigate("https://rahulshettyacademy.com/AutomationPractice/");
	}
	
	@Test(description = "This test is to verify show//hide, Alertbox dialog and mover functionality",groups = {"Smoke"})
	public void elements() {
		
		assertThat(pg.getByPlaceholder("Hide/Show Example")).isVisible();
		pg.locator("#hide-textbox").click();
		assertThat(pg.getByPlaceholder("Hide/Show Example")).isHidden();
		pg.onDialog(Dialog -> {
			System.out.println(Dialog.message());
			pg.waitForTimeout(2000);
			Dialog.accept();
		});
		
		pg.getByPlaceholder("Enter Your Name").fill("Srideepu");
		
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
		//pg.waitForTimeout(5000);
		pg.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).hover();
	}
	
	@Test(description = "This test is to verify frames functionality")
	public void frames() {
		
		FrameLocator frame = pg.frameLocator("#courses-iframe");
		frame.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
		pg.waitForTimeout(5000);
		String insidetext = frame.locator(".inner-box h1").textContent();
		System.out.println(insidetext);
	}
	
	@Test(description = "This test is to verify screenshot functionality",groups = {"Smoke"})
	
	public void screenshot() {
		
		//pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot.png")).setFullPage(true));
		pg.getByPlaceholder("Hide/Show Example").scrollIntoViewIfNeeded();
		pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshot.png"))); //page level screenshot
		Locator hs = pg.getByPlaceholder("Hide/Show Example");
		hs.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("hs.png"))); //locator level screenshot
		pg.locator("#hide-textbox").click();
		pg.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("posthide.png")));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@AfterMethod
	public void teardown() {
		
		pw.close();
	}
}
