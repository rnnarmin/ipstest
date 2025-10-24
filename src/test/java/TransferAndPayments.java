import az.yelo.locator.CommonElementsPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TransferAndPayments extends BaseTest {
    private CommonElementsPage common;

    @BeforeEach
    void setup() throws InterruptedException {
        // Логин перед тестами
        if (!driver.getCurrentUrl().contains("/login")) {
            System.out.println("Уже залогинен, переход к тесту");
        } else {
            loginInIb(driver, "Email");
        }

        // Инициализация az.yelo.locator.CommonElementsPage
        common = new CommonElementsPage(driver);
    }

    @Test
    @DisplayName("Oz hesablarim arasi.")
    public void testBetweenMyOwnAccount() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // 1. Клик по "Köçürmə və ödənişlər"
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(common.getKocurmeVeOdenisler()));
            button.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }

        // 2. Проверяем заголовок страницы
        try {
            WebElement kocurmeVeOdenisler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenisler()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }

        // 3. Проверка кнопки "Öz hesablarım arası"
        try {
            WebElement ownAccountsButton = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOwnAccountsButton()));
            System.out.println("'Öz hesablarım arası' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Öz hesablarım arası' texti tapilmadi");
        }

        // 4. Проверка текста "Ödəniş detalları"
        try {
            WebElement odenishDetallari = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdənişDetalları()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdowns());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik oz hesab arasi kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsButton()));
                System.out.println("'Köçürmə və ödənişlər' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
            }

            // 3. Проверка кнопки "Öz hesablarım arası"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOwnAccountsButton()));
                System.out.println("'Öz hesablarım arası' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Öz hesablarım arası' texti tapilmadi");
            }

            // 4. Проверка текста "Ödəniş detalları"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdənişDetalları()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricXesabi()));
                System.out.println("'Məxaric hesabı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məxaric hesabı' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMebleg()));
                System.out.println("'Məbləğ' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }

            // 7. Проверка текста "Ümumi detallar"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarText()));
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            // 8. Работа с дропдауном "Alan hesab"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesab()));
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            // 9. Проверка текста "Təyinat və əlavələr"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTəyinatVəElavələr()));
                System.out.println("'Təyinat və əlavələr' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' texti tapilmadi");
            }

            // 10. Проверка текста "Ödənişin təyinatı"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyinati()));
                System.out.println("'Ödənişin təyinatı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 11. Проверка кнопки "Şablon kimi yadda saxla"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 12. Проверка кнопки "Davam et"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdənişDetalları()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricXesabi()));
            System.out.println("'Məxaric hesabı' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məxaric hesabı' texti tapilmadi");
        }
        try {
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInputPlase()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println(" '1' Məbləğe yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }
        // 7. Проверка текста "Ümumi detallar"
        try {
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallar()));
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            // 8. Работа с дропдауном "Alan hesab"
            try {
                WebElement arrowAlan = wait.until(ExpectedConditions.elementToBeClickable(common.getAlanHesab()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", arrowAlan);
                Thread.sleep(500);
                arrowAlan.click();

                // Получаем все элементы счётов
                List<WebElement> accounts = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")
                ));

                boolean accountFound1 = false;

                for (WebElement account : accounts) {
                    String accountText = account.getText();
                    System.out.println("Account: " + accountText);

                    // Проверяем, что это AZN-счёт
                    if (accountText.contains("₼")) {
                        account.click();
                        System.out.println("Secildi birinci AZN-hesab: " + accountText);
                        accountFound1 = true;
                        break; // выбираем первый AZN и выходим
                    }
                }

                if (!accountFound1) {
                    System.out.println("AZN-hesab tapilmadi");
                }

            } catch (TimeoutException e) {
                System.out.println("Dropdown acilmadi");
            }
            // 9. Проверка текста "Təyinat və əlavələr"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTəyinatVəElavələr()));
            System.out.println("'Təyinat və əlavələr' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' texti tapilmadi");
        }

        // 10. Проверка текста "Ödənişin təyinatı"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyinati()));
            System.out.println("'Ödənişin təyinatı' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' texti tapilmadi");
        }
        Thread.sleep(3000);

        // 11. Проверка кнопки "Şablon kimi yadda saxla"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSaveAsTemplateButton()));
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        Thread.sleep(3000);

        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButton()));
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOperationConfirmationText()));
            System.out.println("'Əməliyyatın təsdiqi'  texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Əməliyyatın təsdiqi' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getPaymentTypeText()));
            System.out.println("'Köçürmə və ya ödənişin tipi'  texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ya ödənişin tipi' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDateText()));
            System.out.println("'Tarix'  texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeharicHesabi()));
            System.out.println("'Məxaric hesabı'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Məxaric hesabı' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMebleg()));
            System.out.println("'Məbləğ'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getCommissionText()));
            System.out.println("'Komissiya'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement alanHesabText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(common.getAlanHesab()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesabText);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement teyinatText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(common.getTeyinAtText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinatText);
            System.out.println("'Təyinat'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Təyinat' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSaveAsTemplateButton()));
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonderButton()));
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            WebElement backButton = wait.until(ExpectedConditions.presenceOfElementLocated(common.getGeriQayit()));

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", backButton
            );

            wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();

            System.out.println("'Qeri qayit' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' button basilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsButton()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }

        // 3. Проверка кнопки "Öz hesablarım arası"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOwnAccountsButton()));
            System.out.println("'Öz hesablarım arası' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Öz hesablarım arası' texti tapilmadi");
        }

        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdənişDetalları()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricXesabi()));
            System.out.println("'Məxaric hesabı' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məxaric hesabı' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMebleg()));
            System.out.println("'Məbləğ' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }

        // 7. Проверка текста "Ümumi detallar"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarText()));
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        // 8. Работа с дропдауном "Alan hesab"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesab()));
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        // 9. Проверка текста "Təyinat və əlavələr"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTəyinatVəElavələr()));
            System.out.println("'Təyinat və əlavələr' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' texti tapilmadi");
        }

        // 10. Проверка текста "Ödənişin təyinatı"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyinati()));
            System.out.println("'Ödənişin təyinatı' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' texti tapilmadi");
        }
        Thread.sleep(3000);

        // 11. Проверка кнопки "Şablon kimi yadda saxla"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        Thread.sleep(3000);

        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getContinueButton())).click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqi()));
            System.out.println("'Əməliyyatın təsdiqi'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Əməliyyatın təsdiqi' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenisler()));
            System.out.println("'Köçürmə və ya ödənişin tipi'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ya ödənişin tipi' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarix()));
            System.out.println("'Tarix'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeharicHesab()));
            System.out.println("'Məxaric hesabı'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Məxaric hesabı' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegText()));
            System.out.println("'Məbləğ'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiya()));
            System.out.println("'Komissiya'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement alanHesabText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(common.getAlanHesab()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesabText);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }

        try {
            WebElement teyinatText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(common.getTeyinat()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinatText);
            System.out.println("'Təyinat'  texti tapildi");

        } catch (TimeoutException e) {
            System.out.println("'Təyinat' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiYaddaSaxla()));
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonder()));
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getSignButton())).click();
            System.out.println("'İmzala' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzala' button basilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }


    @Test
    @DisplayName("Bank daxili kocurmeler.")
    void testWithinBankTransfers() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Клик по "Köçürmə və ödənişlər"
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(common.getKocurmeVeOdenisler()));
            button.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }

        // 2. Проверяем заголовок страницы
        try {
            WebElement kocurmeVeOdenisler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenisler()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }

        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getBankdaxiliButton())).click();
            System.out.println("'Bankdaxili' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankdaxili' button basilmadi");
        }// 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenisDetallariText()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 2. Находим стрелку дропдауна и кликаем

        List<WebElement> dropdowns0 = driver.findElements(common.getMexaricHesabiDropdownArrow());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik oz hesab arasi kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsButton()));
                System.out.println("'Köçürmə və ödənişlər' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallari()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }

            // 5. Работа с дропдауном "Məxaric hesabı"
            try {
                WebElement meharicHesabi = wait.until(ExpectedConditions.elementToBeClickable(common.getMexaricHesabi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", meharicHesabi);
                Thread.sleep(1000);
                System.out.println("Hesab texti tapilmadi");
            } catch (TimeoutException e) {
                System.out.println("Hesab texti tapilmadi");
            }

            // 6. Работа с полем "Məbləğ"
            try {
                WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMeblegBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);

                System.out.println("'Mebleg' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' tapilmadi");
            }

            // 7. Проверка текста "Ümumi detallar"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarText()));
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            // 8. Работа с дропдауном "Alan hesab"
            try {
                WebElement alanHesab = wait.until(ExpectedConditions.elementToBeClickable(common.getAlanHesabTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesab);
                Thread.sleep(500);
                System.out.println("'Alan hesab' tapildi");
            } catch (Exception e) {
                System.out.println("'Alan hesab' tapilmadi");
            }
            try {
                WebElement benefisiar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benefisiar);

                System.out.println("'Benefisiar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar' texti tapilmadi");
            }
            try {
                WebElement voen = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getVoenText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", voen);

                System.out.println("'VÖEN' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'VÖEN' texti tapilmadi");
            }
            // 9. Проверка текста "Təyinat və əlavələr"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinVatText()));
                System.out.println("'Təyinat və əlavələr' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' texti tapilmadi");
            }
            try {
                WebElement hesabFaktura = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabFaktura()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hesabFaktura);

                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapilmadi");
            }

            // 10. Проверка текста "Ödənişin təyinatı"
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyyinati()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

                System.out.println("'Ödənişin təyinatı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 11. Проверка кнопки "Şablon kimi yadda saxla"
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);

                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 12. Проверка кнопки "Davam et"
            try {
                WebElement davamEt = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);

                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
            // 6. Работа с полем "Məbləğ"
            }
            try {
                WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
                amountInput.clear();
                amountInput.sendKeys("1");
                System.out.println("'1' yazildi Məbləğe");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' yazilmadi");
            }

            // 7. Проверка текста "Ümumi detallar"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarText()));
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabInput()));
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            // 8. Работа с дропдауном "Alan hesab"
            try {
                WebElement arrowAlan = wait.until(ExpectedConditions.elementToBeClickable(common.getAlanHesabInput()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", arrowAlan);
                Thread.sleep(500);
                arrowAlan.clear();
                arrowAlan.sendKeys("AZ19NICB00600982750025A40060");
                System.out.println("'Alan hesab' doldu");
            } catch (Exception e) {
                System.out.println("'Alan hesab' dolmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryText()));
                System.out.println("'Benefisiar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryInput()));
                // Получаем его значение
                String value = option.getAttribute("value");

                // Проверяем
                if (value != null && !value.isEmpty()) {
                    System.out.println("'Beneficiar' texti tapildi" + value);
                } else {
                    System.out.println("'Beneficiar' texti tapilmadi");
                }
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getVoenText()));
                System.out.println("'VÖEN' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'VÖEN' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getVoenInput()));
                // Получаем его значение
                String value = option.getAttribute("value");

                // Проверяем
                if (value != null && !value.isEmpty()) {
                    System.out.println("'Beneficiar' texti tapildi" + value);
                } else {
                    System.out.println("'Beneficiar' texti tapilmadi");
                }
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar' texti tapilmadi");
            }
            // 9. Проверка текста "Təyinat və əlavələr"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinVatText()));
                System.out.println("'Təyinat və əlavələr' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Müqavilə/Hesab faktura nömrəsi']")));
                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberInput())).sendKeys("Test");
                System.out.println("'Test' yazildi Müqavilə/Hesab faktura nömrəsinde");
            } catch (TimeoutException e) {
                System.out.println("'Test' yazilmadi Müqavilə/Hesab faktura nömrəsinde");
            }

            // 10. Проверка текста "Ödənişin təyinatı"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyinati()));
                System.out.println("'Ödənişin təyinatı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getPaymentPurposeInput())).sendKeys("Test");
                System.out.println("'Test' yazildi Ödənişin təyinatına");
            } catch (TimeoutException e) {
                System.out.println("'Test' yazilmadi Ödənişin təyinatına");
            }
            // 1. Находим input[type='file']
            try {
                WebElement uploadInput = driver.findElement(common.getFileUploadInput());

                // 2. Указываем путь к файлу на компьютере
                uploadInput.sendKeys("C:\\Users\\narmin.ramazanova\\Downloads\\AYNA.docx"); // Windows
                // для Mac/Linux: "/Users/username/Downloads/example.pdf"

                System.out.println("File yuklendi");

            } catch (TimeoutException e) {
                System.out.println("File yuklenmedi");

            }
            Thread.sleep(3000);

            // 11. Проверка кнопки "Şablon kimi yadda saxla"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 12. Проверка кнопки "Davam et"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            Thread.sleep(6000);
            try {
                wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButton())).click();
                System.out.println("'Davam et' button basildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' button basilmadi");
            }
            Thread.sleep(6000);
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOperationConfirmationText()));
                System.out.println("'Əməliyyatın təsdiqi'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Əməliyyatın təsdiqi' texti tapilmadi");
            }
            try {
                WebElement kocurmeninTipi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getPaymentTypeText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kocurmeninTipi);
                System.out.println("'Köçürmə və ya ödənişin tipi'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Köçürmə və ya ödənişin tipi' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDateText()));
                System.out.println("'Tarix'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Tarix' texti tapilmadi");
            }
            try {
                WebElement mexaricHesab = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeharicHesabi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexaricHesab);
                System.out.println("'Məxaric hesabı'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Məxaric hesabı' texti tapilmadi");
            }
            try {
                WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMebleg()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);
                System.out.println("'Məbləğ'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }
            try {
                WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getCommissionText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);
                System.out.println("'Komissiya'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Komissiya' texti tapilmadi");
            }
            try {
                WebElement alanHesabText = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesabText);
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            try {
                WebElement beneficiarinAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryName()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", beneficiarinAdi);
                System.out.println("'Benefsiarın adı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefsiarın adı' texti tapilmadi");
            }
            try {
                WebElement beneficirinVOENi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryVoen()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", beneficirinVOENi);
                System.out.println("'Benefsiarın VÖEN-i' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefsiarın VÖEN-i' texti tapilmadi");
            }
            try {
                WebElement teyinatText = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinAtText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinatText);
                System.out.println("'Təyinat'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Təyinat' texti tapilmadi");
            }
            try {
                WebElement shablonKimi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablonKimi);
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            try {
                WebElement imzayaGonder = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonderButton()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzayaGonder);
                System.out.println("'İmzaya göndər' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'İmzaya göndər' texti tapilmadi");
            }
            try {
                WebElement backButton = wait.until(ExpectedConditions.presenceOfElementLocated(common.getGeriQayit()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", backButton);

                wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
                System.out.println("'Qeri qayit' button basildi");
            } catch (TimeoutException e) {
                System.out.println("'Qeri qayit' button basilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallari()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }

            // 5. Работа с дропдауном "Məxaric hesabı"
            try {
                WebElement meharicHesabi = wait.until(ExpectedConditions.elementToBeClickable(common.getMexaricHesabi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", meharicHesabi);
                Thread.sleep(1000);
                System.out.println("Hesab texti tapilmadi");
            } catch (TimeoutException e) {
                System.out.println("Hesab texti tapilmadi");
            }

            // 6. Работа с полем "Məbləğ"
            try {
                WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMeblegBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);

                System.out.println("'Mebleg' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' tapilmadi");
            }

            // 7. Проверка текста "Ümumi detallar"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarText()));
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            // 8. Работа с дропдауном "Alan hesab"
            try {
                WebElement alanHesab = wait.until(ExpectedConditions.elementToBeClickable(common.getAlanHesabTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesab);
                Thread.sleep(500);
                System.out.println("'Alan hesab' tapildi");
            } catch (Exception e) {
                System.out.println("'Alan hesab' tapilmadi");
            }
            try {
                WebElement benefisiar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benefisiar);

                System.out.println("'Benefisiar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar' texti tapilmadi");
            }
            try {
                WebElement voen = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getVoenText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", voen);

                System.out.println("'VÖEN' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'VÖEN' texti tapilmadi");
            }
            // 9. Проверка текста "Təyinat və əlavələr"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinVatText()));
                System.out.println("'Təyinat və əlavələr' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' texti tapilmadi");
            }
            try {
                WebElement hesabFaktura = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getHesabFaktura()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hesabFaktura);

                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Müqavilə/Hesab faktura nömrəsi' texti tapilmadi");
            }

            // 10. Проверка текста "Ödənişin təyinatı"
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTeyyinati()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

                System.out.println("'Ödənişin təyinatı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 11. Проверка кнопки "Şablon kimi yadda saxla"
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);

                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            Thread.sleep(3000);

            // 12. Проверка кнопки "Davam et"
            try {
                WebElement davamEt = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButton()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);

                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            try {
                WebElement davamEtButton = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButton()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEtButton);
                davamEtButton.click();
                System.out.println("'Davam et' button basildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' button basilmadi");
            }
            Thread.sleep(6000);

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmelliyatTestiqi()));
                System.out.println("'Əməliyyatın təsdiqi'  texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Əməliyyatın təsdiqi' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishler()));
                System.out.println("'Köçürmə və ya ödənişin tipi'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Köçürmə və ya ödənişin tipi' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixBankDaxili()));
                System.out.println("'Tarix'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Tarix' texti tapilmadi");
            }
            try {
                WebElement mexariHesab = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabibankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexariHesab);

                System.out.println("'Məxaric hesabı'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Məxaric hesabı' texti tapilmadi");
            }
            try {
                WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMebleg()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);

                System.out.println("'Məbləğ'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }
            try {
                WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiya()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);

                System.out.println("'Komissiya'  texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Komissiya' texti tapilmadi");
            }
            try {
                WebElement alanHesabText = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alanHesabText);
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryName()));
                System.out.println("'Benefsiarın adı' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefsiarın adı' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiaryVoen()));
                System.out.println("'Benefsiarın VÖEN-i' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefsiarın VÖEN-i' texti tapilmadi");
            }
            try {
                WebElement teyinatText = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(common.getTeyinatBankDaxili()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinatText);
                System.out.println("'Təyinat'  texti tapildi");

            } catch (TimeoutException e) {
                System.out.println("'Təyinat' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKimiBankDaxili()));
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonderButton()));
                System.out.println("'İmzaya göndər' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'İmzaya göndər' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButton())).click();
                System.out.println("'İmzala' button basildi");
            } catch (TimeoutException e) {
                System.out.println("'İmzala' button basilmadi");
            }
            Thread.sleep(10000);
            Thread.sleep(10000);
            // 2. Ждём появления одного из двух окон
            WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
            ));

            String foundText = confirmText.getText().trim();
            System.out.println("Найден текст: " + foundText);

            if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
                WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
                otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
                System.out.println("Emeliyyat ugurla tamamlandi");

                WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
                closeClick.click();
                System.out.println("'Bağla' button tapildi ve basildi");

            } else if (foundText.contains("Asan İmza ilə təsdiq")) {
                // 4. Ждём "Uğurlu əməliyyat"
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
                System.out.println("Emeliyyat ugurla tamamlandi");

                WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
                closeClick.click();
                System.out.println("'Bağla' button tapildi ve basildi");


            }
        }

    @Test
    @DisplayName("Olkedaxili kocurmeler fiziki shehs.")
    void testWithinCountryTransfersFizikiShehs() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Клик по "Köçürmə və ödənişlər"
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentsButton()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsText()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getWithinCountryButton())).click();
            System.out.println("'Ölkədaxili' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Ölkədaxili' button basilmadi");
        }// 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallari()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 2. Находим стрелку дропдауна и кликаем

        List<WebElement> dropdowns0 = driver.findElements(common.getMexaricHesabiDropdownArrow());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik oz hesab arasi kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            // 7. Проверка текста "Ümumi detallar"
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuText()));
                System.out.println("'Ödəniş prosesi növü' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
                System.out.println("'Benefisiar bankın kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
                System.out.println("'Benefisiar bankın adı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın adı' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
                System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
            }
            try {
                WebElement checkbox = (WebElement) ((JavascriptExecutor) driver)
                        .executeScript("return document.querySelector('input[name=\"self\"]')");
                System.out.println("'self' checkbox texti JS-ile tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Checkbox' tapilmadi");
            }
//            try {
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Benefisiarın VÖEN-i']")));
//                System.out.println("'Benefisiarın VÖEN-i' tapildi");
//            } catch (TimeoutException e) {
//                System.out.println("'Benefisiarın VÖEN-i' tapilmadi");
//
//            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
                System.out.println("'Təyinat və əlavələr' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' tapilmadi");
            }
            try {
                WebElement hasTariffCheckbox = (WebElement) ((JavascriptExecutor) driver)
                        .executeScript("return document.querySelector('input[name=\"has_tariff\"]')");

                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' checkbox kliklendi JS-ile tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' tapilmadi");
            }
            Thread.sleep(2000);
                try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
                System.out.println("'Müqavilə/Hesab faktura nömrəsi");
            } catch (TimeoutException e) {
                System.out.println("'Müqavilə/Hesab faktura nömrəsi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameText()));
                System.out.println("'Benefisiarın adı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiarın adı' tapilmadi");
            }
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

                System.out.println("'Ödənişin təyinatı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
                System.out.println("'Əlavələr' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Əlavələr' tapilmadi");
            }
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
                //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            // 12. Проверка кнопки "Davam et"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет

        }
        // 5. Работа с дропдауном "Komissiya hesabı"
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdowns());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            // Берём список всех счетов
            List<WebElement> accounts = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account : accounts) {
                String accountText = account.getText();
                System.out.println("Account: " + accountText);

                // Проверяем, что это именно AZN-счёт
                if (accountText.contains("₼")) {
                    // Извлекаем баланс
                    String balanceText = accountText.replaceAll("[^0-9,.]", "").replace(",", ".");
                    if (!balanceText.isEmpty()) {
                        double balance = Double.parseDouble(balanceText);
                        if (balance > 0) {
                            account.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("Hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown acilmadi");
        }

        // 6. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' введено yazildi  Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }
        // 7. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuDropdown()));
            System.out.println("'Ödəniş prosesi növü' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
        }
        try {
            List<WebElement> dropdowns = driver.findElements(
                    common.getAllDropdowns());
            Thread.sleep(1000);
            WebElement dropdown2 = dropdowns.get(2);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown2);

            dropdown2.click();

            driver.findElement(common.getOdenishProsesiNovuOptionAzips()).click();
            System.out.println("Выбран 'Ödəniş prosesi növü' = Təcili(AZİPS)");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' dropdown acilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMushteriTipiText()));
            System.out.println("'Müştəri tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Müştəri tipi' texti tapilmadi");
        }
        // --- 8. Дропдаун "Müştəri tipi" (четвёртый дропдаун) ---
        try {
            List<WebElement> dropdowns = driver.findElements(common.getMushteriTipiDropdown());
            Thread.sleep(1000);
            WebElement dropdown3 = dropdowns.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown3);

            dropdown3.click();

            driver.findElement(By.xpath("//div[contains(text(),'Fiziki şəxs')]")).click();
            System.out.println("'Mushteri tipi' = Fiziki şəxs");

        } catch (TimeoutException e) {
            System.out.println("⚠ 'Müştəri tipi' dropdown acilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
            System.out.println("'Benefisiar bankın kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
        }
        // ищем кнопку-иконку, которая находится рядом с текстом "Benefisiar bankın kodu"
        try {
            WebElement icon = driver.findElement(common.getBeneficiarBankKoduIcon());

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", icon);
            Thread.sleep(500);

            icon.click();
            System.out.println("'Benefisiar bankın kodu' icon basildi");
        } catch (Exception e) {
            System.out.println("Icona basanda sehv cixdi: " + e.getMessage());
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduAdiText()));
            System.out.println("'Benefsiar bankın kodu və adı' yazi gorundu");
        } catch (TimeoutException e) {
            System.out.println("'Benefsiar bankın kodu və adı' yazi gorunmedi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiarBankOptionKapital()));
            option.click();
            System.out.println("'Kapital Bank ASC' secildi");
        } catch (TimeoutException e) {
            System.out.println("'Kapital Bank ASC' secilmedi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
            System.out.println("'Benefisiar bankın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın adı' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
        }
        try {
            WebElement checkbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[name=\"self\"]')");
            System.out.println("'self' checkbox kliklendi JS-ile");
        } catch (TimeoutException e) {
            System.out.println("'Checkbox' tapilmadi");
        }
        Thread.sleep(2000);
//        try {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarVoenText()));
//            System.out.println("'Benefisiarın VÖEN-i' tapildi");
//        } catch (TimeoutException e) {
//            System.out.println("'Benefisiarın VÖEN-i' tapilmadi");
//        }
//            try {
//                WebElement voenInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenesiciarVoen()));
//                voenInput.sendKeys("9900003611");
//                System.out.println("'Beneficiarin voeni' yazildi");
//            } catch (TimeoutException e) {
//                System.out.println("'Beneficiarin voeni' yazilmadi");
//            }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameInput()));
            System.out.println("'Benefisiarın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın adı' tapilmadi");
        }
        try {
            WebElement beneficiarNameInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiariName()));
            beneficiarNameInput.sendKeys("Test");
            System.out.println("'Beneficiarin adi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarHesabNomresiText()));
            System.out.println("'Benefisiarın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın hesab nömrəsi' tapilmadi");
        }
        try {
            WebElement beneficiarhesabNomresiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiarHesabNomresiInput()));
            beneficiarhesabNomresiInput.sendKeys("AZ31AIIB38810944013263922103");
            System.out.println("'Beneficiarin hesab nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin hesab nomresi' yazilmadi");
        }
