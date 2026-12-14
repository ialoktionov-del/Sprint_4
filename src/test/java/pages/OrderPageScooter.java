package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.interactions.Actions;

// страница оформления заказа
public class OrderPageScooter {

    private WebDriver driver;

    // форма заказа
    private By orderForm = By.xpath(".//div[contains(@class, 'Order_Form')]");
    // поле ввода имени
    private By firstNameInput = By.xpath(".//input[@placeholder='* Имя']");
    // поле ввода фамилиии
    private By secondNameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    // поле ввода адреса
    private By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // поле ввода станции метро
    private By metroStationInput = By.xpath(".//input[@placeholder='* Станция метро']");
    // поле ввода телефона
    private By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    // кнопка "Далее"
    private By nextButton = By.xpath(".//button[text()='Далее']");
    // поле ввода даты доставки
    private By dateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // поле ввода срока аренды
    private By rentTermInput = By.xpath(".//div[text()='* Срок аренды']");
    // варианты срока аренды
    private By[] rentTermOptions = {By.xpath(".//div[text()='сутки']"),
                                    By.xpath(".//div[text()='двое суток']"),
                                    By.xpath(".//div[text()='трое суток']"),
                                    By.xpath(".//div[text()='четверо суток']"),
                                    By.xpath(".//div[text()='пятеро суток']"),
                                    By.xpath(".//div[text()='шестеро суток']"),
                                    By.xpath(".//div[text()='семеро суток']")};
    // чекбокс "чёрный жемчуг" (опц.)
    private By blackCheckbox = By.xpath(".//label[text()='чёрный жемчуг']");
    // чекбокс "серая безысходность" (опц.)
    private By greyCheckbox = By.xpath(".//label[text()='серая безысходность']");
    // комментарий для курьера (опц.)
    private By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    // кнопка "Заказать" внизу страницы
    private By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    // кнопка "Да" в окне "Хотите оформить заказ?"
    private By yesButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Да']");
    // окно с сообщением об успешном создании заказа
    private By orderPlacedWindow = By.xpath(".//div[text()='Заказ оформлен']");
    // кнопка принятия куки
    private By cookieButton = By.xpath(".//button[text()='да все привыкли']");


    public OrderPageScooter(WebDriver driver){
        this.driver = driver;
    }

    //
    public boolean isOrderFormPresent() {
        return !driver.findElements(orderForm).isEmpty();
    }

    // заполнить форму заказа, подтвердить и проверить,
    // появилось ли всплывающее окно с сообщением об успешном создании заказа
    public boolean isOrderPlacedWindowAppearAfterFormFill(String firstName, String secondName,
                                                        String address, String metroStation,
                                                        String phone, String date,
                                                        int rentTermOptionNumber, boolean isBlack,
                                                        boolean isGrey, String comment) {
        if (!driver.findElements(cookieButton).isEmpty()) {  // закрыть окно принятия куки
            driver.findElement(cookieButton).click();
        }
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(secondNameInput).sendKeys(secondName);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroStationInput).click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(".//div[text()='"+metroStation+"']/parent::button")));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",
                driver.findElement(By.xpath(".//div[text()='"+metroStation+"']/parent::button")));
        driver.findElement(By.xpath(".//div[text()='"+metroStation+"']/parent::button")).click();
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
        driver.findElement(dateInput).sendKeys(date);
        new Actions(driver).moveToElement(driver.findElement(By.id("root")),
                        5, driver.findElement(By.id("root")).getSize().height / 2)
                .click().perform();  // убрать фокус с поля даты
        driver.findElement(rentTermInput).click();
        driver.findElement(rentTermOptions[rentTermOptionNumber]).click();
        if (isBlack) {
            driver.findElement(blackCheckbox).click();
        }
        if (isGrey) {
            driver.findElement(greyCheckbox).click();
        }
        driver.findElement(commentInput).sendKeys(comment);
        driver.findElement(orderButton).click();
        driver.findElement(yesButton).click();
        return !driver.findElements(orderPlacedWindow).isEmpty();
    }
}
