package tests;

import base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExceptionHandlingTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(ExceptionHandlingTest.class);

    @Test
    public void demonstrateExceptionHandling() {
        try {
            getDriver().get("https://demoqa.com/automation-practice-form");
            getDriver().findElement(By.id("nonExistingElement")).click();
            Assert.fail("The element should not be found");
        } catch (NoSuchElementException e) {
            logger.warn("Handled expected exception: {}", e.getMessage());
            Assert.assertTrue(e.getMessage().contains("no such element"), "Exception was not handled as expected");
        }
    }

    
}
