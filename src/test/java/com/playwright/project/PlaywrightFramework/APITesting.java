package com.playwright.project.PlaywrightFramework;

import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class APITesting {

	@Test(description = "This test is to verify the API response")
	public void apiTest() {
		
		HashMap<Object, Object> data = new HashMap();
		data.put("email", "srideepu131@gmail.com");
		data.put("password", "Sriram@123");
		
		Playwright pw = Playwright.create();
		APIRequestContext req =  pw.request().newContext();
		
		//Login
		APIResponse loginresp =  req.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login", RequestOptions.create().setData(data));
	 	Assert.assertTrue(loginresp.ok());
	 	//System.out.println(loginresp.status());
	 	//System.out.println(loginresp.text());
	 	String token = JsonPath.read(loginresp.text(),"$.token");
	 	//System.out.println(token);
	 	
	 	//Create Event
	 	HashMap<Object, Object> eventdata = new HashMap();
	 	eventdata.put("title", "Deepak Event");
	 	eventdata.put("description", "This is a test event created by Deepak through API");
	 	eventdata.put("category", "Conference");
	 	eventdata.put("venue", "Bangalore Palace");
	 	eventdata.put("city", "Bangalore");
	 	eventdata.put("eventDate", "2026-12-15T10:30:00.000Z");
	 	eventdata.put("price", "1500");
	 	eventdata.put("totalSeats", "100");
	 	APIResponse newevent = req.post("https://api.eventhub.rahulshettyacademy.com/api/events", RequestOptions.create().setHeader("Authorization", "Bearer "+token).setData(eventdata));
		Assert.assertTrue(newevent.ok(), "Event created");
		Integer id = JsonPath.read(newevent.text(),"$.data.id");
		System.out.println("Event ID: "+id);
	
		//Get Event
		APIResponse getevent = req.get("https://api.eventhub.rahulshettyacademy.com/api/events/"+id, RequestOptions.create().setHeader("Authorization", "Bearer "+token));
		Assert.assertTrue(getevent.ok(), "Event fetched");
		String title = JsonPath.read(getevent.text(),"$.data.title");
		System.out.println("Event Title: "+title);
		
		APIResponse getallevent = req.get("https://api.eventhub.rahulshettyacademy.com/api/events/", RequestOptions.create().setQueryParam("page", 1).setHeader("Authorization", "Bearer "+token));
		Assert.assertTrue(getallevent.ok(), "All events fetched");
		List<Integer> alleventtitle = JsonPath.read(getallevent.text(),"$.data[*].id");
		//System.out.println(getallevent.text());
		//alleventtitle.forEach(event -> System.out.println("Event ID: "+event));
		Assert.assertTrue(alleventtitle.contains(id));	
		
		//Delete Event
		APIResponse deleteevent = req.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+id, RequestOptions.create().setHeader("Authorization", "Bearer "+token));
		Assert.assertTrue(deleteevent.ok(), "Event deleted");
		System.out.println("Event deleted with ID: "+id);
		System.out.println(deleteevent.text());
		
		
	}
}
