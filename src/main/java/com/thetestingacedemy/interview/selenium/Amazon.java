package com.thetestingacedemy.interview.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Amazon {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in");

        // Search Box - CSS
        WebElement search = driver.findElement(By.cssSelector("#twotabsearchtextbox"));
        search.sendKeys("Laptop");

        // Auto Suggest - XPath
        List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='s-suggestion']"));
        suggestions.get(2).click();

        // Product Selection
        WebElement product = driver.findElement(By.xpath("(//span[contains(@class,'a-size-medium')])[1]"));
        System.out.println(product.getText());
    }
}