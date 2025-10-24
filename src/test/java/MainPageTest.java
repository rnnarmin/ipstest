import az.yelo.locator.CommonElementsPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


class MainPageTest extends BaseTest {
    private CommonElementsPage common;

    @BeforeEach
    void login() throws InterruptedException {
        loginInIb(driver, "Email"); // логинимся перед каждым тестом
        Thread.sleep(6000);
        // Инициализация az.yelo.locator.CommonElementsPage
        common = new CommonElementsPage(driver);
    }


    @Test
    void mainPageTest() throws InterruptedException {
        try {
            WebDriverWait wait15 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait15.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabLabel()));
            System.out.println("'Hesab' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Hesab' tapilmadi");
        }
        try {
            WebDriverWait wait16 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait16.until(ExpectedConditions.visibilityOfElementLocated(common.getBalans()));
            System.out.println("'Balans' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Balans' tapilmadi");
        }
        try {
            WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getBloklasdirilmisMebleg()));
            System.out.println("'Bloklaşdırılmış məbləğ' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bloklaşdırılmış məbləğ' tapilmadi");
        }
        try {
            WebDriverWait wait18 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait18.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabaMedaxil()));
            System.out.println("'Hesaba mədaxil' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Hesaba mədaxil' tapilmadi");
        }
        try {
            WebDriverWait waitMedaxil = new WebDriverWait(driver, Duration.ofSeconds(10));
            waitMedaxil.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabaMedaxil())).click();
            System.out.println("'Hesaba mədaxil' acildi");
        } catch (TimeoutException e) {
            System.out.println("'Hesaba mədaxil' acilmadi");
        }
        try {
            WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenisler()));
            System.out.println("Köçürmə və ödənişlər tapildi");
            driver.navigate().back();
        } catch (TimeoutException e) {
            System.out.println("Köçürmə və ödənişlər tapilmadi");
        }
        try {
            WebDriverWait wait19 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait19.until(ExpectedConditions.visibilityOfElementLocated(common.getRekvizitlerButton())).click();
            Thread.sleep(3000);
            System.out.println("'Rekvizitlər' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Rekvizitlər' tapilmadi");
        }
        try {
            WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabLabel()));
            System.out.println("'Hesab' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Hesab' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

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
        }
        catch (TimeoutException e){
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
        try{WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait17.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Yüklə']")));
            System.out.println("'Yüklə' tapildi");

        }catch (TimeoutException e){
            System.out.println("'Yüklə' tapilmadi.");
        }
        try{WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait17.until(ExpectedConditions.visibilityOfElementLocated(common.getKopyalaRekvizitler()));
        System.out.println("'Kopyala'tapildi");

         }catch (TimeoutException e){
        System.out.println("'Kopyala' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(common.getRekvizitleriBaglaButton()));
            closeButton.click();
            System.out.println("Baglandi Rekvizitler");

        } catch (TimeoutException e) {
            System.out.println("Rekvizitler baglanmadi");
        }
        try {
            WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait20.until(ExpectedConditions.visibilityOfElementLocated(common.getCixarishButton())).click();
            System.out.println("'Cixarish' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Cixarish' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Проверяем, видны ли элементы "Gündəlik göndərmə", "Həftəlik göndərmə", "Aylıq göndərmə"
            boolean dailyVisible = driver.findElements(common.getGundelik()).size() > 0;
            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));

            boolean weeklyVisible = driver.findElements(common.getHeftelik()).size() > 0;
            WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));

            boolean monthlyVisible = driver.findElements(common.getAylıq()).size() > 0;

            WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
            // Ждём пока появится сам checkbox
            WebElement switchInput = wait.until(ExpectedConditions.presenceOfElementLocated(common.getSwitchInput()));


            // Кликаем по родительскому элементу <span>, потому что input скрыт
            WebElement clickableSwitch = switchInput.findElement(By.xpath("./ancestor::span[contains(@class, 'MuiSwitch-switchBase')]"));
            clickableSwitch.click();



            if (dailyVisible || weeklyVisible || monthlyVisible) {
                System.out.println("Elementler var. Switch baglayiriq.");
            } else {
                System.out.println("Elementler gorsenmit. Switch-i achirig.");
            }
            // Если ранее элементы были не видны — ждём появления
            WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
            clickableSwitch.click();

            if (!dailyVisible && !weeklyVisible && !monthlyVisible) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Gündəlik göndərmə']")));
                System.out.println("Elementler yarandi:" + " Gündəlik göndərmə" + " , Həftəlik göndərmə" + " , Aylıq göndərmə" );
            }

        } catch (Exception e) {
            System.out.println("Switch-le xeta bash verdi: " + e.getMessage());
        }
        try {
            WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait20.until(ExpectedConditions.visibilityOfElementLocated(common.getFaylinFormati()));
            System.out.println("'Faylın formatı' tapildi!");
        } catch (TimeoutException e) {
            System.out.println("'Faylın formatı' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(common.getCloseCixarish()));
            closeButton.click();

            System.out.println("'Çıxarış' baglandi.");
        } catch (TimeoutException e) {
            System.out.println("'Çıxarış' baglanmadi");
        }
        try {
            WebDriverWait wait21 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait21.until(ExpectedConditions.visibilityOfElementLocated(common.getValyutaMezenne()));
            System.out.println("'Valyuta məzənnəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Valyuta məzənnəsi' tapilmadi");
        }
        try {
            WebDriverWait wait22 = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement calculyator = wait22.until(ExpectedConditions.visibilityOfElementLocated(common.getKalkulyatorButton()));
            calculyator.click();
            System.out.println("'Kalkulyator' acildi");
        } catch (TimeoutException e) {
            System.out.println("'Kalkulyator' acilmadi");
        }
        try {
            WebDriverWait calculyatorText = new WebDriverWait(driver, Duration.ofSeconds(10));
            calculyatorText.until(ExpectedConditions.visibilityOfElementLocated(common.getKalkulyatorText()));
            System.out.println("'Kalkulyator' yazi tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kalkulyator' yazi tapilmadi");
        }
        try {
            WebDriverWait calculyatorMenbe = new WebDriverWait(driver, Duration.ofSeconds(10));
            calculyatorMenbe.until(ExpectedConditions.visibilityOfElementLocated(common.getMenbe()));
            System.out.println("'Mənbə' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mənbə' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            // 1. Открываем дропдаун
            List<WebElement> allDropdowns = driver.findElements(common.getMenbeDropdown());
            WebElement neededDropdown = allDropdowns.get(0); // 0 — первый, 1 — второй и т.д.
            neededDropdown.click();

            // 2. Ждём появления опций
            List<WebElement> options = driver.findElements(
                    By.xpath("//div[contains(@class, '-option')]")); // здесь уже только опции

            // 3. Выбираем нужную
            for (WebElement opt : options) {
                System.out.println("Mənbəde tapilan variantlar: " + opt.getText());
                if (opt.getText().equals("Bankdaxili məzənne")) {
                    opt.click();
                    break;
                }
            }
            neededDropdown.click();

                } catch(Exception e){
                    System.out.println("Dropdownda xeta bash verdi: " + e.getMessage());
                }

        try {
            WebDriverWait calculyatorSatuş = new WebDriverWait(driver, Duration.ofSeconds(10));
           // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Открываем дропдаун
            List<WebElement> allDropdowns = driver.findElements(common.getSatishDropDown());
            WebElement neededDropdown = allDropdowns.get(2); // 0 — первый, 1 — второй и т.д.
            System.out.println("'Satış' tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Satış' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Кликаем по стрелке дропдауна
            List<WebElement> allDropdowns = driver.findElements(By.cssSelector("div.css-iikl2v"));
            WebElement neededDropdown = allDropdowns.get(2); // 0 — первый, 1 — второй и т.д.
            neededDropdown.click();
            Thread.sleep(2000);

            // 2. Ждём появления всех опций
            List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'-option')or contains(@class,'-option')]")
            ));

            // 3. Собираем все тексты в список
            List<String> optionTexts = new ArrayList<>();
            for (WebElement opt : options) {
                String text = opt.getText();
                optionTexts.add(text);
                System.out.println("Option: " + text);
            }

            // Можно использовать список дальше
            System.out.println("Optionun cəmi: " + optionTexts.size());
            neededDropdown.click();

        } catch (TimeoutException e) {
            System.out.println(" Dropdoünan opcialari alinmadi goturmek");

        }
        try {
            WebDriverWait calculyatorSatuş = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> allDropdowns = driver.findElements(common.getCalkulyatorStatus());
            WebElement neededDropdown = allDropdowns.get(1); // 0 — первый, 1 — второй и т.д.
            System.out.println("'Alış' tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Alış' tapilmadi");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Кликаем по стрелке дропдауна
            WebElement dropdownArrow = wait.until(ExpectedConditions.elementToBeClickable(common.getAlishDropdown()));
            dropdownArrow.click();
            Thread.sleep(2000);

            // 2. Ждём появления всех опций
            List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class, '-option')]")
            ));

            // 3. Собираем все тексты в список
            List<String> optionTexts = new ArrayList<>();
            for (WebElement opt : options) {
                String text = opt.getText();
                optionTexts.add(text);
                System.out.println("Option: " + text);
            }

            // Можно использовать список дальше
            System.out.println("Opciyalarin cemi: " + optionTexts.size());
            dropdownArrow.click();

        } catch (TimeoutException e) {
            System.out.println("Dropdoünan opcialari alinmadi goturmek");
        }
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(common.getCalkulyatorCloseButton()));
            closeButton.click();

            System.out.println("Kalkulyator baglandi");
        } catch (TimeoutException e) {
            System.out.println("Kalkulyator baglanmadi");
        }
        try {
            WebDriverWait wait23 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait23.until(ExpectedConditions.visibilityOfElementLocated(common.getAlis()));
            System.out.println("'Alış' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alış' tapilmadi");
        }
        try {
            WebDriverWait wait24 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait24.until(ExpectedConditions.visibilityOfElementLocated(common.getSatis()));
            System.out.println("'Satış' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Satış' tapilmadi");
        }
        try {
            WebDriverWait wait25 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait25.until(ExpectedConditions.visibilityOfElementLocated(common.getMerkezBank()));
            System.out.println("'Mərkəzi bank' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mərkəzi bank' tapilmadi");
        }
        try {
            WebDriverWait wait26 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait26.until(ExpectedConditions.visibilityOfElementLocated(common.getSonEmeliyatlar()));
            System.out.println("'Son əməliyyatlar' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Son əməliyyatlar' tapilmadi");
        }
        try {
            WebDriverWait wait27 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait27.until(ExpectedConditions.visibilityOfElementLocated(common.getHamisi()));
            System.out.println("'Hamısı tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Hamısı tapilmadi");
        }
        try {
            WebDriverWait wait28 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait28.until(ExpectedConditions.visibilityOfElementLocated(common.getMedaxil()));
            System.out.println("'Mədaxil' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mədaxil' tapilmadi");
        }
        try {
            WebDriverWait wait29 = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait29.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaric()));
            System.out.println("'Məxaric' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məxaric' tapilmadi");
        }
        try {
            WebDriverWait wait30 = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement dropdown = wait30.until(ExpectedConditions.elementToBeClickable(common.getOdemisinStatusu()));
            dropdown.click();
            // Получаем все доступные опции
            List<WebElement> options = driver.findElements(
                    By.xpath("//div[contains(@class, 'option')]")
            );
            for (WebElement opt : options) {
                System.out.println("'Ödənişin statusu' tapildi " + opt.getText());
                if (opt.getText().equals("Icra edilib")) {
                    opt.click();
                    break;
                }
            }
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin statusu' tapilmadi");

     }

   }
}