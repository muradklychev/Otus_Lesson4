package test.java.pages;

import pages.BasePage;
import test.java.pages.SubmittedFormPage;
import test.java.config.TestConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class LargeFormPage extends BasePage {
    private static final String PAGE_PATH = "/large_form";
    @FindBy(id = "large-form")
    private WebElement form;
    @FindBy(id = "first-name")
    private WebElement firstName;
    @FindBy(id = "last-name")
    private WebElement lastName;
    @FindBy(name = "email")
    private WebElement email;
    @FindBy(name = "password")
    private WebElement password;
    @FindBy(name = "nickname")
    private WebElement nickname;
    @FindBy(id = "birthday")
    private WebElement birthday;
    @FindBy(name = "age")
    private WebElement age;
    @FindBy(id = "country")
    private WebElement country;
    @FindBy(name = "languages[]")
    private WebElement languages;
    @FindBy(id = "bio")
    private WebElement bio;
    @FindBy(css = "input.interest")
    private List<WebElement> interests;
    @FindBy(id = "terms")
    private WebElement terms;
    @FindBy(css = "input[type=radio][value=phone]")
    private WebElement contactPhone;
    @FindBy(id = "experience")
    private WebElement experience;
    @FindBy(name = "color")
    private WebElement color;
    @FindBy(id = "submit")
    private WebElement submit;
    public LargeFormPage(WebDriver driver) {
        super(driver);
    }
    public LargeFormPage open() {
        String url = TestConfig.baseUrl() + PAGE_PATH;
        log.info("Открываю страницу {}", url);
        driver.get(url);
        wait.until(d -> form.isDisplayed());
        return this;
    }
    public LargeFormPage fillAccount(String firstNameValue, String lastNameValue,
                                     String emailValue, String passwordValue, String nicknameValue) {
        type(firstName, firstNameValue, "First name");
        type(lastName, lastNameValue, "Last name");
        type(email, emailValue, "Email");
        type(password, passwordValue, "Password");
        type(nickname, nicknameValue, "Nickname");
        return this;
    }
    public LargeFormPage fillDetails(String birthdayValue, String ageValue, String countryValue,
                                     List<String> languageValues, String bioValue) {
        setValueByJs(birthday, birthdayValue, "Birthday");
        type(age, ageValue, "Age");
        selectValue(country, countryValue, "Country");
        selectMultipleByVisibleText(languages, languageValues, "Languages");
        type(bio, bioValue, "About you");
        return this;
    }
    public LargeFormPage fillPreferences(String experienceValue, String colorValue) {
        contactPhone.click();
        log.info("Выбрал Contact me by: Phone");
        setValueByJs(experience, experienceValue, "Years of experience");
        setValueByJs(color, colorValue, "Favorite color");
        checkAll(interests, "interests");
        return this;
    }
    public LargeFormPage acceptTerms() {
        terms.click();
        log.info("Отметил чекбокс 'I accept the terms'");
        return this;
    }
    public String enteredPassword() {
        return password.getAttribute("value");
    }
    public SubmittedFormPage submit() {
        wait.until(d -> submit.isEnabled());
        submit.click();
        log.info("Нажал кнопку Submit");
        return new SubmittedFormPage(driver);
    }
}