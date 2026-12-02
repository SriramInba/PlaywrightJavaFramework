package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class Admineventpage {

	Page pg;
	
	private static final String eventtitle = "#event-title-input";
	private static final String eventdescription = "#admin-event-form textarea";
	private static final String Category = "Category";
	private static final String City = "City";
	private static final String Venue = "Venue";
	private static final String EventDateTime = "Event Date & Time";
	private static final String Price = "Price ($)";
	private static final String Seats = "#total-seats";
	private static final String addEventButton = "#add-event-btn";
	private static final String eventcreated = "Event created!";
	
	public Admineventpage(Page pg) {
		// TODO Auto-generated constructor stub
		this.pg = pg;
	}
	public void gotoevent() {
		// TODO Auto-generated method stub
		pg.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
	}
	
	public void createevent(String title, String description, String category, String city, String venue, String dateTime, String price, String totalSeats) {
		pg.locator(eventtitle).fill(title); // css selector
		pg.locator(eventdescription).fill(description);
		pg.getByLabel(Category).selectOption(category);
		pg.getByLabel(City).fill(city);
		pg.getByLabel(Venue).fill(venue);
		pg.getByLabel(EventDateTime).fill(dateTime);
		pg.getByLabel(Price).fill(price);
		pg.locator(Seats).fill(totalSeats);
		pg.locator(addEventButton).click(new Locator.ClickOptions().setTimeout(10000)); //default timeout for all actions is 5 seconds. This will set the timeout to 10 seconds for this action.
		assertThat(pg.getByText(eventcreated)).isVisible();
		
		
	}
}
