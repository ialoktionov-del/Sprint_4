import pages.HomePageScooter;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class FAQListTest {

    private WebDriver driver;
    private final String question;
    private final String answerFragment;

    public FAQListTest(String question, String answerFragment) {
        this.question = question;
        this.answerFragment = answerFragment;
    }

    @Parameterized.Parameters
    public static Object[][] getFAQData() {
        return new Object[][] {
                {"Сколько это стоит? И как оплатить?", "Сутки — 400 рублей. Оплата курьеру"},
                {"Хочу сразу несколько самокатов! Так можно?", "Пока что у нас так: один заказ — один самокат"},
                {"Как рассчитывается время аренды?", "Допустим, вы оформляете заказ на 8 мая"},
                {"Можно ли заказать самокат прямо на сегодня?", "Только начиная с завтрашнего дня. Но скоро"},
                {"Можно ли продлить заказ или вернуть самокат раньше?", "Пока что нет! Но если что-то срочное"},
                {"Вы привозите зарядку вместе с самокатом?", "Самокат приезжает к вам с полной зарядкой"},
                {"Можно ли отменить заказ?", "Да, пока самокат не привезли. Штрафа не будет"},
                {"Я жизу за МКАДом, привезёте?", "Да, обязательно. Всем самокатов!"}
        };
    }

    @Before
    public void setWebDriver() {
        driver = new ChromeDriver();
    }

    // Проверка выпадающего списка FAQ на главной странице
    @Test
    public void faqListTestChrome() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HomePageScooter objHomePage = new HomePageScooter(driver);
        WebElement faqElement = objHomePage.elementInFAQ(question);
        assertNotNull("Вопрос '"+question+"' отсутствует в списке FAQ", faqElement);
        if (faqElement != null) {
            assertTrue("Вопрос '"+question+"' не раскрывается",
                    objHomePage.isQuestionExpandAfterClick(question));
            String faqAnswer = objHomePage.faqAnswer(question);
            assertTrue("Ответ на вопрос '"+question+"' не содержит ожидаемый текст '"+answerFragment+"'",
                    faqAnswer.contains(answerFragment));
        }
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
