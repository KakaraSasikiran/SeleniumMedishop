package org.base.medishop;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.medishop.pages.Login;
import org.medishop.pages.MedishopFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MedishopBase {

	protected Properties properties;
	public WebDriver driver;
	protected FileInputStream fileInputStream;
//	protected Login login;
	protected MedishopFactory medishopFactory;
	public Properties getPropertyFilesData(String propertyFileName) {
		properties = new Properties();
		try {
			fileInputStream = new FileInputStream(
					System.getProperty("user.dir") + "//src//resources//java//" + propertyFileName + ".properties");
			try {
				properties.load(fileInputStream);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return properties;
	}

	public WebDriver optBrowser(String fileName) {
		if (getPropertyFilesData(fileName).getProperty("browser").toLowerCase().equals("chrome")) {
			/*
			 * This code imported because to avoid Control Policy Errors Normally not needed
			 */
			System.setProperty("webdriver.chrome.driver",
					System.getProperty("user.dir") + "//src//resources//java//chromedriver.exe");
			driver = new ChromeDriver();
		} else if (getPropertyFilesData(fileName).getProperty("browser").toLowerCase().equals("firefox")) {
			System.setProperty("webdriver.gecko.driver",
					System.getProperty("user.dir") + "//src//resources//java//geckodriver.exe");
			driver = new FirefoxDriver();
		} else if (getPropertyFilesData(fileName).getProperty("browser").toLowerCase().equals("edge")) {
			System.setProperty("webdriver.edge.driver",
					System.getProperty("user.dir") + "//src//resources//java//msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			System.err.println("Please Check Properly!");
		}
		driver.get(getPropertyFilesData(fileName).getProperty("url"));
		commonDrivers(driver);
		return driver;
	}
	public WebDriver commonDrivers(WebDriver driver) {
//		login = new Login(driver);
		medishopFactory = new MedishopFactory(driver);
		return  driver;
	}

	@Test
	public void testName() throws Exception {
		System.out.println(getPropertyFilesData("one").getProperty("url"));
		System.out.println(getPropertyFilesData("One").getProperty("browser"));
		optBrowser("One");
	}
}
