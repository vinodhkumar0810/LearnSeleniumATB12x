package com.thetestingacedemy.interview.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LocatorsWithWaitsAndAssertions {
    public static void main(String[] args) {
        // Initialize Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Set up explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Navigate to SauceDemo (practice site)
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

            // 4️⃣ Locate by XPath — wait for product title to appear
            WebElement firstProduct = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='inventory_item_name']"))
            );
            String productName = firstProduct.getText();
            System.out.println("First Product: " + productName);

            // 5️⃣ Assertion example
            if (productName != null && !productName.isEmpty()) {
                System.out.println("✅ Login successful and products are visible!");
            } else {
                System.out.println("❌ Product list not loaded properly.");
            }

            // 6️⃣ Locate by Class Name
            WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
            cartIcon.click();

            // 7️⃣ Locate by Tag Name
            WebElement header = driver.findElement(By.tagName("div"));
            System.out.println("Page header or div found: " + header.getText());

            // 8️⃣ Locate by Link Text (on a different site)
            driver.get("https://example.com");
            WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("More information...")));
            System.out.println("Found link text: " + link.getText());

            // 9️⃣ Locate by Partial Link Text
            WebElement partial = driver.findElement(By.partialLinkText("More"));
            System.out.println("Found partial link text: " + partial.getText());

            System.out.println("\n✅ Test completed successfully!");

        } catch (Exception e) {
            System.out.println("⚠️ Test failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
