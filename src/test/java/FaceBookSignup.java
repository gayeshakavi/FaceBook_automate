import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class FaceBookSignup {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased timeout
    }

    @Test
    public void testFacebookSignup() throws InterruptedException {
        // Click "Create new account" with explicit wait
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Create new account"))).click();

        // Wait for signup form container to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@id,'reg_form_box')]")
        ));

        // Fill in user details
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")))
                .sendKeys("onlyfortest");
        driver.findElement(By.name("lastname")).sendKeys("onlyfortest");

        // Enter email and trigger validation with JavaScript blur
        WebElement emailField = driver.findElement(By.name("reg_email__"));
        emailField.sendKeys("onlyfortest1903@gmail.com");
        ((JavascriptExecutor) driver).executeScript("arguments[0].blur();", emailField);

        // Handle email confirmation field
        try {
            WebElement confirmField = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.name("reg_email_confirmation__")
            ));
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]",
                    confirmField, "onlyfortest1903@gmail.com");
        } catch (TimeoutException e) {
            System.out.println("Confirmation field not found, proceeding without it");
        }

        // Password field
        driver.findElement(By.name("reg_passwd__")).sendKeys("abcd@123");

        // Date of birth with explicit element waits
        WebElement day = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("birthday_day")
        ));
        new Select(day).selectByVisibleText("6");

        WebElement month = driver.findElement(By.name("birthday_month"));
        new Select(month).selectByVisibleText("Aug");

        WebElement year = driver.findElement(By.name("birthday_year"));
        new Select(year).selectByVisibleText("2000");

        // Gender selection using visible text
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Male')]")
        )).click();

        // Sign up button
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("websubmit")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

        Thread.sleep(5000); // For demo purposes only
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}