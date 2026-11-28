package org.medishop.pages;

import org.medishop.common.Common;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginDashBoard extends Common {

	public LoginDashBoard(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
}
