package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Eventpage {

	Page pg;
	public Eventpage(Page pg) {
		// TODO Auto-generated constructor stub
		this.pg = pg;
	}
	
	public void goToEventPage() {
		pg.locator("#nav-events").click();
	}
	public Locator waitForEventCard() {
		Locator eventcards = pg.getByTestId("event-card");
		assertThat(eventcards.first()).isVisible();
		return eventcards;
	}
	public Locator findevent(String title)
	{
		Locator eventcards = waitForEventCard();
		Locator targetcard =  eventcards.filter(new Locator.FilterOptions().setHasText(title));
		assertThat(targetcard).isVisible();
		return targetcard;
	}
	public int getseats(Locator targetcard)
	{
		String seatnum = targetcard.getByText("seats").innerText();
		return Integer.parseInt(seatnum.split(" ")[0]);
	}
	public Bookingpage gotobooking(Locator targetcard)
	{
		targetcard.getByTestId("book-now-btn").click();
		return new Bookingpage(pg);
	}
}
