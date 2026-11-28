package org.test.medishop;

import org.base.medishop.MedishopBase;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class MediShopIndex extends MedishopBase {

	@BeforeSuite
	public void init() {
		optBrowser("One");
	}
	@Test
	public void testCaseOne() throws Exception {
//		login.perform_login("trainer@way2automation.com","way2automation");
//		login.fill_the_form_for_me();
//		login.forgot_password("Helo@gmail.com","Send reset link");
//		login.click_register_clinic();
//		login.register_your_clinic("ones","Ones@gmail.com","9999999999","General practice","Hellos@123456","Hellos@123456");
		
//		login.perform_login("Ones@gmail.com","Hellos@123456");
	}
}
