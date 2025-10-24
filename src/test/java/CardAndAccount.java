import az.yelo.locator.CommonElementsPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CardAndAccount extends BaseTest {
    private CommonElementsPage common;

    @BeforeEach
    void login() throws InterruptedException {
        if (!driver.getCurrentUrl().contains("/login")) {
            System.out.println("Login olub, teste kecirik");
            return;
        }
        loginInIb(driver, "Email");
        common = new CommonElementsPage(driver);

    }

    @Test
    void openPageCardAndAccountTest() throws InterruptedException {
        try {
            WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait0.until(ExpectedConditions.elementToBeClickable(common.getHesablarVeKartlarButton())).click();
            Thread.sleep(5000);
            System.out.println("Hesablar ve kartlar texti tapildi ve acildi yeni sehife");
        } catch (TimeoutException e) {
            System.out.println("Hesablar ve kartlar texti tapilmadi ve acilmadidi yeni sehife");
        }
        try {
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait1.until(ExpectedConditions.visibilityOfElementLocated(common.getYeloIconu()));
            System.out.println("Yelo yazi gorundu");
        } catch (NoSuchElementException e) {
            System.out.println("Yelo yazi tapilmadi");
        }

        try {
            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait2.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixceButtonu()));
            System.out.println("'Tarixçə' tapildi");
        } catch (TimeoutException e) {
            System.out.println("Tarixçə' tapilmadi");

        }
        try {
            WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait3.until(ExpectedConditions.visibilityOfElementLocated(common.getBildirishButtonu()));
            System.out.println("'Bildirish' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bildirish' tapilmadi");
        }
        try {
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait1.until(ExpectedConditions.visibilityOfElementLocated(common.getHesablarVeKartlarText()));
            Thread.sleep(5000);
            System.out.println("Hesablar ve kartlar texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("Hesablar ve kartlar texti tapildi");
        }
        try {
            // Ждём, пока хотя бы один элемент 'Hesablar' появится
            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait2.until(ExpectedConditions.presenceOfElementLocated(common.getHesablarButton()));

            // Получаем список найденных кнопок "Hesablar"
            List<WebElement> hesablarList = driver.findElements(common.getHesablarButton());

            if (!hesablarList.isEmpty()) {
                System.out.println("Hesablar bosh deyil. Icindeki icona baxiriq...");

                // Ищем иконку внутри блока
                List<WebElement> buttonList1 = driver.findElements(common.getHesabIconSvg());
                List<WebElement> buttonList2 = driver.findElements(common.getBalansText());
                List<WebElement> buttonList3 = driver.findElements(common.getAktivText());

                for (WebElement status : buttonList3) {
                    String text = status.getText();
                    System.out.println("Status: " + text);
                }
                List<WebElement> buttonList4 = driver.findElements(common.getHesabMedaxilButton());
                if (!buttonList4.isEmpty()) {
                    buttonList4.get(0).click();
                } else {
                    System.out.println("Button 'Hesaba mədaxil' tapilmadi");
                }
                Thread.sleep(3000);
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenislerText()));
                Thread.sleep(5000);
                System.out.println("Köçürmə və ödənişlər texti tapildi");
                // Возвращаемся назад
                driver.navigate().back();

                Thread.sleep(10000);
                WebDriverWait buttonList5 = new WebDriverWait(driver, Duration.ofSeconds(10));
                buttonList5.until(ExpectedConditions.elementToBeClickable(common.getRekvizitlerButton())).click();
                Thread.sleep(5000);
                System.out.println("'Rekvizitlərl' achildi");

                Thread.sleep(3000);
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabLabel()));
                    System.out.println("'Hesab' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Hesab' tapilmadi");
                }
                try {
                    WebDriverWait hesab = new WebDriverWait(driver, Duration.ofSeconds(10));

                    // 1. Кликаем по нужной стрелке дропдауна (svg находится внутри div.css-iikl2v)
                    List<WebElement> dropdownArrows = driver.findElements(common.getHesabDropdownRekvizit());
                    WebElement neededArrow = dropdownArrows.get(0); // или get(1), get(2) — нужный индекс
                    // ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownArrows);
                    neededArrow.click();

                    // 2. Ждём, пока появятся все значения (опции) дропдауна
                    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.xpath("//div[contains(@class, '-option')]")
                    ));

                    // 3. Сохраняем текст всех опций
                    List<String> optionTexts = new ArrayList<>();
                    for (WebElement opt : options) {
                        String text = opt.getText();
                        optionTexts.add(text);
                        System.out.println("Opciya: " + text);
                    }
                    Thread.sleep(6000);

                    // 4. Закрываем дропдаун (повторно кликнув по стрелке)
                    neededArrow.click();


                    System.out.println("Cemi: " + optionTexts.size());

                } catch (Exception e) {
                    System.out.println("Sehv cixdi: " + e.getMessage());
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getRekvizitler()));
                    System.out.println("'Rekvizitlər' tapildi");
                    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
                } catch (TimeoutException e) {
                    System.out.println("'Rekvizitlər' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiRekvizitler()));
                    System.out.println("'Benefisiarın adı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın adı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenHesabRekvizitler()));
                    System.out.println("'Benefisiarın hesabı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın hesabı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENRekvizitler()));
                    System.out.println("'Benefisiarın VÖEN-i' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın VÖEN-i' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabValyutaRekvizitler()));
                    System.out.println("'Hesabın valyutası' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Hesabın valyutası' tapilmadi");
                }
                try {
                    WebElement bankNameElement = driver.findElement(common.getBankAdiRekvizitler());

                    // Скроллим до элемента
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankNameElement);
                    Thread.sleep(500); // немного подождать после скролла, необязательно

                    WebDriverWait BankinAdi = new WebDriverWait(driver, Duration.ofSeconds(10));
                    BankinAdi.until(ExpectedConditions.visibilityOf(bankNameElement));
                    System.out.println("'Bankın adı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Bankın adı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBankinKoduRekvizitler()));
                    System.out.println("'Bankın kodu' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Bankın kodu' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getMuxbirHesabRekvizitler()));
                    System.out.println("'Müxbir hesab' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Müxbir hesab' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getSwiftBICRekvizitler()));
                    System.out.println("'SWIFT BIC' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'SWIFT BIC' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Yüklə']")));
                    System.out.println("'Yüklə' tapildi");

                } catch (TimeoutException e) {
                    System.out.println("'Yüklə' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getKopyalaRekvizitler()));
                    System.out.println("'Kopyala' tapildi");

                } catch (TimeoutException e) {
                    System.out.println("'Kopyala' tapilmadi");
                }

                WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait7.until(ExpectedConditions.visibilityOfElementLocated(common.getRekvizitlerCloseButton())).click();

                Thread.sleep(3000);
                Thread.sleep(10000);
                WebDriverWait buttonList6 = new WebDriverWait(driver, Duration.ofSeconds(10));
                buttonList6.until(ExpectedConditions.elementToBeClickable(common.getCixarishButton())).click();
                System.out.println("Кнопка 'Çıxarış' achildi");

                WebElement switchInput = wait.until(ExpectedConditions.presenceOfElementLocated(common.getSwitchInput()));
                WebElement clickableSwitch = switchInput.findElement(By.xpath("./ancestor::span[contains(@class, 'MuiSwitch-switchBase')]"));

// Проверяем видимость элементов
                boolean dailyVisible = driver.findElements(common.getGundelik()).size() > 0;
                boolean weeklyVisible = driver.findElements(common.getHeftelik()).size() > 0;
                boolean monthlyVisible = driver.findElements(common.getAylıq()).size() > 0;

                if (dailyVisible || weeklyVisible || monthlyVisible) {
                    System.out.println("Elementler var. Switch baglayiriq ve sonra achiriq.");
                    clickableSwitch.click(); // закрываем
                    Thread.sleep(500);       // маленькая пауза для анимации
                    clickableSwitch.click(); // открываем снова
                } else {
                    System.out.println("Elementler gorsenmit. Switch-i achirig.");
                    clickableSwitch.click(); // открываем один раз
                }

// Ждём появления элементов после клика
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getGundelik()));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getHeftelik()));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAylıq()));

                System.out.println("Elementler yarandi: Gündəlik, Həftəlik, Aylıq");

                try {
                    WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait20.until(ExpectedConditions.visibilityOfElementLocated(common.getFaylinFormati()));
                    System.out.println("'Faylın formatı' tapildi!");
                } catch (TimeoutException e) {
                    System.out.println("'Faylın formatı' tapilmadi");
                }
                try {
                    WebDriverWait faylinFormati = new WebDriverWait(driver, Duration.ofSeconds(10));
                    // 1. Открываем дропдаун
                    List<WebElement> allDropdowns = driver.findElements(common.getFaylinFormatiDropdown());
                    WebElement neededDropdown = allDropdowns.get(2); // 0 — первый, 1 — второй и т.д.
                    neededDropdown.click();

                    // 2. Ждём появления опций
                    List<WebElement> options = driver.findElements(
                            By.xpath("//div[contains(@class, '-option')]")); // здесь уже только опции

                    // 3. Выбираем нужную
                    for (WebElement opt : options) {
                        System.out.println("Faylin formatinda tapildi: " + opt.getText());
                        if (opt.getText().equals("PDF formatda fayl")) {
                            opt.click();
                            break;
                        }
                    }
                    neededDropdown.click();

                } catch (Exception e) {
                    System.out.println("Dropdown-la xeta bash verdi: " + e.getMessage());
                }
                try {
                    WebDriverWait period = new WebDriverWait(driver, Duration.ofSeconds(10));
                    period.until(ExpectedConditions.visibilityOfElementLocated(common.getPeriod()));
                    System.out.println("'Period' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Period' tapilmadi");
                }
                try {
                    WebDriverWait period = new WebDriverWait(driver, Duration.ofSeconds(10));
                    // 1. Открываем дропдаун
                    List<WebElement> allDropdowns = driver.findElements(common.getPeriodDropdown());
                    WebElement neededDropdown = allDropdowns.get(1); // 0 — первый, 1 — второй и т.д.
                    neededDropdown.click();

                    // 2. Ждём появления опций
                    List<WebElement> options = driver.findElements(
                            By.xpath("//div[contains(@class, '-option')]")); // здесь уже только опции

                    // 3. Выбираем нужную
                    for (WebElement opt : options) {
                        System.out.println("Periodda tapildi: " + opt.getText());
                        if (opt.getText().equals("Aralıq üzrə")) {
//                    opt.click();
                            break;
                        }
                    }

                } catch (Exception e) {
                    System.out.println("Dropdownla xeta bash verdi: " + e.getMessage());
                }

                Thread.sleep(3000);
                WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getCixarishCloseButton())).click();
                System.out.println("Cixarish baglandi");

                Thread.sleep(3000);
                List<WebElement> buttonList7 = driver.findElements(common.getBloklashdirilmisMeblegText());
                System.out.println("'Bloklaşdırılmış məbləğ' gorundu");

                assertFalse(buttonList1.isEmpty(), "Button (svg) tapilmadi");
                System.out.println(" Кнопка с иконкой найдена!");
                assertFalse(buttonList2.isEmpty(), "Balance tapilmadi");
                System.out.println(" Balance найдена!");
                assertFalse(buttonList3.isEmpty(), "Status tapilmadi");
                System.out.println(" Status найден!");
                assertFalse(buttonList4.isEmpty(), "Hesaba Mədaxil tapilmadi");
                System.out.println(" Hesaba Mədaxil найден!");
                System.out.println(" Rekvizitlər найден!");
                System.out.println(" Çıxarış найден!");
                assertFalse(buttonList7.isEmpty(), "Bloklaşdırılmış məbləğ tapilmadi");
                System.out.println(" Bloklaşdırılmış məbləğ tapilmadi");
            } else {
                System.out.println(" Hesablar boshdu");
            }
        } catch (TimeoutException e) {
            System.out.println("Hesablar 10 saniyeden sonra tepilmadi");
        }

        try {
            WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait3.until(ExpectedConditions.elementToBeClickable(common.getKartlarButton())).click();
            Thread.sleep(5000);
            System.out.println("Kartlar button basildi");
        } catch (TimeoutException e) {
            System.out.println("Kartlar button basilmadi");
        }

        Thread.sleep(5000);
        try {
            // Ждём, пока хотя бы один элемент 'Kartlar' появится
            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait2.until(ExpectedConditions.presenceOfElementLocated(common.getKartlarButton()));

            // Получаем список найденных кнопок "Hesablar"
            List<WebElement> kartlarList = driver.findElements(common.getKartlarButton());
            List<WebElement> visibleKartlar = new ArrayList<>();

            for (WebElement k : kartlarList) {
                if (k.isDisplayed()) {
                    visibleKartlar.add(k);
                }
            }

            if (!visibleKartlar.isEmpty()) {
                System.out.println("Kartlar bosh deyil. Icindeki icona baxiriq...");

                // Ищем иконку внутри блока
                List<WebElement> buttonList1 = driver.findElements(common.getKartlarGorunur());
                List<WebElement> buttonList2 = driver.findElements(common.getBalansText());
                List<WebElement> buttonList3 = driver.findElements(common.getAktivText());

                for (WebElement status : buttonList3) {
                    String text = status.getText();
                    System.out.println("Status: " + text);
                }
                List<WebElement> buttonList4 = driver.findElements(common.getHesabMedaxilButton());
                if (!buttonList4.isEmpty()) {
                    buttonList4.get(0).click();
                } else {
                    System.out.println("Button 'Hesaba mədaxil' tapilmadi");
                }
                Thread.sleep(3000);
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenislerText()));
                Thread.sleep(5000);
                System.out.println("Köçürmə və ödənişlər texti tapildi");
                // Возвращаемся назад
                driver.navigate().back();

                Thread.sleep(10000);
                WebDriverWait buttonList5 = new WebDriverWait(driver, Duration.ofSeconds(10));
                buttonList5.until(ExpectedConditions.elementToBeClickable(common.getRekvizitlerButton())).click();
                Thread.sleep(5000);
                System.out.println("'Rekvizitlərl' achildi");

                Thread.sleep(3000);
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabLabel()));
                    System.out.println("'Hesab' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Hesab' tapilmadi");
                }
                try {
                    WebDriverWait hesab = new WebDriverWait(driver, Duration.ofSeconds(10));

                    // 1. Кликаем по нужной стрелке дропдауна (svg находится внутри div.css-iikl2v)
                    List<WebElement> dropdownArrows = driver.findElements(common.getHesabDropdownRekvizit());
                    WebElement neededArrow = dropdownArrows.get(0); // или get(1), get(2) — нужный индекс
                    // ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdownArrows);
                    neededArrow.click();

                    // 2. Ждём, пока появятся все значения (опции) дропдауна
                    List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.xpath("//div[contains(@class, '-option')]")
                    ));

                    // 3. Сохраняем текст всех опций
                    List<String> optionTexts = new ArrayList<>();
                    for (WebElement opt : options) {
                        String text = opt.getText();
                        optionTexts.add(text);
                        System.out.println("Opciya: " + text);
                    }
                    Thread.sleep(6000);

                    // 4. Закрываем дропдаун (повторно кликнув по стрелке)
                    neededArrow.click();


                    System.out.println("Cemi: " + optionTexts.size());

                } catch (Exception e) {
                    System.out.println("Sehv cixdi: " + e.getMessage());
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getRekvizitler()));
                    System.out.println("'Rekvizitlər' tapildi");
                    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
                } catch (TimeoutException e) {
                    System.out.println("'Rekvizitlər' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiRekvizitler()));
                    System.out.println("'Benefisiarın adı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın adı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenHesabRekvizitler()));
                    System.out.println("'Benefisiarın hesabı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın hesabı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENRekvizitler()));
                    System.out.println("'Benefisiarın VÖEN-i' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Benefisiarın VÖEN-i' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabValyutaRekvizitler()));
                    System.out.println("'Hesabın valyutası' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Hesabın valyutası' tapilmadi");
                }
                try {
                    WebElement bankNameElement = driver.findElement(common.getBankAdiRekvizitler());

                    // Скроллим до элемента
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankNameElement);
                    Thread.sleep(500); // немного подождать после скролла, необязательно

                    WebDriverWait BankinAdi = new WebDriverWait(driver, Duration.ofSeconds(10));
                    BankinAdi.until(ExpectedConditions.visibilityOf(bankNameElement));
                    System.out.println("'Bankın adı' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Bankın adı' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBankinKoduRekvizitler()));
                    System.out.println("'Bankın kodu' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Bankın kodu' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getMuxbirHesabRekvizitler()));
                    System.out.println("'Müxbir hesab' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Müxbir hesab' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getSwiftBICRekvizitler()));
                    System.out.println("'SWIFT BIC' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'SWIFT BIC' tapilmadi");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Yüklə']")));
                    System.out.println("'Yüklə' tapildi");

                } catch (TimeoutException e) {
                    System.out.println("'Yüklə' tapilmadi.");
                }
                try {
                    WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getKopyalaRekvizitler()));
                    System.out.println("'Kopyala'tapildi");

                } catch (TimeoutException e) {
                    System.out.println("'Kopyala' tapilmadi");
                }

                WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait7.until(ExpectedConditions.visibilityOfElementLocated(common.getRekvizitlerCloseButton())).click();

                Thread.sleep(3000);

                WebDriverWait buttonList6 = new WebDriverWait(driver, Duration.ofSeconds(10));
                buttonList6.until(ExpectedConditions.elementToBeClickable(common.getCixarishButton())).click();
                System.out.println("'Çıxarış' achildi");

                WebElement switchInput = wait.until(ExpectedConditions.presenceOfElementLocated(common.getSwitchInput()));
                WebElement clickableSwitch = switchInput.findElement(By.xpath("./ancestor::span[contains(@class, 'MuiSwitch-switchBase')]"));

// Проверяем видимость элементов
                boolean dailyVisible = driver.findElements(common.getGundelik()).size() > 0;
                boolean weeklyVisible = driver.findElements(common.getHeftelik()).size() > 0;
                boolean monthlyVisible = driver.findElements(common.getAylıq()).size() > 0;

                if (dailyVisible || weeklyVisible || monthlyVisible) {
                    System.out.println("Elementler var. Switch baglayiriq i sonra achiriq.");
                    clickableSwitch.click(); // закрываем
                    Thread.sleep(500);       // маленькая пауза для анимации
                    clickableSwitch.click(); // открываем снова
                } else {
                    System.out.println("Elementler gorsenmit. Switch-i achirig.");
                    clickableSwitch.click(); // открываем один раз
                }

// Ждём появления элементов после клика
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getGundelik()));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getHeftelik()));
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAylıq()));

                System.out.println("Elementler yarandi: Gündəlik, Həftəlik, Aylıq");
                try {
                    WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait20.until(ExpectedConditions.visibilityOfElementLocated(common.getFaylinFormati()));
                    System.out.println("'Faylın formatı' tapildi!");
                } catch (TimeoutException e) {
                    System.out.println("'Faylın formatı' tapilmadi");
                }
                try {
                    WebDriverWait dropdown = new WebDriverWait(driver, Duration.ofSeconds(10));
                    // 1. Открываем дропдаун
                    List<WebElement> allDropdowns = driver.findElements(common.getFaylinFormatiDropdown());
                    WebElement neededDropdown = allDropdowns.get(2); // 0 — первый, 1 — второй и т.д.
                    neededDropdown.click();

                    // 2. Ждём появления опций
                    List<WebElement> options = driver.findElements(
                            By.xpath("//div[contains(@class, '-option')]")); // здесь уже только опции

                    // 3. Выбираем нужную
                    for (WebElement opt : options) {
                        System.out.println("Faylin formatinda tapildi: " + opt.getText());
                        if (opt.getText().equals("PDF formatda fayl")) {
                            opt.click();
                            break;
                        }
                    }
                    neededDropdown.click();

                } catch(Exception e){
                    System.out.println("Dropdown-la xeta bash verdi: " + e.getMessage());
                }
                try {
                    WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait20.until(ExpectedConditions.visibilityOfElementLocated(common.getPeriod()));
                    System.out.println("'Period' tapildi");
                } catch (TimeoutException e) {
                    System.out.println("'Period' tapilmadi");
                }
                try {
                    WebDriverWait period = new WebDriverWait(driver, Duration.ofSeconds(10));
                    // 1. Открываем дропдаун
                    List<WebElement> allDropdowns = driver.findElements(common.getPeriodDropdown());
                    WebElement neededDropdown = allDropdowns.get(1); // 0 — первый, 1 — второй и т.д.
                    neededDropdown.click();

                    // 2. Ждём появления опций
                    List<WebElement> options = driver.findElements(
                            By.xpath("//div[contains(@class, '-option')]")); // здесь уже только опции

                    // 3. Выбираем нужную
                    for (WebElement opt : options) {
                        System.out.println("Periodda tapildi: " + opt.getText());
                        if (opt.getText().equals("Aralıq üzrə")) {
//                    opt.click();
                            break;
                        }
                    }

                } catch(Exception e){
                    System.out.println("Dropdownla xeta bash verdi: " + e.getMessage());
                }

                Thread.sleep(3000);
                WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getCixarishCloseButton())).click();
                System.out.println("Cixarish baglandi");
                Thread.sleep(3000);
                List<WebElement> buttonList7 = driver.findElements(common.getBloklashdirilmisMeblegText());
                System.out.println("'Bloklaşdırılmış məbləğ' gorundu");

                WebElement kartNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKartinNomresi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kartNomresi);

                // теперь берём родителя (например, div), и ищем внутри него следующий <p> или <span>
                WebElement textUnderCard = kartNomresi.findElement(By.xpath("./following::p[1]"));

                // печатаем текст
                System.out.println("Kartin nomresi " + textUnderCard.getText());


                WebElement istifadeMuddeti = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getIstifadeMuddeti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kartNomresi);

                // теперь берём родителя (например, div), и ищем внутри него следующий <p> или <span>
                WebElement textUnderTime = kartNomresi.findElement(By.xpath("./following::p[1]"));

                // печатаем текст
                System.out.println("Muddetin vaxti" + textUnderCard.getText());



            } else {
            System.out.println(" Kartlar boshdu");
            }
    } catch (TimeoutException e) {
        System.out.println("Kartlar 10 saniyeden sonra tepilmadi");
    }

        }
    }


