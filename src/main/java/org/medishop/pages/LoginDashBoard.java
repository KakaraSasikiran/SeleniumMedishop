package org.medishop.pages;

import java.util.List;

import org.medishop.common.Common;
import org.medishop.interfaces.CommonInterfaces;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginDashBoard extends Common implements CommonInterfaces {

	public LoginDashBoard(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "nav#primary_navigation a")
	private List<WebElement> nav;

	@Override
	public void click_specific_navbar(String navString) {
		// TODO Auto-generated method stub
		nav.stream().filter(p -> p.getText().contains(navString)).findFirst().ifPresent(WebElement::click);

	}

}
