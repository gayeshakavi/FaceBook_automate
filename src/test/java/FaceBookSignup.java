import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FaceBookSignup {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void testFacebookSignup() throws InterruptedException {
        // Click "Create new account"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Create new account")));
        createBtn.click();

        // Wait until the first name field is visible (modal fully loaded)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));

        // Fill in user details
        driver.findElement(By.name("firstname")).sendKeys("onlyfortest");
        driver.findElement(By.name("lastname")).sendKeys("onlyfortest");
        driver.findElement(By.name("reg_email__")).sendKeys("onlyfortest1903@gmail.com");

        // Confirm email
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("reg_email_confirmation__")))
                .sendKeys("onlyfortest1903@gmail.com");

        // Wait for password field and enter password
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("reg_passwd__")))
                .sendKeys("abcd@123");

        // Select date of birth
        driver.findElement(By.name("birthday_day")).sendKeys("20");
        driver.findElement(By.name("birthday_month")).sendKeys("Dec");
        driver.findElement(By.name("birthday_year")).sendKeys("1980");

        // Wait for and select gender radio button
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='2']"))).click(); // Male

        // Wait for and click "Sign Up" button
        wait.until(ExpectedConditions.elementToBeClickable(By.name("websubmit"))).click();

        // Wait for few seconds and quit
        Thread.sleep(3000);
        driver.quit();
    }
}
