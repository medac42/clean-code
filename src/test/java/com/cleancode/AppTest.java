package com.cleancode;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {
    private WebDriver driver;
    private static AppServer server;

    @BeforeAll
    public static void startServer() throws Exception {
        server = new AppServer();
        server.start();
    }

    @AfterAll
    public static void stopServer() {
        if (server != null) {
            server.stop();
        }
    }

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @Test
    public void testAddUserAndVerify() {
        driver.get("http://localhost:8080/");
        driver.findElement(By.id("name")).sendKeys("TestSeleniumUser");
        driver.findElement(By.id("type")).sendKeys("1");
        driver.findElement(By.id("submit")).click();

        WebElement backLink = driver.findElement(By.id("back"));
        assertTrue(backLink.isDisplayed());
        backLink.click();
        
        String bodyText = driver.findElement(By.tagName("body")).getText();
        assertTrue(bodyText.contains("TestSeleniumUser"));
        assertTrue(bodyText.contains("Discount: 0.5"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
