package playwright.java;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.microsoft.playwright.*;

public class BrowserCompatibilitytest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playwright pw = Playwright.create();
		
		Browser chromium= pw.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		Browser firefox= pw.firefox().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		Browser safari = pw.webkit().launch(new LaunchOptions().setHeadless(false).setSlowMo(1000));
		
		test(chromium);
		test(firefox);
		test(safari);
		
	}
	public static void test(Browser browser) {
		
		Page page = browser.newPage();
		
		page.navigate("https://www.programiz.com/java-programming/online-compiler/");
		System.out.println(page.title());
				
		browser.close();
		
	}

	

}
