package web.service;

import static org.junit.Assert.assertEquals;

import java.io.File;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginServiceTest {

    private static WebDriver driver;

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @BeforeClass
    public static void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterClass
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void loadLoginPage() {
        File file = new File("D:\\Program Files\\7.1P-resources (1)\\webservice1\\pages\\login.html");
        String url = "file:///" + file.getAbsolutePath().replace("\\", "/");
        driver.navigate().to(url);
        sleep(1);
    }

    private void performLogin(String username, String password, String dob) {
        WebElement ele = driver.findElement(By.id("username"));
        ele.clear();
        ele.sendKeys(username);

        ele = driver.findElement(By.id("passwd"));
        ele.clear();
        ele.sendKeys(password);

        WebElement dobField = driver.findElement(By.id("dob"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];", dobField, dob);

        ele = driver.findElement(By.cssSelector("[type=submit]"));
        ele.click();

        sleep(2);
    }

    @Test
    public void testLoginSuccess() {
        loadLoginPage();
        performLogin("ahsan", "ahsan_pass", "1995-01-01");
        assertEquals("success", driver.getTitle());
    }

    @Test
    public void testLoginFailWrongUsername() {
        loadLoginPage();
        performLogin("wronguser", "ahsan_pass", "1995-01-01");
        assertEquals("fail", driver.getTitle());
    }

    @Test
    public void testLoginFailWrongPassword() {
        loadLoginPage();
        performLogin("ahsan", "wrongpass", "1995-01-01");
        assertEquals("fail", driver.getTitle());
    }

    @Test
    public void testLoginFailWrongDob() {
        loadLoginPage();
        performLogin("ahsan", "ahsan_pass", "2000-10-10");
        assertEquals("fail", driver.getTitle());
    }

    @Test
    public void testLoginFailFutureDob() {
        loadLoginPage();
        performLogin("ahsan", "ahsan_pass", "2099-01-01");
        assertEquals("fail", driver.getTitle());
    }

    @Test
    public void testLoginFailEmptyUsername() {
        loadLoginPage();
        performLogin("", "ahsan_pass", "1995-01-01");
        assertEquals("fail", driver.getTitle());
    }
}