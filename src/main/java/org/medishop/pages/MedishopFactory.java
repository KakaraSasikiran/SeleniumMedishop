package org.medishop.pages;

import org.medishop.common.Common;
import org.openqa.selenium.WebDriver;

public class MedishopFactory extends Common {

	protected LoginDashBoard loginDashBoard;
	protected Login login;
	
	public MedishopFactory(WebDriver driver) {
		this.driver = driver;
		this.loginDashBoard = new LoginDashBoard(driver);
		this.login = new Login(driver);
	}
	
	public LoginDashBoard getLoginDashBoard() {
		return loginDashBoard;
	}
	public Login getLogin() {
		return login;
	}
	
}
