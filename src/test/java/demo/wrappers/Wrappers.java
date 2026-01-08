package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public ChromeDriver driver;
    public WebDriverWait wait;
    
    // WRAPPER 1: Open the form

    public void openForm() throws InterruptedException {
        String url = "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";
        driver.get(url);
        System.out.println("Form opened successfully!");
        Thread.sleep(3000); // Wait 3 seconds for page to load
    }

    // WRAPPER 2: Fill first text field
    public void fillFirstTextField(String text) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> textInputs = driver.findElements(By.tagName("input"));
            for (WebElement input : textInputs) {
                if (input.getAttribute("type").equals("text")) {
                    wait.until(ExpectedConditions.visibilityOf(input));
                    input.sendKeys(text);
                    System.out.println("Filled first text box with: " + text);
                    Thread.sleep(500);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error filling first text field: " + e.getMessage());
        }
    }

    // WRAPPER 3: Fill reason text field
    public void fillReasonTextField(String text) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> textareas = driver.findElements(By.tagName("textarea"));
            if (!textareas.isEmpty()) {
                wait.until(ExpectedConditions.visibilityOf(textareas.get(0)));
                textareas.get(0).sendKeys(text);
                System.out.println("Filled reason text box with: " + text);
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println("Error filling reason text field: " + e.getMessage());
        }
    }

    // WRAPPER 4: Get current epoch time
    public long getCurrentEpochTime() {
        long epochTime = Instant.now().getEpochSecond(); // Current time in seconds
        System.out.println("Current epoch time: " + epochTime);
        return epochTime;
    }

    // WRAPPER 5: Select radio button
    public void selectRadioButton(String optionText) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> labels = driver.findElements(By.cssSelector("label[class=\"docssharedWizToggleLabeledContainer ajBQVb\"]")); 
            for (WebElement label : labels) {
                if (label.getText().trim().equals(optionText)) {
                    wait.until(ExpectedConditions.elementToBeClickable(label));
                    label.click();
                    System.out.println("Selected option: " + optionText);
                    Thread.sleep(500);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error selecting radio button: " + e.getMessage());
        }
    }

    // WRAPPER 6: Select checkbox
    public void selectCheckbox(String checkboxText) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> labels = driver.findElements(By.tagName("label"));
            for (WebElement label : labels) {
                if (label.getText().trim().equals(checkboxText)) {
                    wait.until(ExpectedConditions.elementToBeClickable(label));
                    label.click();
                    System.out.println("Selected checkbox: " + checkboxText);
                    Thread.sleep(500);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error selecting checkbox: " + e.getMessage());
        }
    }

    // WRAPPER 7: Select dropdown option
    public void selectDropdownOption(String optionText) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            WebElement dropdownElement = driver.findElement(By.xpath("(//div[@role='presentation'])[4]"));
            wait.until(ExpectedConditions.elementToBeClickable(dropdownElement));
            dropdownElement.click();
            Thread.sleep(500);
            
            List<WebElement> optionsList = driver.findElements(By.xpath("//div[@role='option']"));
            
            System.out.println("Total dropdown options found: " + optionsList.size());
            
            for (int i = 0; i < optionsList.size(); i++) {
                WebElement option = optionsList.get(i);
                String currentOptionText = option.getText().trim();
                System.out.println("Option " + (i + 1) + ": " + currentOptionText);
                
                if (currentOptionText.equalsIgnoreCase(optionText)) {
                    wait.until(ExpectedConditions.elementToBeClickable(option));
                    option.click();
                    System.out.println("Successfully selected dropdown option: " + optionText);
                    Thread.sleep(500);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error selecting dropdown option: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // WRAPPER 8: Calculate date minus N days
    public String calculateDateMinusDays(int days) {
        LocalDate today = LocalDate.now();
        LocalDate pastDate = today.minusDays(days);

        // Format: MM/DD/YYYY (for Google Forms)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedDate = pastDate.format(formatter);

        System.out.println("Calculated date (7 days ago): " + formattedDate);
        return formattedDate;
    }

    // WRAPPER 9: Fill date field
    public void fillDateField(String date) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> dateInputs = driver.findElements(By.xpath("//input[@type='date']"));
            if (!dateInputs.isEmpty()) {
                wait.until(ExpectedConditions.visibilityOf(dateInputs.get(0)));
                dateInputs.get(0).sendKeys(date);
                System.out.println("Filled date field with: " + date);
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println("Error filling date field: " + e.getMessage());
        }
    }

    // WRAPPER 10: Fill time field with hours, minutes, and AM/PM selection
    public void fillTimeField(String hour, String minute, String amPm) throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            // Find and fill hour and minute inputs
            List<WebElement> inputs = driver.findElements(By.xpath("//input[@aria-label]"));
            for (WebElement input : inputs) {
                String label = input.getAttribute("aria-label").toLowerCase();
                if (label.contains("hour")) {
                    input.clear();
                    input.sendKeys(hour);
                    System.out.println("Hour: " + hour);
                } else if (label.contains("minute")) {
                    input.clear();
                    input.sendKeys(minute);
                    System.out.println("Minute: " + minute);
                }
            }
            
            // Find and select AM/PM
            List<WebElement> amPmButtons = driver.findElements(By.xpath("//div[@role='button' and (contains(text(), 'AM') or contains(text(), 'PM'))]"));
            for (WebElement button : amPmButtons) {
                button.click();
                Thread.sleep(300);
                
                List<WebElement> options = driver.findElements(By.xpath("//div[@role='option']"));
                for (WebElement option : options) {
                    if (option.getText().trim().equalsIgnoreCase(amPm)) {
                        option.click();
                        System.out.println("AM/PM: " + amPm);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error filling time: " + e.getMessage());
        }
    }

    // WRAPPER 11: Click submit button
    public void clickSubmitButton() throws InterruptedException {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> buttons = driver.findElements(By.xpath("//span[contains(text(),'Submit')]"));
            for (WebElement button : buttons) {
                if (button.getText().contains("Submit")) {
                    wait.until(ExpectedConditions.elementToBeClickable(button));
                    button.click();
                    System.out.println("Clicked Submit button");
                    Thread.sleep(3000);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error clicking submit button: " + e.getMessage());
        }
    }

    // WRAPPER 12: Get success message
    public String getSuccessMessage() throws InterruptedException {
        try {
            Thread.sleep(2000); // Wait for success message to appear

            List<WebElement> elements = driver.findElements(By.tagName("div"));
            for (WebElement element : elements) {
                String text = element.getText();
                if (text.contains("Your response") || text.contains("received")) {
                    System.out.println("Found success message!");
                    return text;
                }
            }
            return "Form submission completed!";
        } catch (Exception e) {
            System.out.println("Error getting success message: " + e.getMessage());
            return "Error retrieving message";
        }
    }
}
