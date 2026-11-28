package org.medishop.pages;

import java.time.Duration;
import java.util.List;

import org.medishop.common.Common;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Orders extends Common {

	public Orders(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "h3[class='product-name'] a")
	private List<WebElement> productCard;

	public void add_to_cart(String medicine_name) {
		WebElement ele = productCard.stream().filter(p -> p.getText().contains(medicine_name)).findFirst().get();
		wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
	}
}
