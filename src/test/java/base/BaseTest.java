package base;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.ConfigReader;
import utils.LoggerUtil;

public class BaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	private static final Logger log = LoggerUtil.getLogger(BaseTest.class);

	@BeforeMethod
	public void setUp() throws InterruptedException {
		log.info("Start test");
		playwright = Playwright.create();
		String browserName = ConfigReader.get("browser");
		if (browserName.equalsIgnoreCase("chromium")) {
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		}
		if (browserName.equalsIgnoreCase("firefox")) {
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		}
		page = browser.newPage();
		String url = ConfigReader.get("baseURL");
		System.out.println("URL"+ url);
		page.navigate(url);
		System.out.println(page.title());
		Thread.sleep(2000);

	}
	@AfterMethod
	public void tearDown() {
		browser.close();
		playwright.close();
	}
}
