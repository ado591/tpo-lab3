package domaintools

import domaintools.pages.HomePage
import io.github.bonigarcia.wdm.WebDriverManager
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.firefox.FirefoxOptions
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

abstract class BaseTest {

    protected lateinit var driver: WebDriver
    protected lateinit var wait: WebDriverWait
    protected lateinit var actions: Actions

    protected val baseUrl = "https://www.domaintools.com"

    @BeforeEach
    fun setUp() {
        val browser = System.getProperty("browser", "chrome").lowercase().trim()
        driver = when (browser) {
            "firefox" -> {
                WebDriverManager.firefoxdriver().setup()
                FirefoxDriver(FirefoxOptions())
            }
            else -> {
                WebDriverManager.chromedriver().setup()
                ChromeDriver(ChromeOptions())
            }
        }
        wait = WebDriverWait(driver, Duration.ofSeconds(15))
        actions = Actions(driver)
        driver.manage().window().maximize()
    }

    @AfterEach
    fun tearDown() {
        if (::driver.isInitialized) driver.quit()
    }

    protected fun homePage(): HomePage = HomePage(driver, wait, actions)
}
