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
public class LocatorDemoTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testLocateElements() {
        // Navigate to SauceDemo
        driver.get("https://www.saucedemo.com/");

        // 1️⃣ Locate by ID
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        username.sendKeys("standard_user");

        // 2️⃣ Locate by Name
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("secret_sauce");

        // 3️⃣ Locate by CSS Selector
        WebElement loginBtn = driver.findElement(By.cssSelector("input.submit-button"));
        loginBtn.click();

        // 4️⃣ Locate by XPath
        WebElement firstProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='inventory_item_name']")));
        String productName = firstProduct.getText();

        System.out.println("✅ First Product: " + productName);
        Assert.assertTrue(productName != null && !productName.isEmpty(), "Product name should not be empty");

        // 5️⃣ Locate by Class Name
        WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
        Assert.assertTrue(cartIcon.isDisplayed(), "Cart icon should be visible");

        // 6️⃣ Locate by Tag Name
        WebElement header = driver.findElement(By.tagName("div"));
        System.out.println("TagName example text: " + header.getText());

        // 7️⃣ Locate by Link Text (navigate to different site)
        driver.get("https://example.com");
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("More information...")));
        Assert.assertTrue(link.isDisplayed(), "Link should be visible");
        System.out.println("Link Text: " + link.getText());

        // 8️⃣ Locate by Partial Link Text
        WebElement partial = driver.findElement(By.partialLinkText("More"));
        System.out.println("Partial Link Text: " + partial.getText());
        Assert.assertTrue(partial.isDisplayed(), "Partial link should be visible");

        System.out.println("\n🎯 All locators worked successfully!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
