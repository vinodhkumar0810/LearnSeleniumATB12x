package com.thetestingacedemy.interview.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {
    public static void main(String[] args) {
        // Set path to your ChromeDriver if required (skip if already in PATH)
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver();

        // Navigate to sample page
        driver.get("https://www.saucedemo.com/");  // a simple demo site

        // 1️⃣ Locate by ID
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");

        // 2️⃣ Locate by Name
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("secret_sauce");

        // 3️⃣ Locate by Class Name
        WebElement loginBtn = driver.findElement(By.className("submit-button"));
        loginBtn.click();

        // 4️⃣ Locate by Tag Name
        WebElement logo = driver.findElement(By.tagName("div"));
        System.out.println("Tag Name Example: " + logo.getText());

        // 5️⃣ Locate by Link Text
        // (Only works for anchor tags <a>)
        // Example site with link:
        driver.get("https://example.com");
        WebElement link = driver.findElement(By.linkText("More information..."));
        System.out.println("Link Text: " + link.getText());

        // 6️⃣ Locate by Partial Link Text
        WebElement partialLink = driver.findElement(By.partialLinkText("More"));
        System.out.println("Partial Link Text: " + partialLink.getText());

        // 7️⃣ Locate by CSS Selector
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        WebElement cssLogin = driver.findElement(By.cssSelector("input[type='submit']"));
        cssLogin.click();

        // 8️⃣ Locate by XPath
        WebElement productTitle = driver.findElement(By.xpath("//div[@class='inventory_item_name']"));
        System.out.println("First Product: " + productTitle.getText());

        driver.quit();
    }
}
