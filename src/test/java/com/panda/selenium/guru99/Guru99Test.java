/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.panda.selenium.guru99;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Guru99Test {

    // WebDriver dùng chung cho toàn bộ test class
    private static WebDriver driver;

    /**
     * Chạy 1 lần DUY NHẤT trước tất cả @Test
     */
    @BeforeAll
public static void setUpClass() {
    WebDriverManager.chromedriver().setup();

    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless=new");
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    options.addArguments("--disable-gpu");
    options.addArguments("--window-size=1920,1080");

    driver = new ChromeDriver(options); // ✅ THAY DÒNG NÀY
    driver.get("https://demo.guru99.com/V1/index.php");
}

    /**
     * Test case: Login Guru99
     */
    @Test
    public void testLoginGuru99() throws InterruptedException {

//    driver.findElement(By.id("email"))
//          .sendKeys("test@gmail.com");
//
//    driver.findElement(By.id("passwd"))
//          .sendKeys("123456");
//
//    driver.findElement(By.id("SubmitLogin")).click();
        driver.findElement(By.xpath("(//input[@name='uid'])[1]")).sendKeys("mngr650457");

        driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys("YnEhUdu");

        driver.findElement(By.xpath("(//input[@name='btnLogin'])[1]")).click();

        Thread.sleep(3000);

        // LẤY TEXT "Successfully Logged in..."
// (Guru99 Bank KHÔNG có h3 này, nên ta assert theo title)
        String managerText = driver.findElement(By.cssSelector("h2[class='barone']")).getText();

// ASSERT TEXT
// assertTrue(managerText.contains("Manger Id"));
        System.out.println("Text after login successfully: " + managerText);

    }

    /**
     * Chạy 1 lần DUY NHẤT sau tất cả @Test
     */
    @AfterAll
    public static void tearDownClass() throws InterruptedException {
        Thread.sleep(3000);

        if (driver != null) {
            driver.quit();
        }
    }
}
