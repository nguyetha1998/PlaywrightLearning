package tests;

import java.util.logging.LoggingMXBean;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.LoggerUtil;

public class LoginTest extends BaseTest{

	private static final Logger log = LoggerUtil.getLogger(LoginTest.class);
	@Test
	public void testLogin() {
		log.info("Start login test");
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("student", "Password1234");
		log.info("end test");
		log.error("Somthing wrong");
	}
}
