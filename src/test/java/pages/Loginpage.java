package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class Loginpage {
	
	Page pg;
	String url;
	private static final String email = "Email";
	private static final String Password = "•••••";
	
	
	public Loginpage(Page pg, String url) {
		this.pg = pg;
		this.url = url;
	}
	
	

	public Dashboardpage logineventhub() {
		pg.navigate(url);
		assertThat(pg).hasTitle("EventHub — Discover & Book Events");
		pg.getByLabel(email).fill("srideepu131@gmail.com");
		// pg.getByLabel("Password").fill("Sriram@123");
		pg.getByPlaceholder(Password).fill("Sriram@123");
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
		Dashboardpage dp = new Dashboardpage(pg);
		return dp;
	}
	
}
