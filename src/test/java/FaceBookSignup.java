import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FaceBookSignup {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");
        driver.findElement(By.linkText("Create new account")).click();

        try {
            Thread.sleep(3000);  // Wait for the signup modal to appear
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(By.name("firstname")).sendKeys("Kavindi");
        driver.findElement(By.name("lastname")).sendKeys("Tharuka");
        driver.findElement(By.name("reg_email__")).sendKeys("testemail1234@gmail.com");
        driver.findElement(By.name("reg_email_confirmation__")).sendKeys("testemail1234@gmail.com");

        // ✅ Corrected password field locator
        driver.findElement(By.name("reg_passwd__")).sendKeys("Test@1234");

        // Select birthday
        driver.findElement(By.name("birthday_day")).sendKeys("10");
        driver.findElement(By.name("birthday_month")).sendKeys("Jan");
        driver.findElement(By.name("birthday_year")).sendKeys("2001");

        // ✅ Corrected gender radio button (female)
        WebElement genderFemale = driver.findElement(By.xpath("//input[@name='sex' and @value='1']"));
        genderFemale.click();

        // ✅ Corrected Sign Up button locator
        WebElement signUpBtn = driver.findElement(By.name("websubmit"));
        signUpBtn.click();

        // Optional: wait before closing
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}
