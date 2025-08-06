import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.util.List;

public class FacebookLoginCSV {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        String path = "src/test/resources/loginData.csv";
        List<String[]> data = CSVUtils.readCSV(path);

        Object[][] result = new Object[data.size()][2];
        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i)[0]; // email
            result[i][1] = data.get(i)[1]; // password
        }
        return result;
    }

    @Test(dataProvider = "loginData")
    public void testFacebookLogin(String email, String password) throws InterruptedException {
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("pass")).sendKeys(password);
        driver.findElement(By.name("login")).click();

        // You can add assertions here to verify login failed/success etc.
        Thread.sleep(2000); // just to see what happens
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
