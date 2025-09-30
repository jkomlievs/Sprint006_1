import org.example.AboutRentPage;
import org.example.MainPage;
import org.example.ForScooterPage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.stream.Stream;

//Заказ самоката. Весь флоу позитивного сценария. Обрати внимание, что есть две точки входа в сценарий: кнопка «Заказать» вверху страницы и внизу.
//Из чего состоит позитивный сценарий:
//Нажать кнопку «Заказать». На странице две кнопки заказа.
//Заполнить форму заказа.
//Проверить, что появилось всплывающее окно с сообщением об успешном создании заказа.

public class OrderParameterizedTest {
    private WebDriver driver;
    private MainPage mainPage;
    private ForScooterPage forScooterPage;
    private AboutRentPage aboutRentPage;

    private static final String SCOOTER = "https://qa-scooter.praktikum-services.ru/"; //главная страница

    // Источник данных
    static Stream<org.junit.jupiter.params.provider.Arguments> getOrderData() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of("Елена", "Иванова", "Москва", "70000000000", "26.09.2025", "Как можно скорее!"),
                org.junit.jupiter.params.provider.Arguments.of("Анатолий", "Петров", "Саратов", "89000000000", "26.10.2025", "Привезите срочно"),
                org.junit.jupiter.params.provider.Arguments.of("Самокат", "Самокатович", "Саратов", "89000000001", "01.09.2025", "позвоните")
        );
    }

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        mainPage = new MainPage(driver);
        forScooterPage = new ForScooterPage(driver);
        aboutRentPage = new AboutRentPage(driver);

        driver.get(SCOOTER);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();
    }

    @ParameterizedTest
    @MethodSource("getOrderData")
    //заполняется форма для кого самокат
    void testFullOrderByFirstButton(String firstName, String lastName, String address,
                                    String phoneNumber, String deliveryDate, String comment) {
        mainPage.clickOrderUpButton(); //Клик на верхнюю кнопку "Заказать" на главной странице

        forScooterPage.fillOrderForm1(firstName, lastName, address, phoneNumber); //Заполняется форма "Для кого самокат"
        forScooterPage.nextButtonClick(); //кнопка Далее

        aboutRentPage.fillOrderForm2(deliveryDate, comment); //Заполняется форма "Про аренду"

        aboutRentPage.clickPlaceOrderButton();  //Клик на кнопку "Заказать"

        aboutRentPage.clickYesButton(); //Клик на кнопку "Да"

        // Проверки
        aboutRentPage.assertCheckStatusButtonVisible();
        aboutRentPage.assertOrderDoneTextVisible();
    }

    @AfterEach
    void teardown() { //закрываем браузер
        if (driver != null) {
            driver.quit();
        }
    }
}
