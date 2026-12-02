package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class Dashboardpage {

	Page pg;
	public Dashboardpage(Page pg) {
		this.pg = pg;
	}
	public void verifydashboard() {
		assertThat(pg.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
		pg.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
		pg.waitForTimeout(5000);
	}
}
