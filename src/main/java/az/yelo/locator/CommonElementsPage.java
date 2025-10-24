package az.yelo.locator;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonElementsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public CommonElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    // Элемент
    private By someButton = By.xpath("//button[text()='Click me']");

    // Метод для клика
    public void clickSomeButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(someButton));
        button.click();
    }

    // Getter (если хочешь вызывать .click() снаружи)
    public WebElement getSomeButton() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(someButton));
    }

    public By getYeloIcon() {
        return yeloIcon;
    }

    // --- Локаторы ---
    private By yeloIcon = By.cssSelector("svg.MuiSvgIcon-root");
    private By tarixceButton = By.xpath("//button[normalize-space()='Tarixçə']");
    private By bildirishButton = By.xpath("//button[contains(@class, 'MuiIconButton-root')]");
    private By anaSehifeIcon = By.xpath("//img[contains(@src, 'ana_sehife.svg')]");
    private By hesablarKartlar = By.xpath("//div[normalize-space()='Hesablar və kartlar']");
    private By kocurmeler = By.xpath("//div[normalize-space()='Köçürmə və ödənişlər']");
    private By anipay = By.xpath("//div[contains(text(), 'AniPay')]");
    private By hop = By.xpath("//div[contains(text(), 'HÖP')]");
    private By reysQabagi = By.xpath("//div[contains(text(),'Reysqabağı yoxlama ödənişi')]");
    private By imzalanmaliEmeliyatlar = By.xpath("//div[normalize-space()='İmzalanmalı əməliyyatlar']");
    private By serencamlar = By.xpath("//img[@alt='Sərəncamlar~payment-orders']/parent::div");
    private By shablonlar = By.xpath("//img[@alt='Şablonlar~templates']/parent::div");
    private By emekHaqqi = By.xpath("//img[@alt='Əmək haqqı~salary_list']/parent::div");
    private By qarantiyalar = By.xpath("//img[@alt='Qarantiyalar~loan_list']/parent::div");
    private By tenzimlemeler = By.xpath("//div[normalize-space()='Tənzimləmələr']");
    private By hesabLabel = By.xpath("//label[normalize-space()='Hesab']");
    private By hesabDropdownRekvizit = By.cssSelector("div.css-iikl2v");
    private By balans = By.xpath("//p[normalize-space()='Balans']");
    private By rekvizitler = By.xpath("//p[normalize-space()='Rekvizitlər']");
    private By benAdiRekvizitler = By.xpath("//p[normalize-space()='Benefisiarın adı:']");
    private By benHesabRekvizitler = By.xpath("//p[normalize-space()='Benefisiarın hesabı:']");
    private By benVOENRekvizitler = By.xpath("//p[normalize-space()='Benefisiarın VÖEN-i:']");
    private By hesabValyutaRekvizitler = By.xpath("//p[normalize-space()='Hesabın valyutası:']");
    private By bankAdiRekvizitler = By.xpath("//p[normalize-space()='Bankın adı:']");
    private By bankinKoduRekvizitler = By.xpath("//p[normalize-space()='Bankın kodu:']");
    private By swiftBICRekvizitler = By.xpath("//p[normalize-space()='SWIFT BIC:']");
    private By muxbirHesabRekvizitler = By.xpath("//p[normalize-space()='Müxbir hesab:']");
    private By kopyalaRekvizitler = By.xpath("//button[normalize-space()='Kopyala']");
    private By rekvizitleriBaglaButton = By.cssSelector("button.MuiButtonBase-root.MuiButton-root.MuiButton-contained.css-6e95cs");
    private By bloklasdirilmisMebleg = By.xpath("//p[normalize-space()='Bloklaşdırılmış məbləğ']");
    private By hesabaMedaxil = By.xpath("//button[normalize-space()='Hesaba mədaxil']");
    private By cixarishButton = By.xpath("//button[.//text()[normalize-space()='Çıxarış']]");
    private By diller =  By.xpath("(//button[contains(@class,'MuiButtonBase-root')])[1]");

    private By gundelik = By.xpath("//p[text()='Gündəlik göndərmə']");
    private By heftelik = By.xpath("//p[text()='Həftəlik göndərmə']");
    private By aylıq = By.xpath("//p[text()='Aylıq göndərmə']");
    private By switchInput = By.xpath("//input[@type='checkbox' and @name='showEmail']");

    private By faylinFormati = By.xpath("//p[normalize-space()='Faylın formatı']");
    private By faylinFormatiDropdown = By.xpath("//div[.//div[normalize-space()='Bugün']]//div[contains(@class, 'css-iikl2v')]");
    private By period = By.xpath("//p[normalize-space()='Period']");
    private By periodDropdown = By.xpath("//div[.//div[normalize-space()='Bugün']]//div[contains(@class, 'css-iikl2v')]");
    private By closeCixarish = By.xpath("//h2[p[contains(text(), 'Çıxarış')]]//button");
    private By mebleg = By.xpath("//p[normalize-space()='Məbləğ']");
    private By valyutaMezenne = By.xpath("//p[normalize-space()='Valyuta məzənnəsi']");
    private By kalkulyatorText = By.xpath("//button[normalize-space()='Kalkulyator']");
    private By kalkulyatorButton = By.xpath("//button[normalize-space()='Kalkulyator']");
    private By menbe = By.xpath("//p[normalize-space()='Mənbə']");
    private By menbeDropdown = By.cssSelector("div.css-iikl2v");
    private By satishDropDown = By.cssSelector("div.css-iikl2v");
    private By satis = By.xpath("//p[normalize-space()='Satış']");
    private By alis = By.xpath("//p[normalize-space()='Alış']");
    private By alishDropdown = By.cssSelector("div.css-1wfj7z2");
    private By merkezBank = By.xpath("//p[normalize-space()='Mərkəzi bank']");
    private By sonEmeliyatlar = By.xpath("//p[normalize-space()='Son əməliyyatlar']");
    private By calkulyatorStatus = By.cssSelector("div.css-iikl2v");
    private By calkulyatorCloseButton = By.xpath("//h2[p[contains(text(), 'Kalkulyator')]]//button");
    private By hamisi = By.xpath("//button[normalize-space()='Hamısı']");
    private By medaxil = By.xpath("//button[normalize-space()='Mədaxil']");
    private By mexaric = By.xpath("//button[normalize-space()='Məxaric']");
    private By odemisinStatusu = By.xpath("//div[contains(text(), 'Ödənişin statusu')]");


    // --- Локаторы ---bankdaxili
    private By kocurmeVeOdenisler = By.xpath("//div[normalize-space(text())='Köçürmə və ödənişlər']");
    private By bankdaxiliButton = By.xpath("//button[normalize-space()='Bankdaxili']");
    private By odenisDetallariText = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By mexaricHesabiDropdownArrow = By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By amountInput = By.xpath("//input[@name='amount' and @placeholder='Məbləğ']");
    private By umumiDetallarText = By.xpath("//p[normalize-space()='Ümumi detallar']");
    private By alanHesabInput = By.xpath("//input[@name='toAccount']");
    private By beneficiaryText = By.xpath("//p[normalize-space()='Benefisiar']");
    private By beneficiaryInput = By.name("beneficiarName");
    private By voenText = By.xpath("//p[normalize-space()='VÖEN']");
    private By voenInput = By.name("beneficiarVoen");
    private By teyinVatText = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By contractNumberInput = By.xpath("//input[@name='contractNumber']");
    private By odenishinTeyyinati = By.xpath("//p[normalize-space()='Ödənişin təyinatı']");
    private By paymentPurposeInput = By.xpath("//textarea[@name='desc']");
    private By fileUploadInput = By.xpath("//input[@type='file']");
    private By saveAsTemplateButton = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtButton = By.xpath("//button[normalize-space()='Davam et']");
    private By operationConfirmationText = By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By paymentTypeText = By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By dateText = By.xpath("//p[normalize-space()='Tarix']");
    private By meharicHesabi = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By commissionText = By.xpath("//p[normalize-space()='Komissiya']");
    private By alanHesabText = By.xpath("//p[normalize-space()='Alan hesab']");
    private By beneficiaryName = By.xpath("//p[normalize-space()='Benefsiarın adı']");
    private By beneficiaryVoen = By.xpath("//p[normalize-space()='Benefsiarın VÖEN-i']");
    private By teyinAtText = By.xpath("//p[normalize-space()='Təyinat']");
    private By shablonKimiBankDaxili = By.xpath("//button[normalize-space()='Şablon kimi yadda saxla']");
    private By imzayaGonderButton = By.xpath("//button[normalize-space()='İmzaya göndər']");
    private By odenishDetallari = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By geriQayit = By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By meblegBankDaxili = By.xpath("//input[@name='amount' and @placeholder='Məbləğ']");
    private By imzalaButton = By.xpath("//button[normalize-space()='İmzala']");
    private By closeButton = By.xpath("//button[normalize-space()='Bağla']");
    private By mexaricHesabi = By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By alanHesab = By.xpath("//p[normalize-space()='Alan hesab']/following::div[contains(@class,'indicatorContainer')][1]");
    private By alanHesabTexti = By.xpath("p[normalize-space()='Alan hesab']");
    private By hesabFaktura = By.xpath("//p[normalize-space()='Müqavilə/Hesab faktura nömrəsi']");
    private By emelliyatTestiqi = By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By kocurmeVeOdenishler = By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By mexaricHesabibankDaxili = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By teyinatBankDaxili = By.xpath("//p[normalize-space()='Təyinat']");
    private By tarixBankDaxili = By.xpath("//p[normalize-space()='Tarix']");
    private By otpFields = By.xpath("//input[contains(@aria-label,'OTP')]");
    private By otpSubmitButton = By.xpath("//button[contains(text(),'Davam et')]");
    private By successfulOperationText1 = By.xpath("//p[normalize-space()='Uğurlu əməliyyat']");
    private By successfulOperationText2 = By.xpath("//p[normalize-space()='Ödəniş uğurla imzalandı!']");


    // ====== Кнопки и элементы ======OwnAccounts

    private By transferAndPaymentsButton = By.xpath("//div[normalize-space(text())='Köçürmə və ödənişlər']");
    private By ownAccountsButton = By.xpath("//button[normalize-space()='Öz hesablarım arası']");
    private By odənişDetalları = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By outgoingAccountDropdown = By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By incomingAccountDropdown = By.xpath("//p[normalize-space()='Alan hesab']/following::div[contains(@class,'indicatorContainer')][1]");
    private By amountInputPlase = By.xpath("//input[@name='amount' and @placeholder='Məbləğ']");
    private By umumiDetallar = By.xpath("//p[normalize-space()='Ümumi detallar']");
    private By alanHesabBankDaxili = By.xpath("//p[normalize-space()='Alan hesab']/following::div[contains(@class,'indicatorContainer')][1]");
    private By paymentPurposeInputPlase = By.xpath("//input[@name='paymentPurpose']");
    private By təyinatVəElavələr = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By odenishinTeyinati = By.xpath("//p[normalize-space()='Ödənişin təyinatı']");
    private By mexaricXesabi = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By continueButton = By.xpath("//button[normalize-space()='Davam et']");
    private By meblegText = By.xpath("//p[normalize-space()='Məbləğ']");
    private By emeliyyatinTestiqi = By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By kocurmeVeOdenishinTipi = By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By tarix = By.xpath("//p[normalize-space()='Tarix']");
    private By meharicHesab = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiya = By.xpath("//p[normalize-space()='Komissiya']");
    private By alanhesab = By.xpath("//p[normalize-space()='Alan hesab']");
    private By teyinat = By.xpath("//p[normalize-space()='Təyinat']");
    private By shablonKimiYaddaSaxla = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By imzayaGonder = By.xpath("//button[normalize-space()='İmzaya göndər']");
    private By signButton = By.xpath("//button[normalize-space()='İmzala']");
    private By shablonYaddaSaxla = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By beneficiarinAdiTextiBankDaxili = By.xpath("p[normalize-space()= 'Benefsiarın adı']");
    private By closedButton = By.xpath("//button[normalize-space()='Bağla']");
    private By otpField1 = By.xpath("//input[@aria-label='Please enter OTP character 1']");
    private By otpField2 = By.xpath("//input[@aria-label='Please enter OTP character 2']");
    private By otpField3 = By.xpath("//input[@aria-label='Please enter OTP character 3']");
    private By otpField4 = By.xpath("//input[@aria-label='Please enter OTP character 4']");


    // === Раздел "Köçürmə və ödənişlər" ===WithinCountry

    private By transferAndPaymentButton = By.xpath("//div[normalize-space(text())='Köçürmə və ödənişlər']");
    private By transferAndPaymentsText = By.xpath("//p[normalize-space()='Köçürmə və ödənişlər']");
    private By withinCountryButton = By.xpath("//button[normalize-space()='Ölkədaxili']");
    private By odenishDetallariText = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By allDropdowns = By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By cariHesabOption = By.xpath("//div[contains(text(),'Cari hesabchik')]");
    private By outgoAccountDropdown = By.xpath("(//div[contains(@class,'indicatorContainer')])[1]");
    private By commissionAccountDropdown = By.xpath("(//div[contains(@class,'indicatorContainer')])[2]");
    private By amountInpu = By.xpath("//input[@name='amount' and @placeholder='Məbləğ']");
    private By umumiDetallarTexti = By.xpath("//p[normalize-space()='Ümumi detallar']");
    private By odenishProsesiNovuText = By.xpath("//p[normalize-space()='Ödəniş prosesi növü']");
    private By odenishProsesiNovuDropdown = By.xpath("(//div[contains(@class,'indicatorContainer')])[3]");
    //private By odenishProsesiNovuOptionAzips = By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By odenishProsesiNovuOptionAzips = By.xpath("//div[contains(text(),'Təcili (AZIPS)')]");
    private By mushteriTipiText = By.xpath("//p[normalize-space()='Müştəri tipi']");
    private By mushteriTipiDropdown = By.xpath("(//div[contains(@class,'indicatorContainer')])[4]");
    private By mushteriTipiOptionFiziki = By.xpath("//div[contains(text(),'Fiziki şəxs')]");
    private By beneficiarBankKoduText = By.xpath("//p[normalize-space()='Benefisiar bankın kodu']");
    private By beneficiarBankKoduIcon = By.xpath("//*[contains(text(),'Benefisiar bankın kodu')]/ancestor::div[contains(@class,'MuiFormControl-root')]//button[contains(@class,'MuiIconButton-root')]");
    private By beneficiarBankKoduAdiText = By.xpath("//p[normalize-space()='Benefsiar bankın kodu və adı']");
    private By beneficiarBankOptionKapital = By.xpath("//div[contains(@class,'css-zid64q')]//p[text()='Kapital Bank ASC']");
    private By beneficiarBankOptionPasha = By.xpath("//div[contains(@class,'css-zid64q')]//p[text()='Paşa Bank ASC']");
    private By beneficiarBankAdiText = By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By beneficiarBankAdiInput = By.name("bankName");
    private By beneficiarBankHesabText = By.xpath("//p[normalize-space()='Benefisiar bankın hesab nömrəsi']");
    private By beneficiarCheckbox = By.cssSelector("input.MuiSwitch-input[name='self']");;
    private By beneficiarVoenText = By.xpath("//p[normalize-space()='Benefisiarın VÖEN-i']");
    private By beneficiarNameText = By.xpath("//p[normalize-space()='Benefisiarın adı']");
    private By benesiciarVoen = By.name("beneficiarVoen");
    private By beneficiarNameInput = By.xpath("//p[normalize-space()='Benefisiarın adı']");
    private By beneficiariName = By.name("beneficiarName");
    private By beneficiarHesabNomresiText = By.xpath("//p[normalize-space()='Benefisiarın hesab nömrəsi']");
    private By beneficiarHesabNomresiInput = By.name("beneficiarAccNo");
    private By huquqiShehs = By.xpath("//div[contains(text(),'Hüquqi şəxs')]");
    private By teyinataElaveText = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By contractNumberText = By.xpath("//p[normalize-space()='Müqavilə/Hesab faktura nömrəsi']");
    private By contractNumberInpu = By.name("contractNumber");
    private By odenishTeyinatiText = By.xpath("//p[normalize-space()='Ödənişin təyinatı']");
    private By odenishTeyinatiInput = By.name("desc");
    private By elavelerText = By.xpath("//p[normalize-space()='Əlavələr']");
    private By elavelerDOM = By.xpath("//p[normalize-space()='Əlavələr']/parent::*");
    private By elavelerUploadButton = By.xpath("//*[@id=\"root\"]/div/div[2]/div/div/form/div[1]/div[3]/div[2]/div/div/div/div/div/div[4]/div/div[1]");
    private By shablonButton = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtButtonu = By.xpath("//button[normalize-space()='Davam et']");
    private By emeliyyatinTestigi = By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By odenishinTipi = By.xpath("//p[normalize-space() ='Köçürmə və ya ödənişin tipi']");
    private By odnishinTarixi = By.xpath("//p[normalize-space()='Tarix']");
    private By mexaricH = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiyaMexaricH = By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By meblex = By.xpath("//p[normalize-space()='Məbləğ']");
    private By komisia = By.xpath("//p[normalize-space()='Komissiya']");
    private By odenishProssesi = By.xpath("//p[normalize-space()='Ödəniş prosesi növü']");
    private By beneficiarBKodu = By.xpath("//p[normalize-space()='Benefsiar bankın kodu']");
    private By benefisiarBAdı = By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By benefsiarBHesabNömrəsi = By.xpath("//p[normalize-space()='Benefsiar bankın hesab nömrəsi']");
    private By voenInputBankDaxili = By.xpath("//input[@name='beneficiarVoen']");
    private By beneficVOEN = By.xpath("//p[normalize-space()='Benefsiarın VÖEN-i']");
    private By benAdi = By.xpath("//p[normalize-space()='Benefsiarın adı']");
    private By alanHesabB = By.xpath("//p[normalize-space()='Alan hesab']");
    private By teyinatOlkeDaxili = By.xpath("//p[normalize-space()='Təyinat']");
    private By elavelerOlkeDaxili = By.xpath("//p[normalize-space()='Əlavələr']");
    private By shablonOlkeDaxili = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By geriQayitButton = By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By imzayaGonderButtonu = By.xpath("//button[normalize-space()='İmzaya göndər']");
    private By imzalaButtonu = By.xpath("//button[normalize-space()='İmzala']");
    private By baglaButton = By.xpath("//button[normalize-space()='Bağla']");
    private By axtarBankiInput = By.xpath("//input[@placeholder='Axtar']");
    private By gomrukkoduText = By.xpath("//p[normalize-space()='Gömrük kodu']");


    // === Окна подтверждения (OTP / Asan İmza) ===
    private By yoxlamaKoduText = By.xpath("//*[contains(normalize-space(),'Yoxlama kodunu təsdiqləyin')]");
    private By asanImzaText = By.xpath("//*[contains(normalize-space(),'Asan İmza ilə təsdiq')]");
    private By otpFieldi1 = By.xpath("//input[@aria-label='Please enter OTP character 1']");
    private By otpFieldi2 = By.xpath("//input[@aria-label='Please enter OTP character 2']");
    private By otpFieldi3 = By.xpath("//input[@aria-label='Please enter OTP character 3']");
    private By otpFieldi4 = By.xpath("//input[@aria-label='Please enter OTP character 4']");
    private By otpSubmitButtonu = By.xpath("//button[contains(text(),'Davam et')]");

    // === Успешная операция ===
    private By successMessage = By.xpath("//p[normalize-space()='Uğurlu əməliyyat']");
    private By successMessageAsan = By.xpath("//p[normalize-space()='Ödəniş uğurla imzalandı!']");
    // === Основное меню ===
    private By hesablarVeKartlarButton = By.xpath("//*[contains(text(),'Hesablar və kartlar')]");
    private By hesablarVeKartlarText = By.xpath("//p[normalize-space()='Hesablar və kartlar']");
    private By yeloIconu = By.cssSelector("svg.MuiSvgIcon-root");

    // === Верхние кнопки ===
    private By tarixceButtonu = By.xpath("//button[normalize-space()='Tarixçə']");
    private By bildirishButtonu = By.xpath("//button[contains(@class, 'MuiIconButton-root')]");

    // === Вкладка Hesablar ===
    private By hesablarButton = By.xpath("//button[normalize-space()='Hesablar']");
    private By hesabIconSvg = By.cssSelector("div.MuiBox-root.css-9grt6a svg");
    private By balansText = By.xpath("//p[text()='Balans']");
    private By aktivText = By.xpath("//p[text()='Aktiv']");
    private By hesabMedaxilButton = By.xpath("//button[normalize-space()='Hesaba mədaxil']");
    private By kocurmeVeOdenislerText = By.xpath("//p[normalize-space()='Köçürmə və ödənişlər']");

    // === Rekvizitlər ===
    private By rekvizitlerButton = By.xpath("//button[normalize-space()='Rekvizitlər']");
    private By rekvizitlerCloseButton = By.cssSelector("button.MuiButtonBase-root.MuiButton-root.MuiButton-contained.css-6e95cs");

    // === Çıxarış ===
    private By cixarishButtonu = By.xpath("//button[normalize-space()='Çıxarış']");
    private By cixarishCloseButton = By.xpath("//h2[p[contains(text(), 'Çıxarış')]]//button");

    // === Доп. элементы ===
    private By bloklashdirilmisMeblegText = By.xpath("//p[text()='Bloklaşdırılmış məbləğ']");

    // === Kartlar ===
    private By kartlarButton = By.xpath("//button[normalize-space()='Kartlar']");
    private By kartlarGorunur = By.cssSelector("div.MuiBox-root.css-9grt6a svg"); //By.xpath("//div[contains(@class,'MuiBox-root')]//p[@class='MuiTypography-root MuiTypography-body1']");
    private By kartlarinAxtarishi = By.xpath("./..");
    private By kartinNomresi = By.xpath("//p[normalize-space()='Kartın nömrəsi']");
    private By istifadeMuddeti = By.xpath("//p[normalize-space()='İstifadə müddəti']");

    private By transferAndPaymentButtonXaric = By.xpath("//div[normalize-space(text())='Köçürmə və ödənişlər']");
    private By transferAndPaymentsTextXaric = By.xpath("//p[normalize-space()='Köçürmə və ödənişlər']");
    private By foreignRransfersButton = By.xpath("//button[normalize-space()='Xarici valyutada']");
    private By odenishDetallariTextXaric = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By allDropdownsXaric = By.xpath("//div[contains(@class,'-indicatorContainer')]"); //By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By benOlkesi = By.xpath("//p[normalize-space()='Benefisiarın ölkəsi']");
    private By benBankınSwiftKodu = By.xpath("//p[normalize-space()='Benefisiar bankın Swift/BIC kodu']");
    private By benBankınAdı = By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By benBankinHesabNomresi = By.xpath("//p[normalize-space()='Benefisiar bankın hesab nömrəsi']");
    private By benBankinHesabNomresiInput = By.name("beneficiarAccNumber");
    private By benAdiXaric = By.xpath("//p[normalize-space()='Benefisiarın adı']");
    private By benAdiXaricInput = By.name("beneficiarName");
    private By benUnvani = By.xpath("//p[normalize-space()='Benefisiarın ünvanı']");
    private By benUnvaniInput = By.name("beneficiarAddress");
    private By benINN = By.xpath("//p[normalize-space()='Benefisiar İNN (ИНН)']");
    private By benINNInput = By.name("beneficiarInn");
    private By benKPP = By.xpath("//p[normalize-space()='Benefisiar KPP (КПП)']");
    private By benKPPInput = By.name("beneficiarKpp");
    private By teyinatVeElaveler = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By avansOdenishi = By.xpath("//p[normalize-space()='Avans ödənişi (Xarici ticarət)']");
    private By muqavileNomresi = By.xpath("//p[normalize-space()='Müqavilə/Hesab faktura nömrəsi']");
    private By muqavileNomresiInput = By.name("contractNumber");
    private By odenishinTayinati = By.xpath("//p[normalize-space()='Ödənişin təyinatı']");
    private By textareaLocator = By.xpath("//textarea[@name='desc']");
    private By elaveler = By.xpath("//p[normalize-space()='Əlavələr']");
    private By shablonXaric = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtXaric = By.xpath("//button[normalize-space()='Davam et']");

    private By kocurmeTipi = By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By tarixXaric = By.xpath("//p[normalize-space()='Tarix']");
    private By mexaricHesabiXaric = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiyamexaricHesabiXaric = By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By meblegXaric = By.xpath("//p[normalize-space()='Məbləğ']");
    private By komissiyaXaric = By.xpath("//p[normalize-space()='Komissiya']");
    private By benOlkesiXaric = By.xpath("//p[normalize-space()='Benifisiarın ölkəsi']");
    private By bBankSWIFT = By.xpath("//p[normalize-space()='Benefisiar bankın Swift/BIC kodu']");
    private By bBankinAdi = By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By alanHesabXaric = By.xpath("//p[normalize-space()='Alan hesab']");
    private By bAdiXaric = By.xpath("//p[normalize-space()='Benefsiarın adı']");
    private By bUnvani = By.xpath("//p[normalize-space()='Benefisiarın ünvanı']");
    private By bINN = By.xpath("//p[normalize-space()='Benefisiar İNN (ИНН)']");
    private By bKPP = By.xpath("//p[normalize-space()='Benefisiar KPP (КПП)']");
    private By teyinatXaric = By.xpath("//p[normalize-space()='Təyinat']");
    private By elavelerXaric = By.xpath("//p[normalize-space()='Əlavələr']");
    private By geriQayitButtonXaric = By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By imzalaButtonuXaric = By.xpath("//button[normalize-space()='İmzala']");



    private By büdcəHesabınınNömrəsi = By.xpath("//p[normalize-space()='Büdcə hesabının nömrəsi']");
    private By budceHesabNomresiInput = By.name("budgetAccNumber");
    private By budceKocurmeler = By.xpath("//button[normalize-space()='Büdcə']");
    private By teshkilatinAdi = By.xpath("//p[normalize-space()='Təşkilatın adı']");
    private By teshkilatinAdiInput = By.name("orgName");
    private By teshkilatinVOENi = By.xpath("//p[normalize-space()='Təşkilatın VÖEN-İ']");
    private By teshkilatinVOENiInput = By.name("orgVoen");
    private By seviyeKodu = By.xpath("//p[normalize-space()='Səviyyə kodu']");
    private By allDropdownsBudce = By.xpath("//div[contains(@class,'-indicatorContainer')]"); //By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By tesnifatinKodu = By.xpath("//p[normalize-space()='Təsnifat kodu']");
    private By tesnifatinAdi = By.xpath("//p[normalize-space()='Təsnifat adı']");
    private By tesnifatinAdiInput = By.name("className");
    private By teyinatVeElavelerBudce = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By textareaLocatorBudce = By.xpath("//textarea[@name='desc']");
    private By shablonBudce = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By emeliyyatinTestiqiBudce= By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By kocurmeninTipi= By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By tarixBudce = By.xpath("//p[normalize-space()='Tarix']");
    private By mexaricHesabiBudce = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiyaMexHesabi = By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By meblegBudce= By.xpath("//p[normalize-space()='Məbləğ']");
    private By komissiyaBudce = By.xpath("//p[normalize-space()='Komissiya']");
    private By budceHesabinNomresi= By.xpath("//p[normalize-space()='Büdcə hesabının nömrəsi']");
    private By teshkilatinAdiBudce= By.xpath("//p[normalize-space()='Təşkilatın adı']");
    private By teshkilatinVOENiBudce= By.xpath("//p[normalize-space()='Təşkilatın VÖEN-İ']");
    private By səviyyəKodu = By.xpath("//p[normalize-space()='Səviyyə kodu']");
    private By tesnifatKodu= By.xpath("//p[normalize-space()='Təsnifat kodu']");
    private By tesnifatinAdiBudce= By.xpath("//p[normalize-space()='Təsnifat adı']");
    private By teyinatBudce = By.xpath("//p[normalize-space()='Təyinat']");






    private By edvKocurmeler = By.xpath("//button[normalize-space()='ƏDV']");
    private By edvMexaricHesabi = By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By allDropdownsEDV = By.xpath("//div[contains(@class,'-indicatorContainer')]"); //By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By odenishDetallariTextEDV = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By komissiyaMexariHesabiEDV = By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By meblegEDV = By.xpath("//p[normalize-space()='Məbləğ']");
    private By meblegInput = By.name("amount");
    private By umumiDetallarEDV = By.xpath("//p[normalize-space()='Ümumi detallar']");
    private By benBankinKoduEDV = By.xpath("//p[normalize-space()='Benefisiar bankın kodu']");
    private By benBankinKoduInputEDV = By.name("beneficiarBankCode");
    private By benBankinAdiEDV = By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By benBankinAdiInputEDV = By.name("beneficiarBankName");
    private By benBankinHesabNomresiEDV = By.xpath("//p[normalize-space()='Benefisiar bankın hesab nömrəsi']");
    private By benBankinHesabNomresinputEDV = By.name("beneficiarBankAccNumber");
    private By benVOENiEDV = By.xpath("//p[normalize-space()='Benefisiarın VÖEN-i']");
    private By benVOENiInputEDV = By.name("beneficiarVoen");
    private By benAdiEDV = By.xpath("//p[normalize-space()='Benefisiarın adı']");
    private By benAdiInputEDV = By.name("beneficiarName");
    private By benBankinHesabNomresiEDV2 = By.xpath("//p[normalize-space()='Benefisiar bankın hesab nömrəsi']");
    private By benBankinHesabNomresinputEDV2 = By.name("beneficiarAccNumber");
    private By teyinatVeElavelerEDV = By.xpath("//p[normalize-space()='Təyinat və əlavələr']");
    private By odenishinTeyinatiEDV = By.xpath("//p[normalize-space()='Ödənişin təyinatı']");
    private By textareaLocatorEDV = By.xpath("//textarea[@name='desc']");
    private By geriQayitButtonEDV= By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By imzalaButtonuEDV = By.xpath("//button[normalize-space()='İmzala']");
    private By shablonEDV = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtEDV = By.xpath("//button[normalize-space()='Davam et']");
    private By emeliyyatinTestiqiEDV= By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By kocurmeVeOdenishinTipiEDV= By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By tarixEDV= By.xpath("//p[normalize-space()='Tarix']");
    private By mexaricHesabiEDV= By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiyaninMexaricHeabiEDV= By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By MəbləğEDV= By.xpath("//p[normalize-space()='Məbləğ']");
    private By KomissiyaEDV= By.xpath("//p[normalize-space()='Komissiya']");
    private By BeniBankinKoduEDV= By.xpath("//p[normalize-space()='Benefsiar bankın kodu']");
    private By BeniBankinAdiEDV= By.xpath("//p[normalize-space()='Benefisiar bankın adı']");
    private By benBankHesabNomresiEDV= By.xpath("//p[normalize-space()='Benefsiar bankın hesab nömrəsi']");
    private By BenVOENEDV= By.xpath("//p[normalize-space()='Benefsiarın VÖEN-i']");
    private By beneficiarAdiEDV= By.xpath("//p[normalize-space()='Benefsiarın adı']");
    private By alanHEDV= By.xpath("//p[normalize-space()='Alan hesab']");
    private By teyinatEDV= By.xpath("//p[normalize-space()='Təyinat']");





    private By konvertaciya = By.xpath("//button[normalize-space()='Konvertasiya']");
    private By allDropdownsKonvert = By.xpath("//div[contains(@class,'-indicatorContainer')]"); //By.xpath("//div[contains(@class,'indicatorContainer')]");
    private By odenishDetallariTextKonvert = By.xpath("//p[normalize-space()='Ödəniş detalları']");
    private By komissiyaMexariHesabiKonvert = By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By alanHKonver = By.xpath("//p[normalize-space()='Alan hesab']");
    private By meblegKonvert = By.xpath("//p[normalize-space()='Məbləğ']");
    private By meblegInputKonvert = By.name("amountFrom");
    private By shablonKonvert = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtKonvert = By.xpath("//button[normalize-space()='Davam et']");
    private By emeliyyatinTestiqiKonvert= By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");
    private By kocurmeVeOdenishinTipiKonvert= By.xpath("//p[normalize-space()='Köçürmə və ya ödənişin tipi']");
    private By tarixKonvert= By.xpath("//p[normalize-space()='Tarix']");
    private By valyutaKonvert= By.xpath("//p[normalize-space()='Valyuta']");
    private By mezenneKonvert= By.xpath("//p[normalize-space()='Məzənnə']");
    private By mexaricHesabiKonvert= By.xpath("//p[normalize-space()='Məxaric hesabı']");
    private By komissiyaninMexaricHeabiKonvert= By.xpath("//p[normalize-space()='Komissiyanın məxaric hesabı']");
    private By MəbləğEKonvert = By.xpath("//p[normalize-space()='Məbləğ']");
    private By KomissiyaKonvert= By.xpath("//p[normalize-space()='Komissiya']");
    private By teyinatKonvert = By.xpath("//p[normalize-space()='Təyinat']");
    private By geriQayitButtonKonvert = By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By imzalaButtonuKonvert = By.xpath("//button[normalize-space()='İmzala']");
    private By ferdiMezenneText = By.xpath("//button[normalize-space()='Fərdi məzənnə']");


    private By anyPayButton = By.xpath("//div[contains(normalize-space(),'AniPay')]");
    private By anyPayText = By.xpath("//p[normalize-space()='AniPay']");
    private By anyPayID = By.xpath("//button[normalize-space(text())='AniPay ID']");
    private By yeniOdenish = By.xpath("//button[normalize-space(text())='Yeni ödəniş']");
    private By VOEN= By.xpath("//button[.//p[normalize-space(text())='VÖEN']]");
    private By mobilNomre= By.xpath("//button[.//p[normalize-space(text())='Mobil nömrə']]");
    private By ElektronPocht= By.xpath("//button[.//p[normalize-space(text())='Elektron poçt']]");
    private By VOENText =  By.xpath("//p[normalize-space(text())='VÖEN']");
    private By iDniSil = By.xpath("//button[.//p[normalize-space(text())='AniPay ID-ni sil']]");
    private By hesabElaveEt = By.xpath("//button[.//p[normalize-space(text())='Hesab əlavə et']]");
    private By anyPayIDniSIlmek = By.xpath("//p[normalize-space()='AniPay ID-ni silmək istədiyinizə əminsiniz?']");
    private By silIDni = By.xpath("//button[normalize-space(text())='Bəli, sil']");
    private By silmeIDni = By.xpath("//button[normalize-space(text())='İmtina']");
    private By hesabElaveEtANIPay = By.xpath("//button[.//p[normalize-space(text())='Hesab əlavə et']]");
    private By hesabElave = By.xpath("//input[@type='radio' and contains(@class,'PrivateSwitchBase-input')]");
    private By testiqle = By.xpath("//button[normalize-space(text())='Əlavə et']");
    private By imtina = By.xpath("//button[normalize-space(text())='İmtina']");
    private By bagla = By.xpath("//svg[.//path[@d='M12 4L4 12M4 4L12 12']]");
    private By mobileIDYoxdur = By.xpath("//p[normalize-space(text())='Sizin hal-hazırda Mobil nömrə üzrə aliasınız yoxdur.']");
    private By AniPayIdelaveetIDolmayanda = By.xpath("//button[.//p[normalize-space(text())='AniPay ID əlavə et']]");
    private By AniPayElaveEtText = By.xpath("//p[normalize-space(text())='AniPay ID əlavə et']");
    private By mobilNomreYig = By.name("phoneNumber");
    private By imtinaAnyPayMobile = By.xpath("//button[normalize-space(text())='İmtina']");
    private By davamEtAnyPayMobile =  By.xpath("//button[normalize-space(text())='Davam et']");
    private By AnyPayIdsil = By.xpath("//button[.//p[normalize-space(text())='AniPay ID-ni sil']]");
    private By hesabElaveEtmail =  By.xpath("//button[.//p[normalize-space(text())='Hesab əlavə et']]");
    private By elaveEtElektronPocht = By.xpath("//input[@name='email' and @placeholder='Elektron poçt']");
    private By AniPayElaveEtIDolanda = By.xpath("//button[.//p[text()='AniPay ID əlavə et']]");
    private By emailTestiqAPElaveEt = By.xpath("//p[contains(text(), 'Qeyd etdiyiniz  elektron poçta təsdiqləmə kodu göndəriləcək')]");
    private By mobileTestiqAPElaveEt =  By.xpath("//p[contains(text(), 'Qeyd etdiyiniz  əlaqə nömrəsinə SMS vasitəsilə yoxlama kodu göndəriləcək')]");
    private By AniPayDeyish = By.xpath("//button[.//p[text()='Dəyiş']]");
    private By elaveEt = By.xpath("//button[normalize-space(text())='Əlavə et']");
    private By imtinaHesabDeyish = By.xpath("//button[normalize-space(text())='İmtina']");
    private By hesabHesabDeyish = By.xpath("(//input[@type='radio' and @name=':rs:'])[1]");
    private By baglaButtonHesabiDeyish = By.xpath("//svg[path[@d='M12 4L4 12M4 4L12 12']]");
    private By hesabiIdenAyie = By.xpath("//button[.//p[text()='Hesabı AniPay ID-dən ayır']]");
    private By hesabiAyirText = By.xpath("//p[normalize-space(text())='Hesabı AniPay ID-dən ayırmağa əminsiniz?']");
    private By beliAyirHesabi = By.xpath("//button[normalize-space(text())='Bəli, AniPay ID-dən ayır']");
    private By imtinaHesabiAyir = By.xpath("//button[normalize-space(text())='İmtina']");
    private By yeniOdenishAP = By.xpath("//button[normalize-space(text())='Yeni ödəniş']");
    private By umumiDetallarYeniOdenishAP = By.xpath("//p[contains(text(),'Ümumi detallar')]");
    private By iDNovuText = By.xpath("//p[normalize-space(text())='AniPay ID növü']");
    private By allDropdownsAP = By.cssSelector("svg.css-8mmkcg");
    private By fin = By.xpath("//div[text()='FIN']");
    private By elektronPoct = By.xpath("//div[text()='Elektron poçt']");
    private By mobilNomreIDNovu = By.xpath("//div[text()='Mobil nömrə']");
    private By vOEN = By.xpath("//div[text()='VÖEN']");
    private By indikator = By.xpath("//p[text()='Identifikator']");
    private By indikatorInput = By.cssSelector("input[placeholder='Identifikator']");
    private By indikatoraxtar = By.xpath("//button[text()='Axtar']");
    private By odenishdetallari = By.xpath("//p[text()='Ödəniş detalları']");
    private By meharicHesabiAP = By.xpath("//p[text()='Məxaric hesabı']");
    private By komissiyaHesabi = By.xpath("//p[text()='Komissiyanın məxaric hesabı']");
    private By meblegAP = By.xpath("//p[text()='Məbləğ']");
    private By teyinatVeElavelerAP = By.xpath("//p[text()='Təyinat və əlavələr']");
    private By muqavileHesabFakturaNomresiAP = By.xpath("//p[text()='Müqavilə/Hesab faktura nömrəsi']");
    private By muqavileNomresiAP = By.name("contract_no");
    private By odenishinTeyinatiAP = By.xpath("//textarea[@placeholder='Ödənişin təyinatı']");
    private By odenishinTeyinatiInput = By.name("description");
    private By geriQayitButtonAP= By.xpath("//*[name()='svg' and contains(@class,'css-nyir7m')]");
    private By imzalaButtonuAP = By.xpath("//button[normalize-space()='İmzala']");
    private By shablonAP = By.xpath("//div[contains(@class,'css-1arx8z6-indicatorContainer')]");
    private By davamEtAP = By.xpath("//button[normalize-space()='Davam et']");
    private By emeliyyatinTestiqiAp= By.xpath("//p[normalize-space()='Əməliyyatın təsdiqi']");


    public By getDiller() {
        return diller;
    }

    public By getFerdiMezenneText() {
        return ferdiMezenneText;
    }

    public By getGomrukkoduText() {
        return gomrukkoduText;
    }

    public By getValyutaKonvert() {
        return valyutaKonvert;
    }

    public By getMezenneKonvert() {
        return mezenneKonvert;
    }

    public By getAlanHKonver() {
        return alanHKonver;
    }

    public By getKonvertaciya() {
        return konvertaciya;
    }

    public By getAllDropdownsKonvert() {
        return allDropdownsKonvert;
    }

    public By getOdenishDetallariTextKonvert() {
        return odenishDetallariTextKonvert;
    }

    public By getKomissiyaMexariHesabiKonvert() {
        return komissiyaMexariHesabiKonvert;
    }

    public By getMeblegKonvert() {
        return meblegKonvert;
    }

    public By getMeblegInputKonvert() {
        return meblegInputKonvert;
    }

    public By getShablonKonvert() {
        return shablonKonvert;
    }

    public By getDavamEtKonvert() {
        return davamEtKonvert;
    }

    public By getEmeliyyatinTestiqiKonvert() {
        return emeliyyatinTestiqiKonvert;
    }

    public By getKocurmeVeOdenishinTipiKonvert() {
        return kocurmeVeOdenishinTipiKonvert;
    }

    public By getTarixKonvert() {
        return tarixKonvert;
    }

    public By getMexaricHesabiKonvert() {
        return mexaricHesabiKonvert;
    }

    public By getKomissiyaninMexaricHeabiKonvert() {
        return komissiyaninMexaricHeabiKonvert;
    }

    public By getMəbləğEKonvert() {
        return MəbləğEKonvert;
    }

    public By getKomissiyaKonvert() {
        return KomissiyaKonvert;
    }

    public By getTeyinatKonvert() {
        return teyinatKonvert;
    }

    public By getGeriQayitButtonKonvert() {
        return geriQayitButtonKonvert;
    }

    public By getImzalaButtonuKonvert() {
        return imzalaButtonuKonvert;
    }

    public By getBeniBankinKoduEDV() {
        return BeniBankinKoduEDV;
    }

    public By getBeniBankinAdiEDV() {
        return BeniBankinAdiEDV;
    }

    public By getEmeliyyatinTestiqiEDV() {
        return emeliyyatinTestiqiEDV;
    }

    public By getKocurmeVeOdenishinTipiEDV() {
        return kocurmeVeOdenishinTipiEDV;
    }

    public By getTarixEDV() {
        return tarixEDV;
    }

    public By getMexaricHesabiEDV() {
        return mexaricHesabiEDV;
    }

    public By getKomissiyaninMexaricHeabiEDV() {
        return komissiyaninMexaricHeabiEDV;
    }

    public By getMəbləğEDV() {
        return MəbləğEDV;
    }

    public By getKomissiyaEDV() {
        return KomissiyaEDV;
    }

    public By getBenBankHesabNomresiEDV() {
        return benBankHesabNomresiEDV;
    }

    public By getBenVOENEDV() {
        return BenVOENEDV;
    }

    public By getBeneficiarAdiEDV() {
        return beneficiarAdiEDV;
    }

    public By getAlanHEDV() {
        return alanHEDV;
    }

    public By getTeyinatEDV() {
        return teyinatEDV;
    }

    public By getMeblegInput() {
        return meblegInput;
    }

    public By getVoenInputBankDaxili() {
        return voenInputBankDaxili;
    }

    public By getBeneficiaryInput() {
        return beneficiaryInput;
    }

    public By getBenBankinKoduInputEDV() {
        return benBankinKoduInputEDV;
    }

    public By getBenBankinAdiInputEDV() {
        return benBankinAdiInputEDV;
    }

    public By getBenBankinHesabNomresinputEDV() {
        return benBankinHesabNomresinputEDV;
    }

    public By getBenVOENiInputEDV() {
        return benVOENiInputEDV;
    }

    public By getBenAdiInputEDV() {
        return benAdiInputEDV;
    }

    public By getBenBankinHesabNomresinputEDV2() {
        return benBankinHesabNomresinputEDV2;
    }

    public By getTextareaLocatorEDV() {
        return textareaLocatorEDV;
    }

    public By getBeneficiarBankAdiInput() {
        return beneficiarBankAdiInput;
    }

    public By getEdvKocurmeler() {
        return edvKocurmeler;
    }

    public By getEdvMexaricHesabi() {
        return edvMexaricHesabi;
    }

    public By getAllDropdownsEDV() {
        return allDropdownsEDV;
    }

    public By getOdenishDetallariTextEDV() {
        return odenishDetallariTextEDV;
    }

    public By getKomissiyaMexariHesabiEDV() {
        return komissiyaMexariHesabiEDV;
    }

    public By getMeblegEDV() {
        return meblegEDV;
    }

    public By getUmumiDetallarEDV() {
        return umumiDetallarEDV;
    }

    public By getBenBankinKoduEDV() {
        return benBankinKoduEDV;
    }

    public By getBenBankinAdiEDV() {
        return benBankinAdiEDV;
    }

    public By getBenBankinHesabNomresiEDV() {
        return benBankinHesabNomresiEDV;
    }

    public By getBenVOENiEDV() {
        return benVOENiEDV;
    }

    public By getBenAdiEDV() {
        return benAdiEDV;
    }

    public By getBenBankinHesabNomresiEDV2() {
        return benBankinHesabNomresiEDV2;
    }

    public By getTeyinatVeElavelerEDV() {
        return teyinatVeElavelerEDV;
    }

    public By getOdenishinTeyinatiEDV() {
        return odenishinTeyinatiEDV;
    }

    public By getGeriQayitButtonEDV() {
        return geriQayitButtonEDV;
    }

    public By getImzalaButtonuEDV() {
        return imzalaButtonuEDV;
    }

    public By getShablonEDV() {
        return shablonEDV;
    }

    public By getDavamEtEDV() {
        return davamEtEDV;
    }

    public By getEmeliyyatinTestiqiBudce() {
        return emeliyyatinTestiqiBudce;
    }

    public By getKocurmeninTipi() {
        return kocurmeninTipi;
    }

    public By getTarixBudce() {
        return tarixBudce;
    }

    public By getMexaricHesabiBudce() {
        return mexaricHesabiBudce;
    }

    public By getKomissiyaMexHesabi() {
        return komissiyaMexHesabi;
    }

    public By getMeblegBudce() {
        return meblegBudce;
    }

    public By getKomissiyaBudce() {
        return komissiyaBudce;
    }

    public By getBudceHesabinNomresi() {
        return budceHesabinNomresi;
    }

    public By getTeshkilatinAdiBudce() {
        return teshkilatinAdiBudce;
    }

    public By getTeshkilatinVOENiBudce() {
        return teshkilatinVOENiBudce;
    }

    public By getSəviyyəKodu() {
        return səviyyəKodu;
    }

    public By getTesnifatKodu() {
        return tesnifatKodu;
    }

    public By getTesnifatinAdiBudce() {
        return tesnifatinAdiBudce;
    }

    public By getTeyinatBudce() {
        return teyinatBudce;
    }

    public By getTesnifatinKodu() {
        return tesnifatinKodu;
    }

    public By getTesnifatinAdi() {
        return tesnifatinAdi;
    }

    public By getTesnifatinAdiInput() {
        return tesnifatinAdiInput;
    }

    public By getTeyinatVeElavelerBudce() {
        return teyinatVeElavelerBudce;
    }

    public By getTextareaLocatorBudce() {
        return textareaLocatorBudce;
    }

    public By getShablonBudce() {
        return shablonBudce;
    }

    public By getBudceHesabNomresiInput() {
        return budceHesabNomresiInput;
    }

    public By getTeshkilatinAdi() {
        return teshkilatinAdi;
    }

    public By getTeshkilatinAdiInput() {
        return teshkilatinAdiInput;
    }

    public By getTeshkilatinVOENi() {
        return teshkilatinVOENi;
    }

    public By getTeshkilatinVOENiInput() {
        return teshkilatinVOENiInput;
    }

    public By getSeviyeKodu() {
        return seviyeKodu;
    }

    public By getAllDropdownsBudce() {
        return allDropdownsBudce;
    }

    public By getBüdcəHesabınınNömrəsi() {
        return büdcəHesabınınNömrəsi;
    }

    public By getBudceKocurmeler() {
        return budceKocurmeler;
    }

    public By getImzalaButtonuXaric() {
        return imzalaButtonuXaric;
    }

    public By getKocurmeTipi() {
        return kocurmeTipi;
    }

    public By getKomissiyamexaricHesabiXaric() {
        return komissiyamexaricHesabiXaric;
    }

    public By getTarixXaric() {
        return tarixXaric;
    }

    public By getMexaricHesabiXaric() {
        return mexaricHesabiXaric;
    }

    public By getMeblegXaric() {
        return meblegXaric;
    }

    public By getKomissiyaXaric() {
        return komissiyaXaric;
    }

    public By getBenOlkesiXaric() {
        return benOlkesiXaric;
    }

    public By getbBankSWIFT() {
        return bBankSWIFT;
    }

    public By getbBankinAdi() {
        return bBankinAdi;
    }

    public By getAlanHesabXaric() {
        return alanHesabXaric;
    }

    public By getbAdiXaric() {
        return bAdiXaric;
    }

    public By getbUnvani() {
        return bUnvani;
    }

    public By getbINN() {
        return bINN;
    }

    public By getbKPP() {
        return bKPP;
    }

    public By getTeyinatXaric() {
        return teyinatXaric;
    }

    public By getElavelerXaric() {
        return elavelerXaric;
    }

    public By getGeriQayitButtonXaric() {
        return geriQayitButtonXaric;
    }

    //private By shablonXaric = By.xpath("//p[normalize-space()='Şablon kimi yadda saxla']");
    //private By davamEtXaric = By.xpath("//button[normalize-space()='Davam et']");
    private By beneficiarBankSwift = By.xpath("//button[contains(@class,'MuiIconButton-root')]");


    public By getOdenishinTayinati() {
        return odenishinTayinati;
    }

    public By getTextareaLocator() {
        return textareaLocator;
    }

    public By getMuqavileNomresiInput() {
        return muqavileNomresiInput;
    }

    public By getBenINN() {
        return benINN;
    }

    public By getBenINNInput() {
        return benINNInput;
    }

    public By getBenKPP() {
        return benKPP;
    }

    public By getBenKPPInput() {
        return benKPPInput;
    }

    public By getBenUnvaniInput() {
        return benUnvaniInput;
    }

    public By getBenAdiXaricInput() {
        return benAdiXaricInput;
    }

    public By getBenBankinHesabNomresiInput() {
        return benBankinHesabNomresiInput;
    }

    public By getBenOlkesi() {
        return benOlkesi;
    }

    public By getBenBankınSwiftKodu() {
        return benBankınSwiftKodu;
    }

    public By getBenBankınAdı() {
        return benBankınAdı;
    }

    public By getBenBankinHesabNomresi() {
        return benBankinHesabNomresi;
    }

    public By getBenAdiXaric() {
        return benAdiXaric;
    }

    public By getBenUnvani() {
        return benUnvani;
    }

    public By getTeyinatVeElaveler() {
        return teyinatVeElaveler;
    }

    public By getAvansOdenishi() {
        return avansOdenishi;
    }

    public By getMuqavileNomresi() {
        return muqavileNomresi;
    }

    public By getElaveler() {
        return elaveler;
    }

    public By getShablonXaric() {
        return shablonXaric;
    }

    public By getDavamEtXaric() {
        return davamEtXaric;
    }

    public By getBeneficiarBankSwift() {
        return beneficiarBankSwift;
    }

    public By getTransferAndPaymentButtonXaric() {
        return transferAndPaymentButtonXaric;
    }

    public By getTransferAndPaymentsTextXaric() {
        return transferAndPaymentsTextXaric;
    }

    public By getForeignRransfersButton() {
        return foreignRransfersButton;
    }

    public By getOdenishDetallariTextXaric() {
        return odenishDetallariTextXaric;
    }

    public By getAllDropdownsXaric() {
        return allDropdownsXaric;
    }

    public By getKartinNomresi() {
        return kartinNomresi;
    }

    public By getHuquqiShehs() {
        return huquqiShehs;
    }

    public By getBeneficiarBankOptionPasha() {
        return beneficiarBankOptionPasha;
    }

    public By getVoenInput() {
        return voenInput;
    }

    public By getBeneficiaBankOptionPasha() {
        return beneficiarBankOptionPasha;
    }

    public By getAxtarBankiInput() {
        return axtarBankiInput;
    }

    public By getIstifadeMuddeti() {
        return istifadeMuddeti;
    }

    public By getKartlarinAxtarishi() {
        return kartlarinAxtarishi;
    }

    public By getKartlarGorunur() {
        return kartlarGorunur;
    }

    public By getHesablarKartlar() {
        return hesablarKartlar;
    }

    public By getImzalanmaliEmeliyatlar() {
        return imzalanmaliEmeliyatlar;
    }

    public By getShablonlar() {
        return shablonlar;
    }

    public By getSerencamlar() {
        return serencamlar;
    }

    public By getHop() {
        return hop;
    }

    public By getKocurmeler() {
        return kocurmeler;
    }

    public WebDriverWait getWait() {
        return wait;
    }

    public By getAnipay() {
        return anipay;
    }

    public By getAnaSehifeIcon() {
        return anaSehifeIcon;
    }

    public WebDriver getDriver() {
        return driver;
    }

    public By getBildirishButton() {
        return bildirishButton;
    }

    public By getEmekHaqqi() {
        return emekHaqqi;
    }

    public By getTenzimlemeler() {
        return tenzimlemeler;
    }

    public By getQarantiyalar() {
        return qarantiyalar;
    }

    public By getTarixceButton() {
        return tarixceButton;
    }

    public By getHesabLabel() {
        return hesabLabel;
    }

    public By getBalans() {
        return balans;
    }

    public By getBloklasdirilmisMebleg() {
        return bloklasdirilmisMebleg;
    }

    public By getHesabaMedaxil() {
        return hesabaMedaxil;
    }

    public By getCixarishButton() {
        return cixarishButton;
    }

    public By getGundelik() {
        return gundelik;
    }

    public By getHeftelik() {
        return heftelik;
    }

    public By getAylıq() {
        return aylıq;
    }

    public By getSwitchInput() {
        return switchInput;
    }

    public By getFaylinFormati() {
        return faylinFormati;
    }

    public By getPeriod() {
        return period;
    }

    public By getCloseCixarish() {
        return closeCixarish;
    }

    public By getValyutaMezenne() {
        return valyutaMezenne;
    }

    public By getKalkulyatorButton() {
        return kalkulyatorButton;
    }

    public By getMenbe() {
        return menbe;
    }

    public By getSatis() {
        return satis;
    }

    public By getAlis() {
        return alis;
    }

    public By getMerkezBank() {
        return merkezBank;
    }

    public By getSonEmeliyatlar() {
        return sonEmeliyatlar;
    }

    public By getHamisi() {
        return hamisi;
    }

    public By getMedaxil() {
        return medaxil;
    }

    public By getMexaric() {
        return mexaric;
    }

    public By getOdemisinStatusu() {
        return odemisinStatusu;
    }

    public By getKocurmeVeOdenisler() {
        return kocurmeVeOdenisler;
    }

    public By getBankdaxiliButton() {
        return bankdaxiliButton;
    }

    public By getOdenisDetallariText() {
        return odenisDetallariText;
    }

    public By getMexaricHesabiDropdownArrow() {
        return mexaricHesabiDropdownArrow;
    }

    public By getAmountInput() {
        return amountInput;
    }

    public By getUmumiDetallarText() {
        return umumiDetallarText;
    }

    public By getAlanHesabInput() {
        return alanHesabInput;
    }

    public By getBeneficiaryText() {
        return beneficiaryText;
    }

    public By getVoenText() {
        return voenText;
    }

    public By getTeyinVatText() {
        return teyinVatText;
    }

    public By getContractNumberInput() {
        return contractNumberInput;
    }

    public By getPaymentPurposeInput() {
        return paymentPurposeInput;
    }

    public By getFileUploadInput() {
        return fileUploadInput;
    }

    public By getSaveAsTemplateButton() {
        return saveAsTemplateButton;
    }

    public By getDavamEtButton() {
        return davamEtButton;
    }

    public By getOperationConfirmationText() {
        return operationConfirmationText;
    }

    public By getPaymentTypeText() {
        return paymentTypeText;
    }

    public By getDateText() {
        return dateText;
    }

    public By getCommissionText() {
        return commissionText;
    }

    public By getAlanHesabText() {
        return alanHesabText;
    }

    public By getBeneficiaryName() {
        return beneficiaryName;
    }

    public By getBeneficiaryVoen() {
        return beneficiaryVoen;
    }

    public By getTeyinAtText() {
        return teyinAtText;
    }

    public By getImzayaGonderButton() {
        return imzayaGonderButton;
    }

    public By getImzalaButton() {
        return imzalaButton;
    }

    public By getCloseButton() {
        return closeButton;
    }

    public By getOtpFields() {
        return otpFields;
    }

    public By getOtpSubmitButton() {
        return otpSubmitButton;
    }

    public By getSuccessfulOperationText1() {
        return successfulOperationText1;
    }

    public By getSuccessfulOperationText2() {
        return successfulOperationText2;
    }

    public By getTransferAndPaymentsButton() {
        return transferAndPaymentsButton;
    }

    public By getOwnAccountsButton() {
        return ownAccountsButton;
    }

    public By getOutgoingAccountDropdown() {
        return outgoingAccountDropdown;
    }

    public By getIncomingAccountDropdown() {
        return incomingAccountDropdown;
    }

    public By getAmountInputPlase() {
        return amountInputPlase;
    }

    public By getPaymentPurposeInputPlase() {
        return paymentPurposeInputPlase;
    }

    public By getContinueButton() {
        return continueButton;
    }

    public By getSignButton() {
        return signButton;
    }

    public By getClosedButton() {
        return closedButton;
    }

    public By getOtpField1() {
        return otpField1;
    }

    public By getOtpField2() {
        return otpField2;
    }

    public By getOtpField3() {
        return otpField3;
    }

    public By getOtpField4() {
        return otpField4;
    }

    public By getTransferAndPaymentButton() {
        return transferAndPaymentButton;
    }

    public By getTransferAndPaymentsText() {
        return transferAndPaymentsText;
    }

    public By getWithinCountryButton() {
        return withinCountryButton;
    }

    public By getOdenishDetallariText() {
        return odenishDetallariText;
    }

    public By getAllDropdowns() {
        return allDropdowns;
    }

    public By getCariHesabOption() {
        return cariHesabOption;
    }

    public By getOutgoAccountDropdown() {
        return outgoAccountDropdown;
    }

    public By getCommissionAccountDropdown() {
        return commissionAccountDropdown;
    }

    public By getAmountInpu() {
        return amountInpu;
    }

    public By getUmumiDetallarTexti() {
        return umumiDetallarTexti;
    }

    public By getOdenishProsesiNovuText() {
        return odenishProsesiNovuText;
    }

    public By getOdenishProsesiNovuDropdown() {
        return odenishProsesiNovuDropdown;
    }

    public By getOdenishProsesiNovuOptionAzips() {
        return odenishProsesiNovuOptionAzips;
    }

    public By getMushteriTipiText() {
        return mushteriTipiText;
    }

    public By getMushteriTipiDropdown() {
        return mushteriTipiDropdown;
    }

    public By getMushteriTipiOptionFiziki() {
        return mushteriTipiOptionFiziki;
    }

    public By getBeneficiarBankKoduText() {
        return beneficiarBankKoduText;
    }

    public By getBeneficiarBankKoduIcon() {
        return beneficiarBankKoduIcon;
    }

    public By getBeneficiarBankKoduAdiText() {
        return beneficiarBankKoduAdiText;
    }

    public By getBeneficiarBankOptionKapital() {
        return beneficiarBankOptionKapital;
    }

    public By getBeneficiarBankAdiText() {
        return beneficiarBankAdiText;
    }

    public By getBeneficiarBankHesabText() {
        return beneficiarBankHesabText;
    }

    public By getBeneficiarCheckbox() {
        return beneficiarCheckbox;
    }

    public By getBeneficiarVoenText() {
        return beneficiarVoenText;
    }

    public By getBeneficiarNameText() {
        return beneficiarNameText;
    }

    public By getBeneficiarNameInput() {
        return beneficiarNameInput;
    }

    public By getBeneficiarHesabNomresiText() {
        return beneficiarHesabNomresiText;
    }

    public By getBeneficiarHesabNomresiInput() {
        return beneficiarHesabNomresiInput;
    }

    public By getTeyinataElaveText() {
        return teyinataElaveText;
    }

    public By getContractNumberText() {
        return contractNumberText;
    }

    public By getContractNumberInpu() {
        return contractNumberInpu;
    }

    public By getOdenishTeyinatiText() {
        return odenishTeyinatiText;
    }

    public By getOdenishTeyinatiInput() {
        return odenishTeyinatiInput;
    }

    public By getElavelerText() {
        return elavelerText;
    }

    public By getElavelerUploadButton() {
        return elavelerUploadButton;
    }

    public By getShablonButton() {
        return shablonButton;
    }

    public By getDavamEtButtonu() {
        return davamEtButtonu;
    }

    public By getGeriQayitButton() {
        return geriQayitButton;
    }

    public By getImzayaGonderButtonu() {
        return imzayaGonderButtonu;
    }

    public By getImzalaButtonu() {
        return imzalaButtonu;
    }

    public By getBaglaButton() {
        return baglaButton;
    }

    public By getYoxlamaKoduText() {
        return yoxlamaKoduText;
    }

    public By getAsanImzaText() {
        return asanImzaText;
    }

    public By getOtpFieldi1() {
        return otpFieldi1;
    }

    public By getOtpFieldi2() {
        return otpFieldi2;
    }

    public By getOtpFieldi3() {
        return otpFieldi3;
    }

    public By getOtpFieldi4() {
        return otpFieldi4;
    }

    public By getOtpSubmitButtonu() {
        return otpSubmitButtonu;
    }

    public By getSuccessMessage() {
        return successMessage;
    }

    public By getSuccessMessageAsan() {
        return successMessageAsan;
    }

    public By getHesablarVeKartlarButton() {
        return hesablarVeKartlarButton;
    }

    public By getHesablarVeKartlarText() {
        return hesablarVeKartlarText;
    }

    public By getYeloIconu() {
        return yeloIconu;
    }

    public By getTarixceButtonu() {
        return tarixceButtonu;
    }

    public By getBildirishButtonu() {
        return bildirishButtonu;
    }

    public By getHesablarButton() {
        return hesablarButton;
    }

    public By getHesabIconSvg() {
        return hesabIconSvg;
    }

    public By getBalansText() {
        return balansText;
    }

    public By getAktivText() {
        return aktivText;
    }

    public By getHesabMedaxilButton() {
        return hesabMedaxilButton;
    }

    public By getKocurmeVeOdenislerText() {
        return kocurmeVeOdenislerText;
    }

    public By getRekvizitlerButton() {
        return rekvizitlerButton;
    }

    public By getRekvizitlerCloseButton() {
        return rekvizitlerCloseButton;
    }

    public By getCixarishButtonu() {
        return cixarishButtonu;
    }

    public By getCixarishCloseButton() {
        return cixarishCloseButton;
    }

    public By getBloklashdirilmisMeblegText() {
        return bloklashdirilmisMeblegText;
    }

    public By getKartlarButton() {
        return kartlarButton;
    }

    public By getOdənişDetalları() {
        return odənişDetalları;
    }

    public By getUmumiDetallar() {
        return umumiDetallar;
    }

    public By getAlanHesab() {
        return alanHesab;
    }

    public By getTəyinatVəElavələr() {
        return təyinatVəElavələr;
    }

    public By getOdenishinTeyinati() {
        return odenishinTeyinati;
    }

    public By getMeharicHesabi() {
        return meharicHesabi;
    }

    public By getMebleg() {
        return mebleg;
    }

    public By getGeriQayit() {
        return geriQayit;
    }

    public By getMexaricXesabi() {
        return mexaricXesabi;
    }

    public By getMeblegText() {
        return meblegText;
    }

    public By getEmeliyyatinTestiqi() {
        return emeliyyatinTestiqi;
    }

    public By getKocurmeVeOdenishinTipi() {
        return kocurmeVeOdenishinTipi;
    }

    public By getTarix() {
        return tarix;
    }

    public By getMeharicHesab() {
        return meharicHesab;
    }

    public By getKomissiya() {
        return komissiya;
    }

    public By getAlanhesab() {
        return alanhesab;
    }

    public By getTeyinat() {
        return teyinat;
    }

    public By getShablonKimiYaddaSaxla() {
        return shablonKimiYaddaSaxla;
    }

    public By getImzayaGonder() {
        return imzayaGonder;
    }

    public By getOdenishinTeyyinati() {
        return odenishinTeyyinati;
    }

    public By getOdenishDetallari() {
        return odenishDetallari;
    }

    public By getShablonYaddaSaxla() {
        return shablonYaddaSaxla;
    }

    public By getMexaricHesabi() {
        return mexaricHesabi;
    }

    public By getAlanHesabBankDaxili() {
        return alanHesabBankDaxili;
    }

    public By getMeblegBankDaxili() {
        return meblegBankDaxili;
    }

    public By getHesabFaktura() {
        return hesabFaktura;
    }

    public By getEmelliyatTestiqi() {
        return emelliyatTestiqi;
    }

    public By getKocurmeVeOdenishler() {
        return kocurmeVeOdenishler;
    }

    public By getTarixBankDaxili() {
        return tarixBankDaxili;
    }

    public By getMexaricHesabibankDaxili() {
        return mexaricHesabibankDaxili;
    }

    public By getShablonKimiBankDaxili() {
        return shablonKimiBankDaxili;
    }

    public By getAlanHesabTexti() {
        return alanHesabTexti;
    }

    public By getBeneficiarinAdiTextiBankDaxili() {
        return beneficiarinAdiTextiBankDaxili;
    }

    public By getTeyinatBankDaxili() {
        return teyinatBankDaxili;
    }

    public By getBenesiciarVoen() {
        return benesiciarVoen;
    }

    public By getBeneficiariName() {
        return beneficiariName;
    }

    public By getElavelerDOM() {
        return elavelerDOM;
    }

    public By getEmeliyyatinTestigi() {
        return emeliyyatinTestigi;
    }

    public By getOdenishinTipi() {
        return odenishinTipi;
    }

    public By getOdnishinTarixi() {
        return odnishinTarixi;
    }

    public By getMexaricH() {
        return mexaricH;
    }

    public By getKomissiyaMexaricH() {
        return komissiyaMexaricH;
    }

    public By getMeblex() {
        return meblex;
    }

    public By getKomisia() {
        return komisia;
    }

    public By getOdenishProssesi() {
        return odenishProssesi;
    }

    public By getBeneficiarBKodu() {
        return beneficiarBKodu;
    }

    public By getBenefisiarBAdı() {
        return benefisiarBAdı;
    }

    public By getBenefsiarBHesabNömrəsi() {
        return benefsiarBHesabNömrəsi;
    }

    public By getBeneficVOEN() {
        return beneficVOEN;
    }

    public By getBenAdi() {
        return benAdi;
    }

    public By getAlanHesabB() {
        return alanHesabB;
    }

    public By getTeyinatOlkeDaxili() {
        return teyinatOlkeDaxili;
    }

    public By getElavelerOlkeDaxili() {
        return elavelerOlkeDaxili;
    }

    public By getShablonOlkeDaxili() {
        return shablonOlkeDaxili;
    }

    public By getKalkulyatorText() {
        return kalkulyatorText;
    }

    public By getReysQabagi() {
        return reysQabagi;
    }

    public By getHesabDropdownRekvizit() {
        return hesabDropdownRekvizit;
    }

    public By getRekvizitler() {
        return rekvizitler;
    }

    public By getBenAdiRekvizitler() {
        return benAdiRekvizitler;
    }

    public By getBenHesabRekvizitler() {
        return benHesabRekvizitler;
    }

    public By getBenVOENRekvizitler() {
        return benVOENRekvizitler;
    }

    public By getHesabValyutaRekvizitler() {
        return hesabValyutaRekvizitler;
    }

    public By getBankAdiRekvizitler() {
        return bankAdiRekvizitler;
    }

    public By getBankinKoduRekvizitler() {
        return bankinKoduRekvizitler;
    }

    public By getSwiftBICRekvizitler() {
        return swiftBICRekvizitler;
    }

    public By getMuxbirHesabRekvizitler() {
        return muxbirHesabRekvizitler;
    }

    public By getKopyalaRekvizitler() {
        return kopyalaRekvizitler;
    }

    public By getRekvizitleriBaglaButton() {
        return rekvizitleriBaglaButton;
    }

    public By getFaylinFormatiDropdown() {
        return faylinFormatiDropdown;
    }

    public By getPeriodDropdown() {
        return periodDropdown;
    }

    public By getMenbeDropdown() {
        return menbeDropdown;
    }

    public By getSatishDropDown() {
        return satishDropDown;
    }

    public By getAlishDropdown() {
        return alishDropdown;
    }

    public By getCalkulyatorStatus() {
        return calkulyatorStatus;
    }

    public By getCalkulyatorCloseButton() {
        return calkulyatorCloseButton;
    }
}



