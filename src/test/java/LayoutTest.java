import az.yelo.locator.CommonElementsPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LayoutTest extends BaseTest {
    private CommonElementsPage common;

    @BeforeEach
    void login() throws InterruptedException {
        if (!BaseTest.driver.getCurrentUrl().contains("/login")) {
            System.out.println("Уже залогинен, переход к тесту");
            return;
        }
        BaseTest.loginInIb(BaseTest.driver, "Email");
        common = new CommonElementsPage(BaseTest.driver);

    }

    @Test
    void mainPageTest() throws InterruptedException {
        try {
            WebDriverWait wait1 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
            wait1.until(ExpectedConditions.visibilityOfElementLocated(common.getYeloIcon()));
            System.out.println("Yelo yazi gorundu");
        } catch (NoSuchElementException e) {
            System.out.println("Yelo yazi tapilmadi");
        }
        try {
            WebDriverWait wait2 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
            wait2.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixceButton()));
            System.out.println("'Tarixçə' tapildi");
        } catch (TimeoutException e) {
            System.out.println("Tarixçə' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 1️⃣ Ждём появления кнопки (не кликабельности!)
            WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//button[contains(@class,'MuiButtonBase-root')])[1]")
            ));

            // 2️⃣ Скроллим к кнопке (если невидима)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(500);

            // 3️⃣ Кликаем через JS (устойчивее для React/MUI)
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            // 4️⃣ Ждём появления элементов меню
            List<WebElement> items = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//li[contains(@class,'MuiMenuItem-root')] | //div[contains(@class,'MuiMenuItem-root')]")
            ));

            System.out.println("Elementler:");
            for (WebElement item : items) {
                System.out.println(" - " + item.getText());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
                WebDriverWait wait3 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait3.until(ExpectedConditions.visibilityOfElementLocated(common.getBildirishButton()));
                System.out.println("'Bildirish' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Bildirish' tapilmadi");
            }
        try {
            WebDriverWait wait3 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));

            // Ждём, пока кнопка станет кликабельной, и сохраняем её в переменную
            WebElement bildirishButton = wait3.until(
                    ExpectedConditions.elementToBeClickable(common.getBildirishButton())
            );

            System.out.println("'Bildirish' tapildi");

            // Кликаем по кнопке
            //bildirishButton.click();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bildirishButton);


            System.out.println("'Bildirish' button basildi");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bildirishButton);

        } catch (TimeoutException e) {
            System.out.println("'Bildirish' tapilmadi");
        }
            try {
                WebDriverWait wait4 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait4.until(ExpectedConditions.visibilityOfElementLocated(common.getAnaSehifeIcon()));
                System.out.println("'Ana sehifesi' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ana sehifesi' tapilmadi");
            }
            try {
                WebDriverWait wait5 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getHesablarKartlar()));
                System.out.println("'Hesablar və kartlar'  tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Hesablar və kartlar' tapilmadi");
            }
            try {
                WebDriverWait wait6 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait6.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeler()));
                System.out.println("'Köçürmə və ödənişlər' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Köçürmə və ödənişlər' tapilmadi");
            }
            try {
                WebDriverWait wait7 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait7.until(ExpectedConditions.visibilityOfElementLocated(common.getAnipay()));
                System.out.println("'AniPay' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'AniPay' tapilmadi");
            }
            try {
                WebDriverWait wait8 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait8.until(ExpectedConditions.visibilityOfElementLocated(common.getHop()));
                System.out.println("'HÖP' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'HÖP' tapilmadi");
            }
            try {
                WebDriverWait reysQabagi = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                reysQabagi.until(ExpectedConditions.visibilityOfElementLocated(common.getReysQabagi()));
                System.out.println("'Reys qabagi' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Reys Qabagi' tapilmadi");
            }
            try {
                WebDriverWait wait9 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait9.until(ExpectedConditions.visibilityOfElementLocated(common.getImzalanmaliEmeliyatlar()));
                System.out.println("'İmzalanmalı əməliyyatlar' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'İmzalanmalı əməliyyatlar' tapilmadi");
            }
            try {
                WebDriverWait wait10 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait10.until(ExpectedConditions.visibilityOfElementLocated(common.getSerencamlar()));
                System.out.println("'Sərəncamlar' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Sərəncamlar' tapilmadi");
            }
            try {
                WebDriverWait wait11 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait11.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonlar()));
                System.out.println("'Şablonlar' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablonlar' tapilmadi");
            }
            try {
                WebDriverWait wait12 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait12.until(ExpectedConditions.visibilityOfElementLocated(common.getEmekHaqqi()));
                System.out.println("'Əmək haqqı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Əmək haqqı' tapilmadi");
            }
            try {
                WebDriverWait wait13 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait13.until(ExpectedConditions.visibilityOfElementLocated(common.getQarantiyalar()));
                System.out.println("'Qarantiyalar'  tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Qarantiyalar' tapilmadi");
            }
            try {
                WebDriverWait wait14 = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
                wait14.until(ExpectedConditions.visibilityOfElementLocated(common.getTenzimlemeler()));
                System.out.println("'Tənzimləmələr' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Tənzimləmələr' tapilmadi");
            }
        }
    }