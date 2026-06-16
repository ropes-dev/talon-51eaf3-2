package com.finsight;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class TransactionFormTest {

    private static WebDriver driver;

    @BeforeAll
    static void setUpDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        // Implicit wait is disabled — use explicit waits in your tests.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @AfterAll
    static void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @BeforeEach
    void loadForm() {
        driver.get(formUrl());
    }

    // -----------------------------------------------------------------------
    // Helper
    // -----------------------------------------------------------------------

    private static String formUrl() {
        URL resource = TransactionFormTest.class.getClassLoader()
                .getResource("transaction-form.html");
        if (resource == null) {
            throw new IllegalStateException("transaction-form.html not found on classpath");
        }
        return resource.toExternalForm();
    }

    // -----------------------------------------------------------------------
    // APPROVED (provided as example)
    // -----------------------------------------------------------------------

    @Test
    void testApprovedTransaction() {
        WebElement amount    = driver.findElement(By.id("amount"));
        WebElement accountId = driver.findElement(By.id("accountId"));
        WebElement submit    = driver.findElement(By.id("submitBtn"));

        amount.sendKeys("10000.00");
        accountId.sendKeys("ACC-007");
        submit.click();

        WebElement result = driver.findElement(By.id("result"));
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.textToBePresentInElement(result, "APPROVED"));

        assertEquals("APPROVED", result.getText());
    }

    // -----------------------------------------------------------------------
    // DECLINED
    // -----------------------------------------------------------------------

    @Test
    void testDeclinedTransaction() {
        // TODO: Enter amount "0.00" and account "ACC-007", click submit, wait for the
        //       result element to contain text, then assert it equals "DECLINED"
        fail("Not yet implemented");
    }

    // -----------------------------------------------------------------------
    // FLAGGED
    // -----------------------------------------------------------------------

    @Test
    void testFlaggedTransaction() {
        // TODO: Enter amount "25000.00" and account "ACC-007", click submit, wait for
        //       the result element to contain text, then assert it equals "FLAGGED"
        fail("Not yet implemented");
    }

    // -----------------------------------------------------------------------
    // Blank account ID
    // -----------------------------------------------------------------------

    @Test
    void testBlankAccountId() {
        // TODO: Enter amount "500.00" and leave the account ID blank, click submit,
        //       wait for the result element to contain text, then assert it equals "DECLINED"
        fail("Not yet implemented");
    }
}
