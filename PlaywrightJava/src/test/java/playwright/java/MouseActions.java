package playwright.java;


import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import junit.framework.Assert;

public class MouseActions {
	@Test
	public void CommonActions() {
		 Playwright pw = Playwright.create();
		 Browser browser = pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(2000));
		 Page page = browser.newPage();
		 
		 page.navigate("https://testautomationpractice.blogspot.com/");
		
		 //double click
		 page.getByText("Copy Text").dblclick();
		 Assert.assertEquals(page.locator("#field1").textContent(), page.locator("#field2").textContent());
		 
		 //mouse hover
		 page.getByText("Point Me").hover();
		 
		 //DragAndDrop
		 page.dragAndDrop("#draggable", "#droppable");
		 
		 //Scroll UPp/Down
		 page.locator("#comboBox").click();
		 page.mouse().move(0, 20);
		 page.mouse().wheel(0, 100);
		 
		 browser.close();
		 
	}
}
