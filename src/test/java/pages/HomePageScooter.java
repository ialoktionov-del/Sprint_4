package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.Objects;

// главная страница
public class HomePageScooter {

    private WebDriver driver;

    // кнопка "Заказать" вверху страницы
    private By orderButtonTop = By.className("Button_Button__ra12g");
    // кнопка "Заказать" внизу страницы
    private By orderButtonBottom = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    // выпадающий список FAQ
    private By questions = By.xpath(".//div[contains(@class, 'FAQ')]/div/div/div/div");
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

    // элемент списка FAQ, содержащий искомый вопрос
    public WebElement elementInFAQ(String question) {
        List<WebElement> faqList = driver.findElements(questions);
        for (int i=0; i<faqList.size(); i++) {
            if (faqList.get(i).getText().equals(question)) {
                return faqList.get(i);
            }
        }
        return null;
    }

    // присутствует ли искомый вопрос в списке FAQ
    public boolean isQuestionInFAQ(String question) {
        WebElement faqElement = elementInFAQ(question);
        return faqElement != null;
    }

    // проверить, что после нажатия на вопрос из FAQ он раскрывается
    public boolean isQuestionExpandAfterClick(String question) {
        if (!driver.findElements(cookieButton).isEmpty()) {  // закрыть окно принятия куки
            driver.findElement(cookieButton).click();
        }
        WebElement faqElement = elementInFAQ(question);
        if (faqElement != null) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", faqElement);
            faqElement.click();
            return Objects.equals(elementInFAQ(question).getAttribute("aria-expanded"), "true");
        }
        return false;
    }

    // текст ответа на искомый вопрос из FAQ
    public String faqAnswer(String question) {
        WebElement faqElement = elementInFAQ(question);
        return faqElement.findElement(By.xpath("./parent::div/following-sibling::div/p")).getText();
    }
}
