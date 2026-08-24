package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigManager;

public class FrameworkTrainingTest {

    @Test
    public void shouldReadPropertiesAndYamlConfig() {
        ConfigManager config = ConfigManager.getInstance();

        Assert.assertEquals(config.getProperty("browser"), "chrome");
        Assert.assertEquals(config.getProperty("baseUrl"), "https://practicetestautomation.com/practice-test-login/");
        Assert.assertEquals(config.getValue("timeout"), "8");
    }

    // Create a test case that validates the configuration values from the properties and YAML files. Use assertions to verify that the values are as expected.
@Test
    public void shouldValidateConfigurationValues() {
        ConfigManager config = ConfigManager.getInstance();

        // Validate properties file values
        Assert.assertEquals(config.getProperty("browser"), "chrome", "Browser property does not match expected value.");
        Assert.assertEquals(config.getProperty("baseUrl"), "https://practicetestautomation.com/practice-test-login/", "Base URL property does not match expected value.");
        Assert.assertEquals(config.getValue("timeout"), "8", "Timeout value does not match expected value.");

        // Validate YAML file values through ConfigManager's supported API
        Assert.assertEquals(config.getValue("browser"), "chrome", "Browser value from YAML does not match expected value.");
        Assert.assertEquals(config.getValue("baseUrl"), "https://practicetestautomation.com/practice-test-login/", "Base URL value from YAML does not match expected value.");
        Assert.assertEquals(config.getValue("timeout"), "8", "Timeout value from YAML does not match expected value.");
    }

}
