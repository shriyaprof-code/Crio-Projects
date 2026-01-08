package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrappers;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */


    @Test
    public void testCase01() throws InterruptedException {
        try {
            // STEP 1: Open the Google Form
            wrappers.openForm();

            // Wait 15 seconds for you to manually clear captcha if needed
            System.out.println("Waiting 15 seconds... Please clear captcha if it appears!");
            Thread.sleep(15000);

            // STEP 2: Fill in the first text box with "Crio Learner"
            wrappers.fillFirstTextField("Crio Learner");

            // STEP 3: Fill in the reason with current time
            long currentTime = wrappers.getCurrentEpochTime();
            String reason = "I want to be the best QA Engineer! " + currentTime;
            wrappers.fillReasonTextField(reason);

            // STEP 4: Select experience
            wrappers.selectRadioButton("6 - 10");

            // STEP 5: Select Java, Selenium, and TestNG checkboxes
            wrappers.selectCheckbox("Java");
            wrappers.selectCheckbox("Selenium");
            wrappers.selectCheckbox("TestNG");

            // STEP 6: Select from dropdown
            wrappers.selectDropdownOption("Ms");

            // STEP 7: Fill date (7 days before today)
            String dateSevenDaysAgo = wrappers.calculateDateMinusDays(7);
            wrappers.fillDateField(dateSevenDaysAgo);

            // STEP 8: Fill time with hour, minute, and AM/PM
            wrappers.fillTimeField("07", "30", "AM");

            // STEP 9: Click Submit button
            wrappers.clickSubmitButton();

            // STEP 10: Print the success message
            String message = wrappers.getSuccessMessage();
            System.out.println("Form submitted successfully!");
            System.out.println("Success Message: " + message);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);
        
        // Initialize Wrappers object
        wrappers = new Wrappers();
        wrappers.driver = driver;

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}