//        try {
//            WebElement hasTariffCheckbox = (WebElement) ((JavascriptExecutor) driver)
//                    .executeScript("return document.querySelector('input[name=\"has_tariff\"]')");
//            hasTariffCheckbox.click();
//            hasTariffCheckbox.click();
//            System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' checkbox kliklendi JS-ile tapildi");
//        } catch (TimeoutException e) {
//            System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' tapilmadi");
//        }
//        Thread.sleep(3000);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
            System.out.println("'Təyinat və əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        } catch (TimeoutException e) {
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        }
        try {
            WebElement contractNomresi = wait.until(ExpectedConditions.elementToBeClickable(common.getContractNumberInpu()));
            contractNomresi.sendKeys("AZ31AIIB38810944013263922103");
            System.out.println("'Beneficiarin hesab nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin hesab nomresi' yazilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

            System.out.println("'Ödənişin təyinatı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' tapilmadi");
        }
        try {
            WebElement contractNomresi = wait.until(ExpectedConditions.elementToBeClickable(common.getOdenishTeyinatiInput()));
            contractNomresi.sendKeys("Test");
            System.out.println("'Ödənişin təyinatı' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
            System.out.println("'Əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Əlavələr' tapilmadi");
        }
        try {
            // 1. Ждём, пока родительский блок с текстом "Əlavələr" станет видимым
            WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
            //WebElement parentBlock = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerDOM()));

            // 2. Находим кнопку внутри этого блока
            //WebElement uploadButton = parentBlock.findElement(By.xpath(".//button[contains(@class,'MuiIconButton-root')]"));
            WebElement uploadButton = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerUploadButton()));
            // Скроллим к кнопке и кликаем
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", uploadButton);
            Thread.sleep(500); // небольшая пауза, чтобы DOM успел отрисоваться
            uploadButton.click();
            Thread.sleep(2000); // ждём появления диалога Windows

            // 3. Используем Robot для вставки пути к файлу
            String filePath = "C:\\Users\\narmin.ramazanova\\Pictures\\Screenshots\\nnn.png";
            Robot robot = new Robot();
            robot.setAutoDelay(200);

            // Копируем путь в буфер обмена
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Ctrl + V
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            // Enter
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            System.out.println("File upload oldu Robot");

        } catch (Exception e) {
            System.out.println("File upload olmadi: " + e.getMessage());
        }

        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
            //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButtonu())).click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }

        Thread.sleep(6000);
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestigi())));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTipi())));
            System.out.println("'Odenishin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin tipi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdnishinTarixi())));
            System.out.println("'Odenishin tarixi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin tarixi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexaricH())));
            System.out.println("'Comissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Comissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getMeblex())));
            System.out.println("'Meblex' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Meblex' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getKomisia())));
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdenishProssesi())));
            System.out.println("'Odenishin processi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin processi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenefisiarBAdı())));
            System.out.println("'Benificiari bank adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiari bank adi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenefsiarBHesabNömrəsi())));
            System.out.println("'Benificiari bank hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiari bank hesab nomresi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenAdi())));
            System.out.println("'Benificiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiarin adi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabB())));
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getTeyinatOlkeDaxili())));
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getElavelerOlkeDaxili())));
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getShablonOlkeDaxili())));
            System.out.println("'Shablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon kimi yadda saxla' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonderButton()));
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            WebElement qeriQayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButton()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)", qeriQayit);
            qeriQayit.click();
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            WebElement backButton = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", backButton);
            wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
            System.out.println("'Qeri qayit' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' button basilmadi");
        }
        Thread.sleep(6000);
        // 7. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuText()));
            System.out.println("'Ödəniş prosesi növü' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
            System.out.println("'Benefisiar bankın kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
            System.out.println("'Benefisiar bankın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın adı' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
        }
        try {
            WebElement checkbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[name=\"self\"]')");
            System.out.println("'self' checkbox kliklendi JS-ile");
        } catch (TimeoutException e) {
            System.out.println("'Checkbox' tapilmadi");
        }
//            try {
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Benefisiarın VÖEN-i']")));
//                System.out.println("'Benefisiarın VÖEN-i' tapildi");
//            } catch (TimeoutException e) {
//                System.out.println("'Benefisiarın VÖEN-i' tapilmadi");
//
//            }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
            System.out.println("'Təyinat və əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        } catch (TimeoutException e) {
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameText()));
            System.out.println("'Benefisiarın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın adı' tapilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

            System.out.println("'Ödənişin təyinatı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
            System.out.println("'Əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Əlavələr' tapilmadi");
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
            //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariText()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButtonu())).click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonu())).click();
            System.out.println("'İmzala' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzala' button basilmadi");
        }
        Thread.sleep(10000);

        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }

    @Test
    @DisplayName("Olkedaxili kocurmeler huquqi shehs.")
    void testWithinCountryTransfersHuquqiShehs() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Клик по "Köçürmə və ödənişlər"
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentsButton()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }

        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsText()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getWithinCountryButton())).click();
            System.out.println("'Ölkədaxili' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Ölkədaxili' button basilmadi");
        }// 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallari()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 2. Находим стрелку дропдауна и кликаем

        List<WebElement> dropdowns0 = driver.findElements(common.getMexaricHesabiDropdownArrow());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik oz hesab arasi kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuText()));
                System.out.println("'Ödəniş prosesi növü' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
                System.out.println("'Benefisiar bankın kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
                System.out.println("'Benefisiar bankın adı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın adı' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
                System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
            }

            try {
                WebElement checkbox = (WebElement) ((JavascriptExecutor) driver)
                        .executeScript("return document.querySelector('input[name=\"self\"]')");
                System.out.println("'self' checkbox JS-ile tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Checkbox' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficVOEN()));
                System.out.println("'Benefisiarın VÖEN-i' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiarın VÖEN-i' tapilmadi");

            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
                System.out.println("'Təyinat və əlavələr' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Təyinat və əlavələr' tapilmadi");
            }
            try {
                WebElement hasTariffCheckbox = (WebElement) ((JavascriptExecutor) driver)
                        .executeScript("return document.querySelector('input[name=\"has_tariff\"]')");
                hasTariffCheckbox.click();
                hasTariffCheckbox.click();
                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' checkbox kliklendi JS-ile tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' tapilmadi");
            }
            try {
                WebElement hasTariffCheckbox = (WebElement) ((JavascriptExecutor) driver)
                        .executeScript("return document.querySelector('input[name=\"has_tariff\"]')");
                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' checkbox kliklendi JS-ile tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Tarif paketindən kənar (kredit köçürməsi)' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
                System.out.println("'Müqavilə/Hesab faktura nömrəsi");
            } catch (TimeoutException e) {
                System.out.println("'Müqavilə/Hesab faktura nömrəsi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameText()));
                System.out.println("'Benefisiarın adı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benefisiarın adı' tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdiInput()));
                // Получаем его значение
                String value = option.getAttribute("value");

                // Проверяем
                if (value != null && !value.isEmpty()) {
                    System.out.println("'Teshkilatin adi' texti tapildi" + value);
                } else {
                    System.out.println("'Teshkilatin adi' texti tapilmadi");
                }
            } catch (TimeoutException e) {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

                System.out.println("'Ödənişin təyinatı' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödənişin təyinatı' tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
                System.out.println("'Əlavələr' tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Əlavələr' tapilmadi");
            }
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
                //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
                System.out.println("'Şablon kimi yadda saxla' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
            }
            // 12. Проверка кнопки "Davam et"
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
                System.out.println("'Davam et' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Davam et' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariText()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
            // 6. Работа с полем "Məbləğ"
        }
        // 5. Работа с дропдауном "Komissiya hesabı"
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdowns());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            // Берём список всех счетов
            List<WebElement> accounts = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account : accounts) {
                String accountText = account.getText();
                System.out.println("Account: " + accountText);

                // Проверяем, что это именно AZN-счёт
                if (accountText.contains("₼")) {
                    // Извлекаем баланс
                    String balanceText = accountText.replaceAll("[^0-9,.]", "").replace(",", ".");
                    if (!balanceText.isEmpty()) {
                        double balance = Double.parseDouble(balanceText);
                        if (balance > 0) {
                            account.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("Hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown acilmadi");
        }

        // 6. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' введено yazildi  Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }
        // 7. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuDropdown()));
            System.out.println("'Ödəniş prosesi növü' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
        }
        try {
            List<WebElement> dropdowns = driver.findElements(
                    common.getAllDropdowns());
            Thread.sleep(1000);
            WebElement dropdown2 = dropdowns.get(2);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown2);

            dropdown2.click();

            driver.findElement(common.getOdenishProsesiNovuOptionAzips()).click();
            System.out.println("Sechildi 'Ödəniş prosesi növü' = Təcili(AZİPS)");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' dropdown acilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMushteriTipiText()));
            System.out.println("'Müştəri tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Müştəri tipi' texti tapilmadi");
        }
        // --- 8. Дропдаун "Müştəri tipi" (четвёртый дропдаун) ---
        try {
            List<WebElement> dropdowns = driver.findElements(common.getMushteriTipiDropdown());
            Thread.sleep(1000);
            WebElement dropdown3 = dropdowns.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown3);

            dropdown3.click();

            driver.findElement(common.getHuquqiShehs()).click();
            System.out.println("'Mushteri tipi' = Hüquqi şəxs");

        } catch (TimeoutException e) {
            System.out.println("⚠'Müştəri tipi' dropdown acilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
            System.out.println("'Benefisiar bankın kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
        }
        // ищем кнопку-иконку, которая находится рядом с текстом "Benefisiar bankın kodu"
        try {
            WebElement icon = driver.findElement(common.getBeneficiarBankKoduIcon());

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", icon);
            Thread.sleep(500);

            icon.click();
            System.out.println("'Benefisiar bankın kodu' icon basildi");
        } catch (Exception e) {
            System.out.println("Icona basanda sehv cixdi: " + e.getMessage());
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduAdiText()));
            System.out.println("'Benefsiar bankın kodu və adı' yazi gorundu");
        } catch (TimeoutException e) {
            System.out.println("'Benefsiar bankın kodu və adı' yazi gorunmedi");
        }
        try {
            WebElement axtarBankInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAxtarBankiInput()));
            axtarBankInput.sendKeys("Paşa");
            System.out.println("'Banki axtar' inputu tapildi. Ve Pasha bank yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Banki axtar' inputu tapilmadi. Ve Pasha bank yazilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiaBankOptionPasha()));
            option.click();
            System.out.println("'Pasha Bank ASC' secildi");
        } catch (TimeoutException e) {
            System.out.println("'Pasha Bank ASC' secilmedi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
            System.out.println("'Benefisiar bankın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın adı' tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Beneficiar bankin adi' texti tapildi" + value);
            } else {
                System.out.println("'Beneficiar bankin adi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarHesabNomresiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi" + value);
            } else {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapilmadi");
            }
        } catch (TimeoutException e)

        {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement checkbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[name=\"self\"]')");
            checkbox.click();
            checkbox.click();
            System.out.println("'self' checkbox kliklendi JS-ile");
        } catch (TimeoutException e) {
            System.out.println("'Checkbox' tapilmadi");
        }
        Thread.sleep(5000);
        try {
            WebElement voenInput = wait.until(ExpectedConditions.elementToBeClickable(common.getVoenInput()));
            voenInput.sendKeys("1401748081");
            System.out.println("'VOEN input' tapildi ve yazildi");
        } catch (TimeoutException e) {
            System.out.println("'VOEN input' tapilmadi ve yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameInput()));
            System.out.println("'Benefisiarın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın adı' tapilmadi");
        }
        Thread.sleep(2000);
        try {
            WebElement beneficiarNameInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiariName()));
            beneficiarNameInput.sendKeys("Test");
            System.out.println("'Beneficiarin adi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarHesabNomresiText()));
            System.out.println("'Benefisiarın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın hesab nömrəsi' tapilmadi");
        }
        try {
            WebElement beneficiarhesabNomresiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBeneficiarHesabNomresiInput()));
            beneficiarhesabNomresiInput.sendKeys("AZ15PAHA40060AZNHC0190029832");
            System.out.println("'Beneficiarin hesab nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin hesab nomresi' yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
            System.out.println("'Təyinat və əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        } catch (TimeoutException e) {
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        }
        try {
            WebElement contractNomresi = wait.until(ExpectedConditions.elementToBeClickable(common.getContractNumberInpu()));
            contractNomresi.sendKeys("AZ31");
            System.out.println("'Beneficiarin muqavile nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin muqavile nomresi' yazilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

            System.out.println("'Ödənişin təyinatı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' tapilmadi");
        }
        try {
            WebElement contractNomresi = wait.until(ExpectedConditions.elementToBeClickable(common.getOdenishTeyinatiInput()));
            contractNomresi.sendKeys("Test");
            System.out.println("'Ödənişin təyinatı' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' yazilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
            System.out.println("'Əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Əlavələr' tapilmadi");
        }
        try {
            // 1. Ждём, пока родительский блок с текстом "Əlavələr" станет видимым
            WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
            //WebElement parentBlock = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerDOM()));

            // 2. Находим кнопку внутри этого блока
            //WebElement uploadButton = parentBlock.findElement(By.xpath(".//button[contains(@class,'MuiIconButton-root')]"));
            WebElement uploadButton = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerUploadButton()));
            // Скроллим к кнопке и кликаем
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", uploadButton);
            Thread.sleep(500); // небольшая пауза, чтобы DOM успел отрисоваться
            uploadButton.click();
            Thread.sleep(1000); // ждём появления диалога Windows

            // 3. Используем Robot для вставки пути к файлу
            String filePath = "C:\\Users\\narmin.ramazanova\\Pictures\\Screenshots\\nnn.png";
            Robot robot = new Robot();
            robot.setAutoDelay(200);

            // Копируем путь в буфер обмена
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Ctrl + V
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            // Enter
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            System.out.println("File upload oldu Robot");

        } catch (Exception e) {
            System.out.println("File upload olmadi: " + e.getMessage());
        }

        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
            //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButtonu())).click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }

        Thread.sleep(6000);
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestigi())));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTipi())));
            System.out.println("'Odenishin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin tipi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdnishinTarixi())));
            System.out.println("'Odenishin tarixi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin tarixi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexaricH())));
            System.out.println("'Comissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Comissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getMeblex())));
            System.out.println("'Meblex' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Meblex' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getKomisia())));
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getOdenishProssesi())));
            System.out.println("'Odenishin processi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenishin processi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenefisiarBAdı())));
            System.out.println("'Benificiari bank adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiari bank adi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenefsiarBHesabNömrəsi())));
            System.out.println("'Benificiari bank hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiari bank hesab nomresi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBenAdi())));
            System.out.println("'Benificiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiarin adi' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getBeneficVOEN())));
            System.out.println("'Benificiarin VOEN-i' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiarin VOEN-i' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabB())));
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getTeyinatOlkeDaxili())));
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getElavelerOlkeDaxili())));
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            wait.until((ExpectedConditions.visibilityOfElementLocated(common.getShablonOlkeDaxili())));
            System.out.println("'Shablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon kimi yadda saxla' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getImzayaGonderButton()));
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            WebElement qeriQayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButton()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)", qeriQayit);
            qeriQayit.click();
            System.out.println("'İmzaya göndər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzaya göndər' texti tapilmadi");
        }
        try {
            WebElement backButton = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", backButton);
            wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
            System.out.println("'Qeri qayit' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' button basilmadi");
        }
        Thread.sleep(6000);
        // 7. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishProsesiNovuText()));
            System.out.println("'Ödəniş prosesi növü' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş prosesi növü' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankKoduText()));
            System.out.println("'Benefisiar bankın kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın kodu' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankAdiText()));
            System.out.println("'Benefisiar bankın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın adı' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarBankHesabText()));
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiar bankın hesab nömrəsi' tapilmadi");
        }

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarCheckbox()));
            ((JavascriptExecutor) driver).executeScript("argumen[0].scrollIntoView(true)");
            System.out.println("'Checkbox' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Checkbox' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficVOEN()));
            System.out.println("'Benefisiarın VÖEN-i' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın VÖEN-i' tapilmadi");

        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinataElaveText()));
            System.out.println("'Təyinat və əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Təyinat və əlavələr' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getContractNumberText()));
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        } catch (TimeoutException e) {
            System.out.println("'Müqavilə/Hesab faktura nömrəsi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarNameText()));
            System.out.println("'Benefisiarın adı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benefisiarın adı' tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Teshkilatin adi' texti tapildi" + value);
            } else {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishTeyinatiText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);

            System.out.println("'Ödənişin təyinatı' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödənişin təyinatı' tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerText()));
            System.out.println("'Əlavələr' tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Əlavələr' tapilmadi");
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonButton()));
            //  ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", template);
            System.out.println("'Şablon kimi yadda saxla' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Şablon kimi yadda saxla' texti tapilmadi");
        }
        // 12. Проверка кнопки "Davam et"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getDavamEtButtonu()));
            System.out.println("'Davam et' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariText()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtButtonu())).click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }
        try {
            wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonu())).click();
            System.out.println("'İmzala' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'İmzala' button basilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }

    @Test
    @DisplayName("Xarici valyutada kocurmeler rubl.")
    public void checkInternationalTransfersRUBL() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getForeignRransfersButton())).click();
            System.out.println("'Xarici valyutada' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Xarici valyutada' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsXaric());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (USD/EUR с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("$") || accountText.contains("€")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("$") ? "$" : "€")
                            + " | Баланс: " + balance);

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 USD/EUR tapildi. Davam edirik xarici kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 USD/EUR). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
                System.out.println("'1' yazildi Məbləğe");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' tapilmadi");
            }

            // 6. Проверка текста "Ümumi detallar"
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }

            // 7. Проверка текста "Beneficiarin Olkesi"
            try {
                Thread.sleep(2000);
                WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
                System.out.println("'Beneficiarin Olkesi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
                option.click();
                System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
                option.click();
                System.out.println("'Beneficiar bankin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiar bankin adi' texti tapilmadi");
            }
            try {
                WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
                System.out.println("'Beneficiar bankin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiar bankin adi' texti tapilmadi");
            }
            try {
                WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
                System.out.println("'Beneficiarin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiarin adi' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Beneficiarin Unvani' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiarin Unvani' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenINN()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Beneficiarin INN-ni' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiarin INN-ni' texti tapilmadi");
            }
            try {
                WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenKPP()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
                System.out.println("'Beneficiarin KPP' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiarin KPP' texti tapilmadi");
            }
            try {
                WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
                System.out.println("'Teyinat ve elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Teyinat ve elaveler' texti tapilmadi");
            }
            try {
                WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
                System.out.println("'Avans odenishi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Avans odenishi' texti tapilmadi");
            }
            try {
                WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
                System.out.println("'Muqavile nomresi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Muqavile nomresi' texti tapilmadi");
            }
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
                System.out.println("'Odenish teyinati' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Odenish teyinati' texti tapilmadi");
            }
            try {
                WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
                System.out.println("'Elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Elaveler' texti tapilmadi");
            }
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }
        else{
            System.out.println("Hesab tapilmadi");
        }

        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsXaric());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }

        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin Olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
        }

        // 8. Работа с дропдауном "Beneficiarin Olkesi"
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsXaric());
            Thread.sleep(1000);

            WebElement dropdown2 = dropdowns.get(2);
            dropdown2.click();

            WebElement input = driver.findElement(By.xpath("//div[contains(@class,'css-tebcq8')]//input"));
            input.sendKeys("Rusiya");
            input.sendKeys(Keys.ENTER);

            System.out.println("Rusiya yazildi Beneficiarin olkesine");

        } catch (TimeoutException e) {
            System.out.println("Rusiya yazilmadi beneficiarin olkesine");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
            option.click();
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
        }
        // 1. Клик по кнопке, чтобы открыть окно
        // Ищем все кнопки
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//button[contains(@class,'MuiIconButton-root')]")
                )
        );

