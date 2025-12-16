package com.thetestingacedemy.interview.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("input.submit-button");
    private By firstProduct = By.xpath("//div[@class='inventory_item_name']");
    private By cartIcon = By.className("shopping_cart_link");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Page Actions
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getFirstProductName() {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
        return product.getText();
    }

    public boolean isCartIconVisible() {
        return driver.findElement(cartIcon).isDisplayed();
    }
}
