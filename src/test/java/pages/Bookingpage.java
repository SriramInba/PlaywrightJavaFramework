package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class Bookingpage {

	Page pg;
	
	private static final String fname = "Full Name";
	private static final String mailid = "Email";
	private static final String number = "Phone Number";
	private static final String confmbook = "Confirm Booking";
	
	
	Bookingpage(Page pg)
	{
		this.pg = pg;
	}
	
	public String creatbooking(String fullname, String email, String num)
	{
		pg.getByLabel(fname).fill(fullname);
		pg.getByLabel(mailid).fill(email);
		pg.getByLabel(number).fill(num);
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(confmbook)).click();
		assertThat(pg.getByText("Booking Confirmed! 🎉")).isVisible();
		String ref = pg.locator(".booking-ref").innerText();
		return ref;
	}
	
	public void viewbooking(String fullname, String email, String num)
	{
		String ref = creatbooking(fullname, email, num);
		pg.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("View My Bookings")).click();
		pg.waitForTimeout(2000);
		Locator Bookingcard = pg.locator("#booking-card");
		Locator targetBookingcard = Bookingcard.filter(new Locator.FilterOptions().setHasText(ref));
		assertThat(targetBookingcard).isVisible();
		pg.locator("#nav-events").click();
		pg.waitForTimeout(2000);
	}
	
	
	
}
