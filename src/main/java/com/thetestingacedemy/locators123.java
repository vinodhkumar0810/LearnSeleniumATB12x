package com.thetestingacedemy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.sql.PreparedStatement;

public class locators123 {
    public static void main(String[] args)
    {
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://www.amazon.in/");
        System.out.println(driver.getTitle());
        driver.manage().window().maximize();
        WebElement search =driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        search.sendKeys("vivo mobiles");
//        WebElement email= driver.findElement(By.xpath("//input[@id='ap_email_login']"));
//        email.sendKeys("vinodhkumar@gmail.com");
//        WebElement Con =driver.findElement(By.xpath("//input[@class='a-button-input']"));
//        Con.click();
//        WebElement pswd= driver.findElement(By.xpath("//input[@id='ap_password']"));
//        pswd.sendKeys("vino@123");
//        WebElement sign =driver.findElement(By.xpath("//input[@id='signInSubmit']"));
//        sign.click();
//        WebElement Error=driver.findElement(By.xpath("//div[@class='a-alert-content'][1]"));
//        Assert.assertEquals("Your password is incorrect", Error);
        driver.quit();


    }
}
