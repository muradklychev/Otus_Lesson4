package test.java.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubmittedFormPage extends BasePage {
    private static final By RESULT_TITLE = By.xpath("//h3[text()='Form Submitted']");
    private static final By DATA_TABLE = By.id("submitted-data");
    private static final By TABLE_ROW = By.cssSelector("#submitted-data tbody tr");
    private static final By TABLE_CELL = By.tagName("td");
    public SubmittedFormPage(WebDriver driver) {
        super(driver);
    }
    public String resultTitle() {
        WebElement title = waitForVisible(RESULT_TITLE);
        log.info("Заголовок результата: {}", title.getText());
        return title.getText();
    }
    public Map<String, String> submittedData() {
        waitForVisible(DATA_TABLE);
        Map<String, String> data = new HashMap<>();
        for (WebElement row : driver.findElements(TABLE_ROW)) {
            List<WebElement> cells = row.findElements(TABLE_CELL);
            if (cells.size() == 2) {
                data.put(cells.get(0).getText().trim(), cells.get(1).getText().trim());
            }
        }
        log.info("Данные на странице после отправки: {}", data);
        return data;
    }
}