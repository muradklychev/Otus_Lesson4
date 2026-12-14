package tests.java.tests;

import test.java.config.TestConfig;
import test.java.driver.WebDriverFactory;
import test.java.pages.LargeFormPage;
import test.java.pages.SubmittedFormPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LargeFormTest {
    private static final String LAST_NAME = "Doe";
    private static final String NICKNAME = "nickname1";
    private static final String BIRTHDAY = "1990-01-01";
    private static final String AGE = "30";
    private static final String COUNTRY = "us";
    private static final List<String> LANGUAGES = List.of("English", "German");
    private static final String BIO = "Автотест заполняет большую форму";
    private static final String EXPERIENCE = "10";
    private static final String COLOR = "#00ff00";
    private WebDriver driver;
    private LargeFormPage formPage;
    @BeforeEach
    void setUp() {
        driver = WebDriverFactory.createChrome();
        formPage = new LargeFormPage(driver);
    }
    @Test
    @DisplayName("Заполнение большой формы, проверка пароля и отправка")
    void fillLargeFormAndSubmit() {
        String username = TestConfig.username();
        String password = TestConfig.password();
        formPage
                .open()
                .fillAccount(username, LAST_NAME, username + "@example.com", password, NICKNAME)
                .fillDetails(BIRTHDAY, AGE, COUNTRY, LANGUAGES, BIO)
                .fillPreferences(EXPERIENCE, COLOR)
                .acceptTerms();
        assertEquals(password, formPage.enteredPassword(),
                "Введённый пароль должен сохраниться в поле Password");
        SubmittedFormPage submittedPage = formPage.submit();
        assertEquals("Form Submitted", submittedPage.resultTitle(),
                "Форма должна быть отправлена");
        Map<String, String> data = submittedPage.submittedData();
        assertEquals(username, data.get("first_name"), "First name должен совпадать с введённым");
        assertEquals(LAST_NAME, data.get("last_name"), "Last name должен совпадать с введённым");
        assertEquals(username + "@example.com", data.get("email"), "Email должен совпадать с введённым");
        assertEquals(BIRTHDAY, data.get("birthday"), "Birthday должен совпадать с введённым");
        assertEquals("phone", data.get("contact"), "Contact me by должен совпадать с выбранным");
        assertEquals(EXPERIENCE, data.get("experience"), "Years of experience должен совпадать с установленным");
        assertEquals(COLOR, data.get("color"), "Favorite color должен совпадать с установленным");
        assertEquals("accepted", data.get("terms"), "Terms должны быть приняты");
        assertTrue(data.get("interests").contains("testing"), "Среди interests должен быть testing");
        assertTrue(data.get("password").matches("\\*+"),
                "Пароль на странице должен быть замаскирован звёздочками");
    }
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}