import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class PetstoreSeleniumTest {

    private WebDriver driver;

    @BeforeEach
    void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.setBinary("/usr/bin/chromium");

        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    void testPetstoreTitle() {
        driver.get("https://petstore.swagger.io");
        String title = driver.getTitle();
        assertTrue(title.contains("Swagger") || title.contains("Petstore"),
                "Título esperado: Swagger UI. Encontrado: " + title);
    }

    @Test
    void testPetstoreEndpointsVisible() {
        driver.get("https://petstore.swagger.io");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".swagger-ui")
                )
        );
        assertTrue(element.isDisplayed(), "A interface do Swagger deve estar visível");
    }

    @Test
    void testPetstorePetSection() {
        driver.get("https://petstore.swagger.io");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement petSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'pet')]")
                )
        );
        assertTrue(petSection.isDisplayed(), "Seção 'pet' deve estar visível");
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}