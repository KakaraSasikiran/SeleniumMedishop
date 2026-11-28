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
		medishopFactory.getLogin().fill_the_form_for_me();
	}
}
