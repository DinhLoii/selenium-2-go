/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.panda.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 *
 * @author LoiDinh
 */
public class Selenium2Go {

    public static void main(String[] args) throws InterruptedException {

        // Chạy 1 trong 2 hàm (bạn comment/uncomment để chọn)
        openNormalChrome();
        // openIncognitoChrome();

        // Nếu muốn chạy cả 2 lần lượt thì bỏ comment cả 2 dòng
    }

    //HÀM 1: Mở Chrome bình thường (không options).
    //Selenium Manager sẽ tự tìm/tải đúng chromedriver phù hợp với Chrome của bạn.
    //Nếu không gọi driver.quit() thì Chrome sẽ giữ lại (và chương trình vẫn chạy).
    public static void openNormalChrome() throws InterruptedException {
        
        // 1) Tạo ChromeOptions để cấu hình Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");

        // --- CÁC OPTION GIẢM PHÁT HIỆN AUTOMATION ---
        // Tắt thông báo "Chrome is being controlled by automated test software"
        options.setExperimentalOption("excludeSwitches",
                new String[]{"enable-automation"});

        // Tắt extension automation của Chrome
        options.setExperimentalOption("useAutomationExtension", false);

        // Thêm argument giảm dấu hiệu bot
        options.addArguments("--disable-blink-features=AutomationControlled");

        // (Tuỳ chọn) Mở full màn hình
        options.addArguments("--start-maximized");

        // 2) Khởi tạo ChromeDriver với options
        WebDriver driver = new ChromeDriver(options);

        // 3) Mở Google
        driver.get("https://www.google.com");

        // 4) Xoá thuộc tính navigator.webdriver (JS-level)
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
        );

        // 5) Tìm ô search
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Ronaldo");
        searchBox.submit();

        System.out.println("[NORMAL] Title = " + driver.getTitle());

        Thread.sleep(10000);

        driver.quit();
    }

//    public static void openNormalChrome() throws InterruptedException {
//        // 1) Tạo WebDriver điều khiển trình duyệt Chrome (chế độ bình thường)
//        WebDriver driver = new ChromeDriver();
//
//        // 2) Mở một trang web
//        driver.get("https://www.google.com");
//        
//        //Mở tối đa cửa sổ cho dễ nhìn
//        driver.manage().window().maximize();
//        
//        //Tìm kiếm field/đặc tính của 1 object
//        WebElement searchBox = driver.findElement(By.name("q"));
//        //Lấy được ô search dưới dạng object
//        searchBox.sendKeys("Neymar");
//        searchBox.submit();
//        
//        // 3) In tiêu đề trang ra console (để kiểm tra chạy OK)
//        System.out.println("[NORMAL] Title = " + driver.getTitle());
//
//        // 4) Giữ cửa sổ Chrome lại 5 giây để bạn nhìn
//        Thread.sleep(10000);
//
//        // 5) Đóng trình duyệt + giải phóng chromedriver (chuẩn khi code test)
//        driver.quit();
//    }
    //HÀM 2: Mở Chrome ở chế độ ẨN DANH (Incognito).
    //Ta phải dùng ChromeOptions để truyền "flag" cho Chrome khi khởi động.
    //Quan trọng: options phải đưa vào constructor new ChromeDriver(options).
    public static void openIncognitoChrome() throws InterruptedException {
        // 1) Tạo đối tượng options (các cấu hình khi mở Chrome)
        ChromeOptions options = new ChromeOptions();

        // 2) Thêm argument để mở ẩn danh
        // --incognito là "cờ" (flag) của Chrome
        options.addArguments("--incognito");

        // (Tuỳ chọn) Mở tối đa cửa sổ cho dễ nhìn
        //options.addArguments("--start-maximized");
        // 3) Tạo WebDriver với options => Chrome sẽ mở đúng chế độ Incognito
        WebDriver driver = new ChromeDriver(options);

        // 4) Mở trang web
        driver.get("https://www.google.com");

        // 5) In tiêu đề trang để kiểm tra
        System.out.println("[INCOGNITO] Title = " + driver.getTitle());

        // 6) Giữ lại 5 giây để bạn nhìn biểu tượng ẩn danh
        Thread.sleep(5000);

        // 7) Đóng trình duyệt (chuẩn)
        driver.quit();
    }
}
