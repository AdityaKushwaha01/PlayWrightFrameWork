package playwright.java;

import com.microsoft.playwright.*;


public class FirstPlayWrightTest {

	public static void main(String[] args) {
		Playwright pw=Playwright.create();
		BrowserType browType=pw.chromium();
		Browser browser= browType.launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		
		page.navigate("https://www.google.com/?client=safari&channel=iphone_bm");
		String title = page.title();
		System.out.println("Title is "+ title);
		page.close();
		browser.close();
		pw.close();
		}

}
