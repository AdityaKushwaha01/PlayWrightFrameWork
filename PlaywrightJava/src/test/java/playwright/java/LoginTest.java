package playwright.java;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LoginTest {
	@Test
	public void login() {
		Browser browser = null;
		Page page = null;
		try {
			Playwright pw=Playwright.create();
			BrowserType browType=pw.webkit();
			browser= browType.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			page=browser.newPage();

			page.navigate("https://www.saucedemo.com/");

			String title=page.title();
			System.out.println(title);

			PlaywrightAssertions.assertThat(page).hasTitle("Swag Labs");
			page.locator("#user-name").fill("standard_user");
			page.locator("#password").fill("secret_sauce");
			page.locator("#login-button").click();


	//		PlaywrightAssertions.assertThat(page.getByText("Products")).containsText("Products");
			AssertJUnit.assertEquals(page.getByText("Products").textContent(), "Products");
		}
		finally {
			page.close();
			browser.close();
		}
	}

}
