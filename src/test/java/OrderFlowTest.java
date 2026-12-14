import pages.HomePageScooter;
import pages.OrderPageScooter;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class OrderFlowTest {

    private WebDriver driver;
    private HomePageScooter objHomePage;
    private OrderPageScooter objOrderPage;

    private final boolean isOrderButtonBottom;  // нажимается кнопка "Заказать" внизу или вверху страницы
    private final String firstName;
    private final String secondName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String date;
    private final int rentTermOptionNumber;
    private final boolean isBlack;
    private final boolean isGrey;
    private final String comment;

    public OrderFlowTest(boolean isOrderButtonBottom, String firstName,
                         String secondName, String address, String metroStation, String phone, String date,
                         int rentTermOptionNumber, boolean isBlack, boolean isGrey, String comment) {
        this.isOrderButtonBottom = isOrderButtonBottom;
        this.firstName = firstName;
        this.secondName = secondName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.date = date;
        this.rentTermOptionNumber = rentTermOptionNumber;
        this.isBlack = isBlack;
        this.isGrey = isGrey;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getInputData() {
        return new Object[][] {
                {false, "Виктория", "Анненкова", "ул. Лестева, 12", "Шаболовская",
                        "+79876543210", "25.12.2026", 3, false, false, ""},
                {true, "Александр", "Князев", "Сиреневый бульвар, 35", "Щёлковская",
                        "+79998887766", "26.12.2026", 6, true, false, "3-й подъезд"},
                {true, "Евгения", "Руденко", "ул. Лобачевского, 28", "Раменки",
                        "+79998885544", "27.12.2026", 0, true, true, "1-й подъезд"}
        };
    }

    @Before
    public void setWebDriver() {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.praktikum-services.ru/");
        objHomePage = new HomePageScooter(driver);
        objOrderPage = new OrderPageScooter(driver);
    }

    // Позитивный сценарий теста заказа самоката
    @Test
    public void orderFlowTest() {
        if (isOrderButtonBottom) {
            objHomePage.clickOrderButtonBottom();
        } else {
            objHomePage.clickOrderButtonTop();
        }
        assertTrue("Форма заказа не отображается", objOrderPage.isOrderFormPresent());
        boolean isOrderPlaced = objOrderPage.isOrderPlacedWindowAppearAfterFormFill(firstName, secondName, address,
                metroStation, phone, date, rentTermOptionNumber, isBlack, isGrey, comment);
        assertTrue("Невозможно подтвердить заказ", isOrderPlaced);
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
