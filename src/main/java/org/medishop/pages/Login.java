package org.medishop.pages;

import java.time.Duration;
import java.util.List;

import org.medishop.common.Common;
import org.medishop.interfaces.Register_your_clinic;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login extends Common implements Register_your_clinic {

	public Login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "input#email_id")
	private WebElement emailIDElement;
	@FindBy(css = "input#password_id")
	private WebElement passWebElement;
	@FindBy(css = "input#remember_me_checkbox")
	private WebElement checElement;
	@FindBy(css = "button#signin_button")
	private WebElement signElement;
	@FindBy(css = "button#fill_demo_button")
	private WebElement fill_the_form_Element;
	@FindBy(css = "button#forgot_password_button")
	private WebElement forgot_passwordElement;
	@FindBy(css = "input#reset_email_input")
	private WebElement reset_email_id_input;
	@FindBy(css = "div.dialog-foot button")
	private List<WebElement>buttonsElements;
	@FindBy(css = "a[data-testid='login_register_link']")
	private WebElement register_your_clinic;
	@FindBy(css = "input#signup_name_input")
	private WebElement fullNamElement;
	@FindBy(css = "input#email_id")
	private WebElement email_addressElement;
	@FindBy(css = "input#signup_mobile_input")
	private WebElement mobiElement;
	@FindBy(css = "select#signup_clinic_select")
	private WebElement practElement;
	@FindBy(css = "input#signup_password_input")
	private WebElement passwElement;
	@FindBy(css = "input#signup_confirm_password_input")
	private WebElement confirmpasswordElement;
	@FindBy(xpath = "//input[@id='signup_terms_checkbox']")
	private WebElement checkbox;
	@FindBy(css = "button#signup_button")
	private WebElement createAccountBtn;
	@FindBy(css = "a[data-testid='signup_signin_link']")
	private WebElement signInElement;
	
	public void perform_login(String email, String password) {
		emailIDElement.sendKeys(email);
		passWebElement.sendKeys(password);
		checElement.click();
		signElement.click();
	}

	public void fill_the_form_for_me() {
		fill_the_form_Element.click();
		checElement.click();
		signElement.click();
	}
	public void forgot_password(String email,String buttonTextValue) {
		forgot_passwordElement.click();
		reset_email_id_input.sendKeys(email);
		buttonsElements.stream().forEach((a)->{
			if (a.getText().contains(buttonTextValue)) {
				a.click();
			}
		});
	}
	public void click_register_clinic() {
		register_your_clinic.click();
	}
	public Select selectDropdown(String text) {
		Select select = new Select(practElement);
		select.selectByVisibleText(text);
		return select;
	}
	public JavascriptExecutor performAction(String text) {
		JavascriptExecutor ts = ((JavascriptExecutor)driver);
		ts.executeScript(text);
		return ts;
	}
	@Override
	public void register_your_clinic(String fullName, String email, String mobile, String PracticeType, String password,
			String confirmPassword) {
		click_register_clinic();
		// TODO Auto-generated method stub
		fullNamElement.sendKeys(fullName);
		email_addressElement.sendKeys(email);
		mobiElement.sendKeys(mobile);
		selectDropdown(PracticeType);
		passwElement.sendKeys(password);
		confirmpasswordElement.sendKeys(confirmPassword);
		performAction("document.getElementById('signup_terms_checkbox').click()");
		performAction("document.getElementById('signup_button').click()");
	}
}
