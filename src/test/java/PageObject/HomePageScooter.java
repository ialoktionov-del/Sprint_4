package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

// главная страница
public class HomePageScooter {

    private WebDriver driver;

    // кнопка "Заказать" вверху страницы
    private By orderButtonTop = By.className("Button_Button__ra12g");
    // кнопка "Заказать" внизу страницы
    private By orderButtonBottom = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    // выпадающий список с вопросами
    private By question1 = By.xpath(".//div[contains(text(), 'Сколько это стоит')]");
    private By question2 = By.xpath(".//div[contains(text(), 'сразу несколько самокатов')]");
    private By question3 = By.xpath(".//div[contains(text(), 'Как рассчитывается время аренды')]");
    private By question4 = By.xpath(".//div[contains(text(), 'заказать самокат прямо на сегодня')]");
    private By question5 = By.xpath(".//div[contains(text(), 'продлить заказ или вернуть самокат раньше')]");
    private By question6 = By.xpath(".//div[contains(text(), 'Вы привозите зарядку')]");
    private By question7 = By.xpath(".//div[contains(text(), 'Можно ли отменить заказ')]");
    private By question8 = By.xpath(".//div[contains(text(), 'за МКАДом')]");
    private By[] questions = {question1, question2, question3, question4,
            question5, question6, question7, question8};
    // кнопка принятия куки
    private By cookieButton = By.xpath(".//button[text()='да все привыкли']");

    public HomePageScooter(WebDriver driver){
        this.driver = driver;
    }

    // нажать кнопку "Заказать" вверху страницы
    public void clickOrderButtonTop() {
        if (!driver.findElements(cookieButton).isEmpty()) {  // закрыть окно принятия куки
            driver.findElement(cookieButton).click();
        }
        driver.findElement(orderButtonTop).click();
    }

    // нажать кнопку "Заказать" внизу страницы
    public void clickOrderButtonBottom() {
        if (!driver.findElements(cookieButton).isEmpty()) {  // закрыть окно принятия куки
            driver.findElement(cookieButton).click();
        }
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",
                                                   driver.findElement(orderButtonBottom));
        driver.findElement(orderButtonBottom).click();
    }

    // проверить, что после нажатия на вопрос появляется соответствующий текст
    public String isQuestionExpandAfterClick(int i) {
        if (!driver.findElements(cookieButton).isEmpty()) {  // закрыть окно принятия куки
            driver.findElement(cookieButton).click();
        }
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",
                                                   driver.findElement(questions[i]));
        driver.findElement(questions[i]).click();
        return driver.findElement(questions[i]).getAttribute("aria-expanded");
    }

}
