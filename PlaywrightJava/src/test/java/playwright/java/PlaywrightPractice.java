package playwright.java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightPractice {

	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> UiPractices());
        executor.submit(() -> UiPractices());
        executor.submit(() -> UiPractices());

        executor.shutdown();
	}
	@Test
	public static void UiPractices() {
		Playwright pw  = Playwright.create();
		
		Browser browser= pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		
		Page page = browser.newPage();
		page.navigate("https://testautomationpractice.blogspot.com/");
		page.getByText("PlaywrightPractice").first().click();
		System.out.println(page.title());
		browser.close();
	}

	
	
}
