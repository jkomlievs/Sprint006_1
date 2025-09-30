import org.example.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DropdownParameterizedTest {

    private WebDriver driver;
    private MainPage mainPage;

    private static final String SCOOTER = "https://qa-scooter.praktikum-services.ru/";

    //Выпадающий список
    private static Stream<org.junit.jupiter.params.provider.Arguments> getListData() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of(
                        "Сутки — 400 рублей. Оплата курьеру — наличными или картой.", 0),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", 1),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", 2),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Только начиная с завтрашнего дня. Но скоро станем расторопнее.", 3),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", 4),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", 5),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", 6),
                org.junit.jupiter.params.provider.Arguments.of(
                        "Да, обязательно. Всем самокатов! И Москве, и Московской области.", 7)
        );
    }

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);

        driver.get(SCOOTER);
        driver.manage().window().maximize();
        mainPage.clickCookieButton();
        mainPage.scrollToTable();
    }

    @ParameterizedTest
    @MethodSource("getListData")
    void testDropdown(String expected, int index) {
        mainPage.clickClosedDropdownByIndex(index);
        assertEquals(expected, mainPage.getTextFromTextInputByIndex(index));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}