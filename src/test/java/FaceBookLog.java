import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FaceBookLog {

    WebDriver driver;

    @BeforeMethod
    public void faceBookLog() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void testFacebookLogin() {
        driver.findElement(By.id("email")).sendKeys("gayesha@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("123456");
        driver.findElement(By.name("login")).click();


    }
}
