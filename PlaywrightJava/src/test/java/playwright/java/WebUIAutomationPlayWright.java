package playwright.java;

import org.testng.annotations.Test;
import org.apache.poi.sl.draw.geom.Path;
import org.testng.annotations.Test;
import java.nio.file.Paths;
import java.util.*;
import com.microsoft.playwright.*;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.BoundingBox;
import com.microsoft.playwright.options.SelectOption;

public class WebUIAutomationPlayWright {
	@Test
	public void PWValidations() {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().
						setHeadless(false).setSlowMo(1000));
		Page page=browser.newPage();
		page.navigate("https://testautomationpractice.blogspot.com/");

		//entering the values
		page.locator("#name").fill("Aditya");
		page.locator("#email").fill("Aditya@123.com");
		page.locator("#phone").fill("1234567890");
		page.locator("#textarea").fill("Blr");

		//radio buttons & Checkboxes
		page.locator("#male").click();
		page.locator("#tuesday").click();

		//Dropdowns
		List<String> options =
				page.locator("#country option").allTextContents();
		System.out.println(options);
		page.selectOption("#country", new SelectOption().setLabel("India"));
		page.selectOption("#colors", new SelectOption().setLabel("Green"));

		page.getByText("Dog").click();

		//Upload Files
		//page.setInputFiles("singleFileInput", Paths
		//	.get("PlaywrightJava/test-output/testng-failed.xml"));

		//	page.setInputFiles("multipleFilesInput", new Path[]{
		//	Paths.get("\\\\Users\\\\adityakushwaha\\\\eclipse-workspace\\\\TDDSeleniumJavaLearning\\\\test-output\\\\index.html"),
		//		Paths.get("\\\\Users\\\\adityakushwaha\\\\eclipse-workspace\\\\TDDSeleniumJavaLearning\\\\test-output\\\\index.html")});

		//static table all element
		//Locator table=page.locator("xpath=//table[@name='BookTable']");
		//System.out.println(table.textContent());

		//OR
		Locator rows = page.locator("//table[@name='BookTable']//tr");
		int rowCount = rows.count();
		for(int i = 0; i < rowCount; i++) {
			Locator cols = rows.nth(i).locator("td");
			int colCount = cols.count();
			for(int j = 0; j < colCount; j++) {
				String value = cols.nth(j).textContent();
				System.out.print(value + " ");
			}
			System.out.println();
		}
		
		//Dynamic Table
		String network= page.locator("//*[text()='Internet Explorer']/following-sibling::td[contains(text(),'Mbps')]").innerText();
		System.out.println(network);
		
		//Sliders
		Locator slider = page.locator("#slider-range");
		BoundingBox box = slider.boundingBox();
		page.mouse().move(box.x + box.width/2, box.y + box.height/2);
		page.mouse().down();
		page.mouse().move(box.x + box.width, box.y + box.height/2);
		page.mouse().up();
		
		//screenshot
		page.screenshot(new ScreenshotOptions().setPath(Paths.get("\\PlaywrightJava\\test-output\\ScreenSHots\\img.png")).setFullPage(true));
		
		page.close();
		browser.close();
	
	}
}
