package com.thetestingacedemy.interview.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
public class LocatorDemoTestWithPom {
    WebDriver driver;
    WebDriverWait wait;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLocateElementsUsingPOM() {
        // Use methods from LoginPage
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Assertions
        String productName = loginPage.getFirstProductName();
        Assert.assertTrue(productName != null && !productName.isEmpty(), "Product name should not be empty");

        boolean cartVisible = loginPage.isCartIconVisible();
        Assert.assertTrue(cartVisible, "Cart icon should be visible");

        // Navigate and test other locators
        driver.get("https://example.com");
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("More information...")));
        Assert.assertTrue(link.isDisplayed(), "Link should be visible");
        System.out.println("✅ Link Text: " + link.getText());

        WebElement partialLink = driver.findElement(By.partialLinkText("More"));
        Assert.assertTrue(partialLink.isDisplayed(), "Partial link should be visible");
        System.out.println("✅ Partial Link Text: " + partialLink.getText());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