// Проверяем, что список не пустой
        if (!buttons.isEmpty()) {
            // Допустим, тебе нужна 2-я кнопка (индекс 1)
            WebElement openWindowButton = buttons.get(2);
            wait.until(ExpectedConditions.elementToBeClickable(openWindowButton)).click();
            System.out.println("Окно открыто через кнопку №2");
        } else {
            System.out.println("Кнопки не найдены");
        }

// 2. Ждём появления элемента с нужным текстом
        By bankLocator = By.xpath("//p[contains(text(),\"JSC 'AB FINANCE BANK' MOSCOW\")]");
        WebElement bankElement = wait.until(ExpectedConditions.visibilityOfElementLocated(bankLocator));

// 3. Скроллим к элементу и кликаем
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankElement);
        bankElement.click();
        System.out.println("Выбран банк: JSC 'AB FINANCE BANK' MOSCOW");
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
            option.click();
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankinHesabNomresiInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresiInput);
            bBHesabNomresiInput.sendKeys("AZ43NICB02209824400004R40160");
            System.out.println("'Beneficiar bankin hesab nomresi' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiar bankin hesab nomresi' input dolmadi");
        }
        Thread.sleep(2000);
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bBAdiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenAdiXaricInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdiInput);
            bBAdiInput.sendKeys("Тест");
            System.out.println("'Beneficiarin adi' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin adi' input dolmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Unvani' texti tapilmadi");
        }
        try {
            WebElement bBAdiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenUnvaniInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdiInput);
            bBAdiInput.sendKeys("РОССИЯ, РТ, ЕЛАБУЖСКИЙ Р-Н, УЛ. Ш-2 ТЕР-Я ОЭЗ");
            System.out.println("'Beneficiarin unvani' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin unvani' input dolmadi");
        }
        Thread.sleep(5000);

        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin INN-ni' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin INN-ni' texti tapilmadi");
        }
        try {
            WebElement bINNInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenINNInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bINNInput);
            bINNInput.sendKeys("1646030731");
            System.out.println("'Beneficiarin INN-ni' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin INN-ni' input dolmadi");
        }
        Thread.sleep(5000);
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Beneficiarin KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin KPP' texti tapilmadi");
        }
        try {
            WebElement bKPPInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenKPPInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPPInput);
            bKPPInput.sendKeys("164601001");
            System.out.println("'Beneficiarin KPP' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin KPP' input dolmadi");
        }
        try {
            WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
            System.out.println("'Avans odenishi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Avans odenishi' texti tapilmadi");
        }
        try {
            WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
            System.out.println("'Muqavile nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Muqavile nomresi' texti tapilmadi");
        }
        try {
            WebElement muqavileInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMuqavileNomresiInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavileInput);
            muqavileInput.sendKeys("123");
            System.out.println("'Muqavile nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Muqavile nomresi' yazilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenish teyinati' texti tapilmadi");
        }
        try { // Находим элемент через JavaScript (надёжно для React / MUI)
            WebElement antDesignCheckbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[aria-label=\"ant design\"]')");
            antDesignCheckbox.click();
            System.out.println("'ant design' checkbox kliklendi (JS)");
        }catch(TimeoutException e){
            System.out.println("Checkbox tapilmadi");
        }try {
            WebElement gomrukCodu = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getGomrukkoduText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", gomrukCodu);
            System.out.println("'Gomruk kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Gomruk kodu' texti tapilmadi");
        }
        try { // Находим элемент через JavaScript (надёжно для React / MUI)
            WebElement antDesignCheckbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[aria-label=\"ant design\"]')");
            antDesignCheckbox.click();
            System.out.println("'ant design' checkbox kliklendi (JS)");
        }catch(TimeoutException e){
            System.out.println("Checkbox tapilmadi");
        }
        try {
            WebElement odenishinTeyinatiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getTextareaLocator()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinatiInput);
            odenishinTeyinatiInput.sendKeys("164");
            System.out.println("'Odenish teyinati' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Odenish teyinati' input dolmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            // 1. Ждём, пока родительский блок с текстом "Əlavələr" станет видимым
            WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
            //WebElement parentBlock = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerDOM()));

            // 2. Находим кнопку внутри этого блока
            //WebElement uploadButton = parentBlock.findElement(By.xpath(".//button[contains(@class,'MuiIconButton-root')]"));
            WebElement uploadButton = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerUploadButton()));
            // Скроллим к кнопке и кликаем
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", uploadButton);
            Thread.sleep(500); // небольшая пауза, чтобы DOM успел отрисоваться
            uploadButton.click();
            Thread.sleep(1000); // ждём появления диалога Windows

            // 3. Используем Robot для вставки пути к файлу
            String filePath = "C:\\Users\\narmin.ramazanova\\Pictures\\Screenshots\\nnn.png";
            Robot robot = new Robot();
            robot.setAutoDelay(200);

            // Копируем путь в буфер обмена
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Ctrl + V
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            // Enter
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            System.out.println("File upload oldu Robot");

        } catch (Exception e) {
            System.out.println("File upload olmadi: " + e.getMessage());
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            WebElement kocurmeTipi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kocurmeTipi);
            System.out.println("'Kocurme tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Kocurme tipi' texti tapilmadi");
        }
        try {
            WebElement tarix = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tarix);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Tarix' texti tapilmadi");
        }
        try {
            WebElement mexaricHesabi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexaricHesabi);
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement komissiyaMexaric = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyamexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiyaMexaric);
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mebleg' texti tapilmadi");
        }
        try {
            WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenOlkesiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin olkesi' texti tapilmadi");
        }
        try {
            WebElement swift = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankSWIFT()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", swift);
            System.out.println("'Swift' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Swift' texti tapilmadi");
        }
        try {
            WebElement bankinAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin adi' texti tapilmadi");
        }
        try {
            WebElement alan = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alan);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bankAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin adi' texti tapilmadi");
        }
        try {
            WebElement bankinUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinUnvani);
            System.out.println("'Bankin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin Unvani' texti tapilmadi");
        }
        try {
            WebElement INN = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", INN);
            System.out.println("'Bankin INN' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin INN' texti tapilmadi");
        }
        try {
            WebElement KPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", KPP);
            System.out.println("'KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''KPP' texti tapilmadi");
        }
        try {
            WebElement teyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinat);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Teyinat' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Elaveler' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Qeri qayit' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin Olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
            option.click();
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
            option.click();
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin Unvani' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin INN-ni' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin INN-ni' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Beneficiarin KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin KPP' texti tapilmadi");
        }
        try {
            WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
            System.out.println("'Avans odenishi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Avans odenishi' texti tapilmadi");
        }
        try {
            WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
            System.out.println("'Muqavile nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Muqavile nomresi' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Odenish teyinati' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Elaveler' texti tapilmadi");
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        try {
            WebElement kocurmeTipi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kocurmeTipi);
            System.out.println("'Kocurme tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Kocurme tipi' texti tapilmadi");
        }
        try {
            WebElement tarix = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tarix);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Tarix' texti tapilmadi");
        }
        try {
            WebElement mexaricHesabi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexaricHesabi);
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement komissiyaMexaric = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyamexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiyaMexaric);
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mebleg' texti tapilmadi");
        }
        try {
            WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya' texti tapilmadi");
        }
        try {
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenOlkesiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin olkesi' texti tapilmadi");
        }
        try {
            WebElement swift = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankSWIFT()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", swift);
            System.out.println("'Swift' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Swift' texti tapilmadi");
        }
        try {
            WebElement bankinAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin adi' texti tapilmadi");
        }
        try {
            WebElement alan = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alan);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bankAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin adi' texti tapilmadi");
        }
        try {
            WebElement bankinUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinUnvani);
            System.out.println("'Bankin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin Unvani' texti tapilmadi");
        }
        try {
            WebElement INN = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", INN);
            System.out.println("'Bankin INN' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin INN' texti tapilmadi");
        }
        try {
            WebElement KPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", KPP);
            System.out.println("'KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''KPP' texti tapilmadi");
        }
        try {
            WebElement teyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinat);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Teyinat' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Elaveler' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }
    @Test
    @DisplayName("Xarici valyutada kocurmeler dollar.")
    public void checkInternationalTransfersDOLLAR() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getForeignRransfersButton())).click();
            System.out.println("'Xarici valyutada' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Xarici valyutada' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsXaric());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (USD/EUR с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("$") || accountText.contains("€")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("$") ? "$" : "€")
                            + " | Баланс: " + balance);

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 USD/EUR tapildi. Davam edirik xarici kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 USD/EUR). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
                System.out.println("'1' yazildi Məbləğe");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' tapilmadi");
            }

            // 6. Проверка текста "Ümumi detallar"
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }

            // 7. Проверка текста "Beneficiarin Olkesi"
            try {
                Thread.sleep(2000);
                WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
                System.out.println("'Beneficiarin Olkesi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
                option.click();
                System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
                option.click();
                System.out.println("'Beneficiar bankin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar bankin adi' texti tapilmadi");
            }
            try {
                WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
                System.out.println("'Beneficiar bankin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar bankin adi' texti tapilmadi");
            }
            try {
                WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
                System.out.println("'Beneficiarin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin adi' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Beneficiarin Unvani' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin Unvani' texti tapilmadi");
            }
            try {
                WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
                System.out.println("'Teyinat ve elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Teyinat ve elaveler' texti tapilmadi");
            }
            try {
                WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
                System.out.println("'Avans odenishi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Avans odenishi' texti tapilmadi");
            }
            try {
                WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
                System.out.println("'Muqavile nomresi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Muqavile nomresi' texti tapilmadi");
            }
            try {
                WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
                System.out.println("'Odenish teyinati' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Odenish teyinati' texti tapilmadi");
            }
            try {
                WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
                System.out.println("'Elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Elaveler' texti tapilmadi");
            }
            try {
                WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }

        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsXaric());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }

        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin Olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
        }

        // 8. Работа с дропдауном "Beneficiarin Olkesi"
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsXaric());
            Thread.sleep(1000);

            WebElement dropdown2 = dropdowns.get(2);
            dropdown2.click();

            WebElement input = driver.findElement(By.xpath("//div[contains(@class,'css-tebcq8')]//input"));
            input.sendKeys("Türkiyə");
            input.sendKeys(Keys.ENTER);

            System.out.println("Turkiye yazildi Beneficiarin olkesine");

        } catch (TimeoutException e) {
            System.out.println("Turkiye yazilmadi beneficiarin olkesine");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
            option.click();
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
        }
        // 1. Клик по кнопке, чтобы открыть окно
        // Ищем все кнопки
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//button[contains(@class,'MuiIconButton-root')]")
                )
        );

