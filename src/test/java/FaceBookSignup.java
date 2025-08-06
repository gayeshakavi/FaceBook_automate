import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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
        driver.findElement(By.linkText("Create new account")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Fill in user details
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname"))).sendKeys("onlyfortest");
        driver.findElement(By.name("lastname")).sendKeys("onlyfortest");
        driver.findElement(By.name("reg_email__")).sendKeys("onlyfortest1903@gmail.com");

        // Confirm email
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("reg_email_confirmation__")))
                .sendKeys("onlyfortest1903@gmail.com");

        // Enter password
        driver.findElement(By.name("reg_passwd__")).sendKeys("abcd@123");

        // Select date of birth
        driver.findElement(By.name("birthday_day")).sendKeys("20");
        driver.findElement(By.name("birthday_month")).sendKeys("Dec");
        driver.findElement(By.name("birthday_year")).sendKeys("1980");

        // Select gender (e.g., Female = value="1", Male = value="2", Custom = value="-1")
        driver.findElement(By.xpath("//input[@value='2']")).click(); // Select Male

        // Click "Sign Up" button
        driver.findElement(By.name("websubmit")).click();

        // Optional: wait and close
        Thread.sleep(3000);
        driver.quit();
    }
}
