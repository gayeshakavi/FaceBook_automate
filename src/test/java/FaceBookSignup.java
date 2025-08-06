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
        driver.findElement(By.linkText("Create new account")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Fill basic info
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname"))).sendKeys("Gaye");
        driver.findElement(By.name("lastname")).sendKeys("Kavi");
        driver.findElement(By.name("reg_email__")).sendKeys("gaye1234@gmail.com");

        // Wait for confirmation field to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("reg_email_confirmation__")))
                .sendKeys("gaye1234@gmail.com");

        driver.findElement(By.name("reg_passwd__")).sendKeys("TestPassword123");

        // Date of birth
        driver.findElement(By.name("birthday_day")).sendKeys("10");
        driver.findElement(By.name("birthday_month")).sendKeys("Jan");
        driver.findElement(By.name("birthday_year")).sendKeys("2000");

        // Gender
        driver.findElement(By.xpath("//*[@id=\"u_0_d_y1\"]/span[1]/label")).click();

        // Submit form
        driver.findElement(By.name("Sign Up")).click();
    }

}