// Проверяем, что список не пустой
        if (!buttons.isEmpty()) {
            // Допустим, тебе нужна 2-я кнопка (индекс 1)
            WebElement openWindowButton = buttons.get(2);
            wait.until(ExpectedConditions.elementToBeClickable(openWindowButton)).click();
            System.out.println("Окно открыто через кнопку №2");
        } else {
            System.out.println("Кнопки не найдены");
        }

// 2. Ждём появления элемента с нужным текстом
        By bankLocator = By.xpath("//p[contains(text(),\"ALI ALPAY MENKUL DEGERLER\")]");
        WebElement bankElement = wait.until(ExpectedConditions.visibilityOfElementLocated(bankLocator));

// 3. Скроллим к элементу и кликаем
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankElement);
        bankElement.click();
        System.out.println("Выбран банк:  'ALI ALPAY MENKUL DEGERLER");
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
            option.click();
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankinHesabNomresiInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresiInput);
            bBHesabNomresiInput.sendKeys("TR470021100000074848900001");
            System.out.println("'Beneficiar bankin hesab nomresi' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiar bankin hesab nomresi' input dolmadi");
        }
        Thread.sleep(2000);
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bBAdiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenAdiXaricInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdiInput);
            bBAdiInput.sendKeys("GLOBAL CENTURY LIMITED");
            System.out.println("'Beneficiarin adi' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin adi' input dolmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Unvani' texti tapilmadi");
        }
        try {
            WebElement bBAdiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getBenUnvaniInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdiInput);
            bBAdiInput.sendKeys("Test");
            System.out.println("'Beneficiarin unvani' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Beneficiarin unvani' input dolmadi");
        }
        Thread.sleep(5000);

        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin INN-ni' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin INN-ni' texti tapilmadi");
        }
        try {
            WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
            System.out.println("'Avans odenishi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Avans odenishi' texti tapilmadi");
        }
        try { // Находим элемент через JavaScript (надёжно для React / MUI)
            WebElement antDesignCheckbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[aria-label=\"ant design\"]')");
            antDesignCheckbox.click();
            System.out.println("'ant design' checkbox kliklendi (JS)");
        }catch(TimeoutException e){
            System.out.println("Checkbox tapilmadi");
        }
        try {
            WebElement gomrukCodu = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getGomrukkoduText()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", gomrukCodu);
            System.out.println("'Gomruk kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Gomruk kodu' texti tapilmadi");
        }
        try { // Находим элемент через JavaScript (надёжно для React / MUI)
            WebElement antDesignCheckbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[aria-label=\"ant design\"]')");
            antDesignCheckbox.click();
            System.out.println("'ant design' checkbox kliklendi (JS)");
        }catch(TimeoutException e){
            System.out.println("Checkbox tapilmadi");
        }
        try {
            WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
            System.out.println("'Muqavile nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Muqavile nomresi' texti tapilmadi");
        }
        try {
            WebElement muqavileInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMuqavileNomresiInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavileInput);
            muqavileInput.sendKeys("123");
            System.out.println("'Muqavile nomresi' yazildi");
        } catch (TimeoutException e) {
            System.out.println("'Muqavile nomresi' yazilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenish teyinati' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinatiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getTextareaLocator()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinatiInput);
            odenishinTeyinatiInput.sendKeys("164");
            System.out.println("'Odenish teyinati' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Odenish teyinati' input dolmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Elaveler' texti tapilmadi");
        }
        try {
            // 1. Ждём, пока родительский блок с текстом "Əlavələr" станет видимым
            WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
            //WebElement parentBlock = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerDOM()));

            // 2. Находим кнопку внутри этого блока
            //WebElement uploadButton = parentBlock.findElement(By.xpath(".//button[contains(@class,'MuiIconButton-root')]"));
            WebElement uploadButton = wait5.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerUploadButton()));
            // Скроллим к кнопке и кликаем
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", uploadButton);
            Thread.sleep(500); // небольшая пауза, чтобы DOM успел отрисоваться
            uploadButton.click();
            Thread.sleep(1000); // ждём появления диалога Windows

            // 3. Используем Robot для вставки пути к файлу
            String filePath = "C:\\Users\\narmin.ramazanova\\Pictures\\Screenshots\\nnn.png";
            Robot robot = new Robot();
            robot.setAutoDelay(200);

            // Копируем путь в буфер обмена
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Ctrl + V
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            // Enter
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            System.out.println("File upload oldu Robot");

        } catch (Exception e) {
            System.out.println("File upload olmadi: " + e.getMessage());
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            WebElement kocurmeTipi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kocurmeTipi);
            System.out.println("'Kocurme tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Kocurme tipi' texti tapilmadi");
        }
        try {
            WebElement tarix = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tarix);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Tarix' texti tapilmadi");
        }
        try {
            WebElement mexaricHesabi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexaricHesabi);
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement komissiyaMexaric = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyamexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiyaMexaric);
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mebleg' texti tapilmadi");
        }
        try {
            WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya' texti tapilmadi");
        }
        try {
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenOlkesiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin olkesi' texti tapilmadi");
        }
        try {
            WebElement swift = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankSWIFT()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", swift);
            System.out.println("'Swift' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Swift' texti tapilmadi");
        }
        try {
            WebElement bankinAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin adi' texti tapilmadi");
        }
        try {
            WebElement alan = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alan);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bankAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin adi' texti tapilmadi");
        }
        try {
            WebElement bankinUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinUnvani);
            System.out.println("'Bankin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin Unvani' texti tapilmadi");
        }
        try {
            WebElement INN = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", INN);
            System.out.println("'Bankin INN' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin INN' texti tapilmadi");
        }
        try {
            WebElement KPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", KPP);
            System.out.println("'KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'KPP' texti tapilmadi");
        }
        try {
            WebElement teyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinat);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin Olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Olkesi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınSwiftKodu()));
            option.click();
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar Bankin Swift kodu' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(common.getBenBankınAdı()));
            option.click();
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin Unvani' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenINN()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin INN-ni' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin INN-ni' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenKPP()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Beneficiarin KPP' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin KPP' texti tapilmadi");
        }
        try {
            WebElement teyyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyyinat);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement avansOdenishi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAvansOdenishi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", avansOdenishi);
            System.out.println("'Avans odenishi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Avans odenishi' texti tapilmadi");
        }
        try {
            WebElement muqavile = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMuqavileNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", muqavile);
            System.out.println("'Muqavile nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Muqavile nomresi' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Odenish teyinati' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElaveler()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Davam et' button basilmadi");
        }
        try {
            WebElement kocurmeTipi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kocurmeTipi);
            System.out.println("'Kocurme tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurme tipi' texti tapilmadi");
        }
        try {
            WebElement tarix = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tarix);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Tarix' texti tapilmadi");
        }
        try {
            WebElement mexaricHesabi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mexaricHesabi);
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement komissiyaMexaric = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyamexaricHesabiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiyaMexaric);
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement mebleg = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mebleg);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement komissiya = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", komissiya);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenOlkesiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiarin olkesi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiarin olkesi' texti tapilmadi");
        }
        try {
            WebElement swift = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankSWIFT()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", swift);
            System.out.println("'Swift' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Swift' texti tapilmadi");
        }
        try {
            WebElement bankinAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbBankinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Bankin adi' texti tapilmadi");
        }
        try {
            WebElement alan = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHesabXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alan);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bankAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbAdiXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankAdi);
            System.out.println("'Bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin adi' texti tapilmadi");
        }
        try {
            WebElement bankinUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getbUnvani()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankinUnvani);
            System.out.println("'Bankin Unvani' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Bankin Unvani' texti tapilmadi");
        }
        try {
            WebElement teyinat = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", teyinat);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement elaveler = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getElavelerXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elaveler);
            System.out.println("'Elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Elaveler' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }


    @Test
    @DisplayName("Budce kocurmeler.")
    public void checkBudceTransfers() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getBudceKocurmeler())).click();
            System.out.println("'Budce' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Budce' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsXaric());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik budce kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
                System.out.println("'Mebleg' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }

            // 6. Проверка текста "Ümumi detallar"
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }

            // 7. Проверка текста "Beneficiarin Olkesi"
            try {
                Thread.sleep(2000);
                WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBüdcəHesabınınNömrəsi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
                System.out.println("'Budce hesab nomresi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Budce hesab nomresi' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdi()));
                option.click();
                System.out.println("'Teshkilatin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENi()));
                option.click();
                System.out.println("'Teshkilatin VOEN-i' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Teshkilatin VOEN-i' texti tapilmadi");
            }
            try {
                WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSeviyeKodu()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
                System.out.println("'Seviye kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Seviye kodu' texti tapilmadi");
            }
            try {
                WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinKodu()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
                System.out.println("'Tesnifat kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Tesnifat kodu' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdi()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Tesnifat adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Tesnifat adi' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerBudce()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Teyinat ve elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Teyinat ve elaveler' texti tapilmadi");
            }
            try {
                WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsXaric());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }// 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getAmountInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBüdcəHesabınınNömrəsi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Budce hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Budce hesab nomresi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.elementToBeClickable(common.getBudceHesabNomresiInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            benOlkesi.sendKeys("AZ76CTRE00000000000002968505");
            System.out.println("'Budce hesab nomresi' dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("'Budce hesab nomresi' dolduruldu");
        }
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsBudce());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(2);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));
            boolean found = false;
            for (WebElement option : accounts2) {
                String text = option.getText().trim();
                System.out.println("Opciya tapildi: " + text);
                if (text.contains("7 - Depozit və tapşırıqlar (mərkəzi)")) {
                    option.click();
                    System.out.println("Seviye kodu secildi: " + text);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Opciya tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("Seviye kodu secilmedi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdi()));
            System.out.println("'Teshkilatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

        // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Teshkilatin adi' texti tapildi" + value);
            } else {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENi()));
            option.click();
            System.out.println("'Teshkilatin VOEN-i' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Teshkilatin VOEN-i' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Teshkilatin adi' texti tapildi" + value);
            } else {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSeviyeKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Seviye kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Seviye kodu' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Tesnifat kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifat kodu' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdiInput()));
            // Получаем его значение
            String value = option.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Teshkilatin adi' texti tapildi" + value);
            } else {
                System.out.println("'Teshkilatin adi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifat adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifat adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        // 1. Клик по кнопке, чтобы открыть окно
        // Ищем все кнопки
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//button[contains(@class,'MuiIconButton-root')]")
                )
        );
        // Проверяем, что список не пустой
        if (!buttons.isEmpty()) {
            // Допустим, тебе нужна 2-я кнопка (индекс 1)
            WebElement openWindowButton = buttons.get(2);
            wait.until(ExpectedConditions.elementToBeClickable(openWindowButton)).click();
            System.out.println("Окно открыто через кнопку №2");
        } else {
            System.out.println("Buttonlar tapilmadi");
        }
        // 2. Ждём появления элемента с нужным текстом
        By bankLocator = By.xpath("//p[contains(text(),'124210')]");
        WebElement bankElement = wait.until(ExpectedConditions.visibilityOfElementLocated(bankLocator));

