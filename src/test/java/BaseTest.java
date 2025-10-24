import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;

    @BeforeAll
    protected static void setDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.yelo.business/az/login");

    }
    protected static void loginInIb(WebDriver driver, String loginType) throws InterruptedException {
        if (loginType.equalsIgnoreCase("Email")) {
            WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(50));
            WebElement email = wait0.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='email']")));
            email.sendKeys("zahid.abdullayev@yelo.az");
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement passwordField = wait1.until(ExpectedConditions.visibilityOfElementLocated((By.name("password"))));
            passwordField.sendKeys("Bank1234" + Keys.ENTER);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Yoxlama kodunu təsdiqləyin']")));
            WebElement otpField1 = driver.findElement(By.xpath("//input[@aria-label='Please enter OTP character 1']"));
            otpField1.sendKeys("1");
            WebElement otpField2 = driver.findElement(By.xpath("//input[@aria-label='Please enter OTP character 2']"));
            otpField2.sendKeys("2");
            WebElement otpField3 = driver.findElement(By.xpath("//input[@aria-label='Please enter OTP character 3']"));
            otpField3.sendKeys("3");
            WebElement otpField4 = driver.findElement(By.xpath("//input[@aria-label='Please enter OTP character 4']"));
            otpField4.sendKeys("4");
            WebElement enterClick = driver.findElement(By.xpath("//button[contains(text(),'Davam et')]"));
            enterClick.click();
            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Şirkəti seçin']")));
            WebElement chooseCompany = driver.findElement(By.cssSelector("input[type='radio'][value='24']")); //GNI
 //           WebElement chooseCompany = driver.findElement(By.cssSelector("input[type='radio'][value='75706']"));//Kamil company
  //          WebElement chooseCompany = driver.findElement(By.cssSelector("input[type='radio'][value='2463']"));//Hellman company

            chooseCompany.click();
            WebElement enterClick2 = driver.findElement(By.xpath("//button[text()='Davam et']"));
            enterClick2.click();

        } else if (loginType.equalsIgnoreCase("Asan İmza")) {
            WebElement asanField = driver.findElement(By.xpath("//*[@id='asanConfirm']"));
            asanField.sendKeys("552019226");
            WebElement passwordField = driver.findElement(By.name("asan_imza_id"));
            passwordField.sendKeys("081186" + Keys.ENTER);
            Thread.sleep(5000); // или жди появления дашборда
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dashboard"))); // ← замени id на свой
        } else {
            throw new IllegalArgumentException("Неизвестный тип входа: " + loginType);
        }
    }

        @AfterAll
        protected static void teardown() {
            if (driver != null) {
                driver.quit();
            }
        }
    }
