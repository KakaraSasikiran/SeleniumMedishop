package org.test.medishop;

import java.time.Duration;

import org.base.medishop.MedishopBase;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class MediShopIndex extends MedishopBase {

	@BeforeSuite
	public void init() {
		optBrowser("One");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	}
	@Test
	public void testCaseOne() throws Exception {

		medishopFactory.getLogin().fill_the_form_for_me();
		medishopFactory.getLoginDashBoard().click_specific_navbar("Shop");
		
	}
}