// 3. Скроллим к элементу и кликаем
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bankElement);
        bankElement.click();
        System.out.println("124210 yazildi");
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Odenish teyinati' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinatiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getTextareaLocator()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinatiInput);
            odenishinTeyinatiInput.sendKeys("Test");
            System.out.println("'Odenish teyinati' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Odenish teyinati' input dolmadi");
        }
        try {
            WebElement shablon = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shablon);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);


        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiBudce()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeninTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiBudce()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexHesabi()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBudceHesabinNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Budce hesabin nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Budce hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teshkilatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teshkilatin VOEN-i' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin VOEN-i' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSəviyyəKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Seviye kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Seviye kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifatin kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifatin kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifatin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Qeri qayit' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAmountInput()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarTexti()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBüdcəHesabınınNömrəsi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Budce hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Budce hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdi()));
            option.click();
            System.out.println("'Teshkilatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENi()));
            option.click();
            System.out.println("'Teshkilatin VOEN-i' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin VOEN-i' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSeviyeKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Seviye kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Seviye kodu' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Tesnifat kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Tesnifat kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifat adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifat adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiBudce()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeninTipi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiBudce()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexHesabi()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBudceHesabinNomresi()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Budce hesabin nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Budce hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinAdiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teshkilatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeshkilatinVOENiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teshkilatin VOEN-i' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teshkilatin VOEN-i' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSəviyyəKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Seviye kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Seviye kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatKodu()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifatin kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifatin kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTesnifatinAdiBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Tesnifatin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tesnifatin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }

    @Test
    @DisplayName("EDV kocurmeler.")
    public void checkEDVTransfers() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getEdvKocurmeler())).click();
            System.out.println("'EDV' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'EDV' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextXaric()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsEDV());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik budce kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextEDV()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegEDV()));
                System.out.println("'Mebleg' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }

            // 6. Проверка текста "Ümumi detallar"
            try {
                Thread.sleep(2000);
                WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarEDV()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
                System.out.println("'Ümumi detallar' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ümumi detallar' texti tapilmadi");
            }

            // 7. Проверка текста "Beneficiarin Olkesi"
            try {
                Thread.sleep(2000);
                WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinKoduEDV()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
                System.out.println("'Benificiar bankin kodu' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Benificiar bankin kodu' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankınAdı()));
                option.click();
                System.out.println("'Beneficiar bankin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiar bankin adi' texti tapilmadi");
            }
            try {
                WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresiEDV()));
                option.click();
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Beneficiar bankin hesab nomresi' texti tapilmadi");
            }
            try {
                WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENiEDV()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
                System.out.println("'Beneficiarin VOENi ' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin VOENi' texti tapilmadi");
            }
            try {
                WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiEDV()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
                System.out.println("'Beneficiarin adi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin adi' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresinputEDV2()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Beneficiarin bankin hesab nomresi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Beneficiarin bankin hesab nomresi' texti tapilmadi");
            }
            try {
                WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerBudce()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
                System.out.println("'Teyinat ve elaveler' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Teyinat ve elaveler' texti tapilmadi");
            }
            try {
                WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("''Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextEDV()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsEDV());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }// 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegEDV()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMeblegInput()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("1");
            System.out.println("'1' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiar bankin kodu"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinKoduEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
                          // Получаем его значение
                String value = benOlkesi.getAttribute("value");

                // Проверяем
                if (value != null && !value.isEmpty()) {
                    System.out.println("'Beneficiar bankin kodu' texti tapildi" + value);
                } else {
                    System.out.println("'Beneficiar bankin kodu' texti tapilmadi");
                }
        } catch (TimeoutException e) {
            System.out.println("'Benificiar bankin kodu' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinAdiInputEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            // Получаем его значение
            String value = benOlkesi.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Beneficiar bankin kodu' texti tapildi" + value);
            } else {
                System.out.println("'Beneficiar bankin kodu' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Benificiar bankin kodu' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresinputEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            // Получаем его значение
            String value = benOlkesi.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi" + value);
            } else {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Benificiar bankin hesab nomresi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresinputEDV2()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            // Получаем его значение
            String value = benOlkesi.getAttribute("value");

            // Проверяем
            if (value != null && !value.isEmpty()) {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi" + value);
            } else {
                System.out.println("'Beneficiar bankin hesab nomresi' texti tapilmadi");
            }
        } catch (TimeoutException e) {
            System.out.println("'Benificiar bankin hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.elementToBeClickable(common.getBenVOENiInputEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            bUnvani.sendKeys("1401748081");
            System.out.println("'VOENr' doldu");
        } catch (TimeoutException e) {
            System.out.println("'VOEN' doldu");
        }try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.elementToBeClickable(common.getBenAdiInputEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            bUnvani.sendKeys("Test");
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinati = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishinTayinati()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinati);
            System.out.println("'Odenish teyinati' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Odenish teyinati' texti tapilmadi");
        }
        try {
            WebElement odenishinTeyinatiInput = wait.until(ExpectedConditions.elementToBeClickable(common.getTextareaLocatorEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", odenishinTeyinatiInput);
            odenishinTeyinatiInput.sendKeys("Test");
            System.out.println("'Odenish teyinati' input dolduruldu");
        } catch (TimeoutException e) {
            System.out.println("Odenish teyinati' input dolmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeniBankinKoduEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeniBankinAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar banki adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankHesabNomresiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin VOENi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin VOENi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Qeri qayit' texti tapilmadi");
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextEDV()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegEDV()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }

        // 6. Проверка текста "Ümumi detallar"
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getUmumiDetallarEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Ümumi detallar' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ümumi detallar' texti tapilmadi");
        }

        // 7. Проверка текста "Beneficiarin Olkesi"
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinKoduEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Benificiar bankin kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Benificiar bankin kodu' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankınAdı()));
            option.click();
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin adi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresiEDV()));
            option.click();
            System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Beneficiar bankin hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Beneficiarin VOENi ' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin VOENi' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankinHesabNomresinputEDV2()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin bankin hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin bankin hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatVeElavelerBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat ve elaveler' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat ve elaveler' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonBudce()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        } Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeniBankinKoduEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin kodu' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin kodu' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeniBankinAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar banki adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenBankHesabNomresiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiar bankin hesab nomresi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiar bankin hesab nomresi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBenVOENEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin VOENi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin VOENi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getBeneficiarAdiEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Beneficiarin adi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Beneficiarin adi' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTeyinatEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Teyinat' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Teyinat' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }
    @Test
    @DisplayName("Konvertasiya ferdi mezenne.")
    public void checkKonvertaciyaTransfersFerdiMezenne() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getKonvertaciya())).click();
            System.out.println("'Konvertasiya' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Konvertasiya' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsEDV());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik budce kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getFerdiMezenneText()));
                System.out.println("'Ferdi mezenne' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ferdi mezenne' texti tapilmadi");
            }
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegKonvert()));
                System.out.println("'Mebleg' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexariHesabiKonvert()));
                System.out.println("'Komissiya meharic hesabi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Komissiya meharic hesabi' texti tapilmadi");
            }
            try {
                WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            // Находим элемент напрямую в DOM
            WebElement antDesignCheckbox = (WebElement) ((JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('input[aria-label=\"ant design\"]')");
            antDesignCheckbox.click();
            System.out.println("'ant design' checkbox kliklendi (через JS)");
        }catch (TimeoutException e) {
            System.out.println("'ant design' checkbox tapilmadi: + e.getMessage()");
        }
        try {
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Находим элемент через name (самый стабильный способ)
            WebElement customRateInput = wait1.until(
                    ExpectedConditions.elementToBeClickable(By.name("customerRate"))
            );

            // Прокручиваем к нему, если нужно
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", customRateInput);
            Thread.sleep(500);

            // Очищаем и вводим значение
            customRateInput.clear();
            customRateInput.sendKeys("1.2345");

            System.out.println("'Fərdi məzənnə' sahəsinə 1.2345 yazıldı");
        } catch (TimeoutException e) {
            System.out.println("'Fərdi məzənnə' input tapılmadı və ya kliklenmedi");
        } catch (Exception e) {
            System.out.println("Xəta baş verdi məzənnə yazarken: " + e.getMessage());
        }
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsKonvert());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("$")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance >= 0) {
                            account2.click();
                            System.out.println("Secildi Dollar-hesab balansla >= 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("Dollar-hesab balansla >= 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Alan hesab' acilmadi");
        }try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegEDV()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMeblegInputKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("2");
            System.out.println("'2' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }
        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsKonvert());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(2);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getValyutaKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Valyuta' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Valyuta' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMezenneKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Mezenne' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mezenne' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' texti tapilmadi");
        }try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegKonvert()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexariHesabiKonvert()));
            System.out.println("'Komissiya meharic hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya meharic hesabi' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }

        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getValyutaKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Valyuta' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Valyuta' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMezenneKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Mezenne' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mezenne' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }
    @Test
    @DisplayName("Konvertasiya.")
    public void checkKonvertaciyaTransfers() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement transferAndPaymentsButton = wait.until(ExpectedConditions.elementToBeClickable(common.getTransferAndPaymentButtonXaric()));
            transferAndPaymentsButton.click();
            System.out.println("'Köçürmə və ödənişlər' tapildi ve acildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' tapilmadi ve acilmadi");
        }
        // 2. Проверяем заголовок страницы
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTransferAndPaymentsTextXaric()));
            System.out.println("'Köçürmə və ödənişlər' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Köçürmə və ödənişlər' texti tapilmadi");
        }
        try {
            WebDriverWait withinBankTransfers = new WebDriverWait(driver, Duration.ofSeconds(10));
            withinBankTransfers.until(ExpectedConditions.visibilityOfElementLocated(common.getKonvertaciya())).click();
            System.out.println("'Konvertasiya' button basildi");
        } catch (TimeoutException e) {
            System.out.println("'Konvertasiya' button basilmadi");
        }
        // 4. Проверка текста "Ödəniş detalları"
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }

        // 2. Находим стрелку дропдауна и кликаем
        // 1. Открываем первый дропдаун (валюта перевода)
        List<WebElement> dropdowns0 = driver.findElements(common.getAllDropdownsEDV());
        WebElement dropdown0 = dropdowns0.get(0);
        dropdown0.click();
        System.out.println("Dropdown açıldı");

        // 2. Берём список счетов
        List<WebElement> accounts0 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

        boolean accountFound = false;

        // 3. Ищем подходящий счёт (AZN с балансом > 3)
        for (WebElement account : accounts0) {
            String accountText = account.getText().trim();
            System.out.println("Hesab tapildi: " + accountText);

            if (accountText.contains("₼")) {
                // Достаём последнее число из строки (баланс)
                String balanceText = "";
                Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText);
                while (matcher.find()) {
                    balanceText = matcher.group(1);
                }

                if (!balanceText.isEmpty()) {
                    double balance = Double.parseDouble(balanceText.replace(",", "."));
                    System.out.println("Valyuta: " + (accountText.contains("₼")
                            + " | Баланс: " + balance));

                    if (balance > 3) {
                        account.click();
                        accountFound = true;
                        System.out.println("Hesab >3 AZN tapildi. Davam edirik budce kocurmeni...");
                        break;
                    }
                }
            }
        }

        if (!accountFound) {
            System.out.println("Uygun hesab tapilmadi (>3 AZN). Esas sehifede sadece elementlere baxiriq...");
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
                System.out.println("'Ödəniş detalları' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Ödəniş detalları' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
                System.out.println("'Alan hesab' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Alan hesab' texti tapilmadi");
            }
            // 5. Работа с полем "Məbləğ"
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegKonvert()));
                System.out.println("'Mebleg' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Məbləğ' texti tapilmadi");
            }
            try {
                Thread.sleep(2000);
                WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexariHesabiKonvert()));
                System.out.println("'Komissiya meharic hesabi' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Komissiya meharic hesabi' texti tapilmadi");
            }
            try {
                WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
                System.out.println("'Shablon' texti tapildi");
            } catch (TimeoutException e) {
                System.out.println("'Shablon' texti tapilmadi");
            }
            return; // если счёт не нашли, дальше смысла нет
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsKonvert());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(1);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("$")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance >= 0) {
                            account2.click();
                            System.out.println("Secildi Dollar-hesab balansla >= 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("Dollar-hesab balansla >= 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Alan hesab' acilmadi");
        }try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegEDV()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.elementToBeClickable(common.getMeblegInputKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", amountInput);
            amountInput.clear();
            amountInput.sendKeys("2");
            System.out.println("'2' yazildi Məbləğe");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' tapilmadi");
        }
        // 4. Работа с дропдауном "Komissiya hesabı" (ищем AZN > 0)
        try {
            List<WebElement> dropdowns = driver.findElements(common.getAllDropdownsKonvert());
            Thread.sleep(1000);
            WebElement dropdown1 = dropdowns.get(2);
            dropdown1.click();

            List<WebElement> accounts2 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'menu')]//div[contains(@class,'option')]")));

            boolean accountFound1 = false;

            for (WebElement account2 : accounts2) {
                String accountText1 = account2.getText().trim();
                System.out.println("Account: " + accountText1);

                if (accountText1.contains("₼")) {
                    String balanceText1 = "";
                    Matcher matcher = Pattern.compile("(\\d+[.,]?\\d*)").matcher(accountText1);
                    while (matcher.find()) {
                        balanceText1 = matcher.group(1);
                    }

                    if (!balanceText1.isEmpty()) {
                        double balance = Double.parseDouble(balanceText1.replace(",", "."));
                        if (balance > 0) {
                            account2.click();
                            System.out.println("Secildi AZN-hesab balansla > 0: " + balance);
                            accountFound1 = true;
                            break;
                        }
                    }
                }
            }

            if (!accountFound1) {
                System.out.println("AZN-hesab balansla > 0 tapilmadi");
            }

        } catch (TimeoutException e) {
            System.out.println("Dropdown 'Komissiya hesabı' acilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getValyutaKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Valyuta' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Valyuta' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMezenneKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Mezenne' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mezenne' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement qayit = wait.until(ExpectedConditions.elementToBeClickable(common.getGeriQayitButtonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", qayit);
            qayit.click();
            System.out.println("'Qeri qayit' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Qeri qayit' texti tapilmadi");
        }try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getOdenishDetallariTextKonvert()));
            System.out.println("'Ödəniş detalları' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Ödəniş detalları' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        // 5. Работа с полем "Məbləğ"
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMeblegKonvert()));
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Məbləğ' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaMexariHesabiKonvert()));
            System.out.println("'Komissiya meharic hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya meharic hesabi' texti tapilmadi");
        }
        try {
            WebElement bKPP = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bKPP);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }

        try {
            WebElement davamEt = wait.until(ExpectedConditions.elementToBeClickable(common.getDavamEtXaric()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", davamEt);
            davamEt.click();
            System.out.println("'Davam et' button basildi");
        } catch (TimeoutException e) {
            System.out.println("''Davam et' button basilmadi");
        }
        Thread.sleep(6000);
        try {
            Thread.sleep(2000);
            WebElement amountInput = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getEmeliyyatinTestiqiEDV()));
            System.out.println("'Emeliyyatin testiqi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Emeliyyatin testiqi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement umumiDetallar = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKocurmeVeOdenishinTipiKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", umumiDetallar);
            System.out.println("'Kocurmenin tipi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Kocurmenin tipi' texti tapilmadi");
        }
        try {
            Thread.sleep(2000);
            WebElement benOlkesi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getTarixKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", benOlkesi);
            System.out.println("'Tarix' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Tarix' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMexaricHesabiEDV()));
            option.click();
            System.out.println("'Mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaninMexaricHeabiEDV()));
            option.click();
            System.out.println("'Komissiya mexaric hesabi' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Komissiya mexaric hesabi' texti tapilmadi");
        }
        try {
            WebElement bBHesabNomresi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMəbləğEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBHesabNomresi);
            System.out.println("'Mebleg' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mebleg' texti tapilmadi");
        }
        try {
            WebElement bBAdi = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getKomissiyaEDV()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bBAdi);
            System.out.println("'Komissiya' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Komissiya' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getValyutaKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Valyuta' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Valyuta' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getMezenneKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Mezenne' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Mezenne' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getAlanHKonver()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Alan hesab' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Alan hesab' texti tapilmadi");
        }
        try {
            WebElement bUnvani = wait.until(ExpectedConditions.visibilityOfElementLocated(common.getShablonKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bUnvani);
            System.out.println("'Shablon' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("'Shablon' texti tapilmadi");
        }
        try {
            WebElement imzala = wait.until(ExpectedConditions.elementToBeClickable(common.getImzalaButtonuKonvert()));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", imzala);
            imzala.click();
            System.out.println("'Imzala' texti tapildi");
        } catch (TimeoutException e) {
            System.out.println("''Imzala' texti tapilmadi");
        }
        Thread.sleep(10000);
        // 2. Ждём появления одного из двух окон
        WebElement confirmText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin') or contains (normalize-space(),'Asan İmza ilə təsdiq')]")
        ));

        String foundText = confirmText.getText().trim();
        System.out.println("Найден текст: " + foundText);

        if (foundText.contains("Yoxlama kodunu təsdiqləyin")) {
            WebDriverWait otpCode = new WebDriverWait(driver, Duration.ofSeconds(10));
            otpCode.until(ExpectedConditions.visibilityOfElementLocated(common.getYoxlamaKoduText()));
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
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessage()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");

        } else if (foundText.contains("Asan İmza ilə təsdiq")) {
            // 4. Ждём "Uğurlu əməliyyat"
            wait.until(ExpectedConditions.visibilityOfElementLocated(common.getSuccessMessageAsan()));
            System.out.println("Emeliyyat ugurla tamamlandi");

            WebElement closeClick = driver.findElement(By.xpath("//button[normalize-space()='Bağla']"));
            closeClick.click();
            System.out.println("'Bağla' button tapildi ve basildi");


        }
    }
}

