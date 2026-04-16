package pages;

import org.apache.logging.log4j.Logger;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import utils.LoggerUtil;

public class LoginPage {
	private Page page;
	private static final Logger log = LoggerUtil.getLogger(LoginPage.class);

	// ======Locator=============
	private Locator txtUserName;
	private Locator txtPassWord;
	private Locator btnSubmit;
	private Locator lblError;

	// ===Constructor====

	public LoginPage(Page page) {
		this.page = page;
		this.txtUserName = page.locator("#username");
		this.txtPassWord = page.locator("#password");
		this.btnSubmit = page.locator("#submit");
		this.lblError = page.locator("#error");
		System.out.println("page in login " + page);
	}

	// ===Actions====
	public void enterUserName(String userName) {
		log.info("Enter user name" + userName);
		txtUserName.fill(userName);
	}

	public void enterPassword(String password) {
		log.info("Enter password" + password);
		txtPassWord.fill(password);
	}

	public void clickLogin() {
		log.info("Click on login btn");
		btnSubmit.click();
	}

	public void login(String userName, String password) {
		log.info("Perform login");
		enterUserName(userName);
		enterPassword(password);
		clickLogin();
	}

	// ===Verify====

	public boolean isErrorDisplayed() {
		log.info("Check error message");
		return lblError.isVisible();
	}

	public String getErrorMessage() {
		return lblError.textContent();
	}

}
