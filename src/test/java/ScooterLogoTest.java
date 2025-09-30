import org.example.MainPage;
import org.example.ForScooterPage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ScooterLogoTest {
    public WebDriver driver;
    public MainPage mainPage;
    public ForScooterPage forScooterPage;

    public String scooter = "https://qa-scooter.praktikum-services.ru/";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void TestPageTitle() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        String title = driver.getTitle();
        assertEquals("undefined", title);

        //PageObject
        mainPage = new MainPage(driver);
        forScooterPage = new ForScooterPage(driver);

        //Действия
        driver.get(scooter);
        mainPage.clickCookieButton();
        mainPage.clickOrderUpButton();
        mainPage.clickScooterLogo();

        //Проверка
        String expectedUrl = scooter;
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl);
        driver.quit();
    }

    @Test
    public void testScooterUrl() { // Проверяем, что при нажатии логотипа самоката  происходит переход на главную страницу Самоката
        driver.get("https://qa-scooter.praktikum-services.ru"); //переходим на страницу
        WebElement scooterLogo = driver.findElement(By.xpath("//img[@alt='Scooter']")); //находим элемент
        driver.findElement(By.xpath("//img[@alt='Scooter']")).click(); //нажимаем
        String expectedUrl = scooter;
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl);
        driver.quit();
    }

    @Test
    public void testYandexUrl() { //Проверяем, что при нажатии на лого Яндекс происходит переход на главную страницу Яндекс
        driver.get("https://qa-scooter.praktikum-services.ru");
        WebElement yandexLogo = driver.findElement(By.xpath("//img[@alt='Yandex']"));
        yandexLogo.click();
        List<String> windows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(windows.get(1)); //переключаемся на новую вкладку
        String expectedUrl = "https://yandex.ru/";
        String actualUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, actualUrl, "Открывается другая страница: " + actualUrl);
        driver.quit();
    }
    @AfterEach
    void teardown() {    //Закрытие браузера
     if (driver != null) {
        driver.quit();
     }
   }
}
