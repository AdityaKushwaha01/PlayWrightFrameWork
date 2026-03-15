package playwright.java;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrokenLinksTestPW {
	@Test
	public void Errorlinks() throws Exception {
		Playwright pw = Playwright.create();
		Browser browser = pw.chromium().launch(new LaunchOptions().setHeadless(false));
	//	browser.newContext(new Browser.NewContextOptions().setViewportSize(1920,1080));
		
		Page page=browser.newPage();
		page.navigate("https://testautomationpractice.blogspot.com/");
		
		List<String> links=  (List<String>) page.locator("a").evaluateAll("elements =>elements.map(e =>e.href)");;
		
		for(String link:links) {
			URL url=new URL(link);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("HEAD");
			connection.connect();
			int statusCode= connection.getResponseCode();
			if(statusCode>=400) {
				System.out.println(link+"->"+statusCode);
			}
			else {
				System.out.println("Valid Link"+link);
			}
			
		}
		browser.close();
	}
}
