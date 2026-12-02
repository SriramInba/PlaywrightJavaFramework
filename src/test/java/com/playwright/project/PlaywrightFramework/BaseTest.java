package com.playwright.project.PlaywrightFramework;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class BaseTest {

	Playwright pw;
	Browser browser;
	Page pg;
	BrowserContext context;
	String url;
	@BeforeMethod(alwaysRun = true)
	public void setup() throws IOException {

		Properties prop = new Properties();
		//FileInputStream fis = new FileInputStream("/src/test/java/resources/config.properties");
		FileInputStream fis1 = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/resources/config.properties");
		prop.load(fis1);		
		String browsername = (System.getProperty("browser")!=null && !System.getProperty("browser").isBlank()) ? System.getProperty("browser").trim() : prop.getProperty("browser");
		String envname = (System.getProperty("env")!=null && !System.getProperty("env").isBlank()) ? System.getProperty("env").trim() : prop.getProperty("qa");
		//String browsername = prop.getProperty("browser");

		if("firefox".equalsIgnoreCase(browsername)) {
			pw = Playwright.create();
			browser = pw.firefox().launch(new BrowserType.LaunchOptions());
		}
		else if("webkit".equalsIgnoreCase(browsername)) {
			pw = Playwright.create();
			browser = pw.webkit().launch(new BrowserType.LaunchOptions());
		}
		else {
			pw = Playwright.create();
			//browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(List.of("--start-maximized")));
			browser = pw.chromium().launch(new BrowserType.LaunchOptions());

		}

		//pw = Playwright.create();
		//browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //Default is headless mode
		//Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false)); //Channel is used to launch the browser installed in the system. Default is headless mode
		//Browser browser = pw.chromium().launch();
		context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null)); //BrowserContext is used to create a new browser context. It is used to create a new incognito window
		pg = context.newPage();
		pg.setDefaultTimeout(7000); //default timeout for all actions is 5 seconds. This will set the default timeout to 7 seconds for all actions.
		url = prop.getProperty(envname+".baseurl");
		if (url == null || url.isBlank()) {
			throw new IllegalStateException("Missing URL property for key: " + envname + ".baseurl");
		}
		url = url.trim();

		PlaywrightAssertions.setDefaultAssertionTimeout(7000); //default timeout for all assertions is 5 seconds. This will set the default timeout to 7 seconds for all assertions.
		
		
	}
	
	@AfterMethod
	public void teardown() {
			pw.close();
		
	}
}
