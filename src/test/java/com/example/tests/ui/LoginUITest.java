package com.example.tests.ui;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginUITest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver(); // Ensure ChromeDriver is in PATH
        driver.manage().window().maximize();
    }

    @Test
    public void testLoginPageTitle() {
        driver.get("https://chhayasengar.github.io/Shopping-Cart-Project/login/login.html");
        String title = driver.getTitle();
        // Assert.assertTrue(title.contains("Login"), "Title does not contain 'Login'");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            // driver.quit();
        }
    }
}

