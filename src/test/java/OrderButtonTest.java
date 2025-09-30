import org.example.MainPage;
import org.example.ForScooterPage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OrderButtonTest {
    private WebDriver driver;
    private MainPage mainPage;
    private ForScooterPage forScooterPage;
    public static final String SCOOTER = "https://qa-scooter.praktikum-services.ru/";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        WebDriverManager.firefoxdriver().setup();
        driver = new ChromeDriver();
        driver = new FirefoxDriver();
        mainPage = new MainPage(driver);
        forScooterPage = new ForScooterPage(driver);
        driver.get(SCOOTER);
        mainPage.clickCookieButton();
        driver.manage().window().maximize();
    }

    @Test
    public void testSecondOrderButton() {
        mainPage.scrollToOrderDownButtonAndClick(); //Скролл и клик на нижнюю кнопку "Заказать" на главной странице
        forScooterPage.assertOrderDoneTextVisible(); //Проверяется наличие текста "Для кого самокат"
    }

    @AfterEach
    void teardown() { //закрытие браузера
        if (driver != null) {
            driver.quit();
        }
    }
}
