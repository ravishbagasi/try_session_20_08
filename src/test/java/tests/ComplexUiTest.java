package tests;

import base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComplexUiPage;

import java.nio.file.Paths;

public class ComplexUiTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(ComplexUiTest.class);

   @Test(priority = 1, description = "Verify iframe handling")
   public void verifyFrameHandling() throws InterruptedException {

       ComplexUiPage page = new ComplexUiPage(getDriver());

       String frameText = page.readFrameText();

       Assert.assertTrue(
               frameText.contains("Frame content") || frameText.contains("loaded"),
               "Frame content was not loaded correctly");

       logger.info("Frame text verified : {}", frameText);
   }

   @Test(priority = 2, description = "Verify multiple window handling")
   public void verifyWindowHandling() throws InterruptedException {

       ComplexUiPage page = new ComplexUiPage(getDriver());

       String windowText = page.openNewTabAndGetText();

       Assert.assertTrue(
               windowText.contains("New window"),
               "New window content was not loaded");

       logger.info("Window text verified : {}", windowText);
   }

   @Test(priority = 3, description = "Verify alert handling")
   public void verifyAlertHandling() throws InterruptedException {

       ComplexUiPage page = new ComplexUiPage(getDriver());

       String alertText = page.handleAlert();

       Assert.assertEquals(
               alertText,
               "You clicked a button",
               "Alert text mismatch");

       logger.info("Alert verified : {}", alertText);
   }

   @Test(priority = 4, description = "Verify dropdown selection")
   public void verifyDropdownSelection() throws InterruptedException {

       ComplexUiPage page = new ComplexUiPage(getDriver());

       page.selectDropdownValue("Red");

       logger.info("Dropdown value selected successfully");
   }

   @Test(priority = 5, description = "Verify file upload")
   public void verifyFileUpload() throws InterruptedException {

       ComplexUiPage page = new ComplexUiPage(getDriver());

       String uploadPath = Paths.get(
               "src",
               "test",
               "resources",
               "upload-sample.txt")
               .toAbsolutePath()
               .toString();

       String uploadResult = page.uploadFile(uploadPath);

       Assert.assertTrue(
               uploadResult.contains("upload-sample.txt"),
               "File upload failed");

       logger.info("File uploaded : {}", uploadResult);
   }

    @Test(priority = 6, description = "Verify Actions class - Double Click")
    public void verifyDoubleClick() throws InterruptedException {

        ComplexUiPage page = new ComplexUiPage(getDriver());

        String result = page.actionsClassDemo();

        Assert.assertTrue(
                result.contains("double click"),
                "Double click was unsuccessful");

        logger.info("Double click verified : {}", result);
    }
}