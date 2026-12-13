import PageObject.HomePageScooter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

public class FAQListTest {

    private WebDriver driver;

    // Проверка выпадающего списка FAQ на главной странице в Google Chrome
    @Test
    public void faqListTestChrome() {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HomePageScooter objHomePage = new HomePageScooter(driver);
        for (int i=0; i<8; i++) {
            assertEquals("true", objHomePage.isQuestionExpandAfterClick(i));
        }
    }

    // Проверка выпадающего списка FAQ на главной странице в Firefox
    @Test
    public void faqListTestFirefox() {
        driver = new FirefoxDriver();
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HomePageScooter objHomePage = new HomePageScooter(driver);
        for (int i=0; i<8; i++) {
            assertEquals("true", objHomePage.isQuestionExpandAfterClick(i));
        }
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
