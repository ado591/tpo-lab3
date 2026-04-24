package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class PlatformPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        const val PATH = "/platform/"
        private val H1 = By.tagName("h1")
        private val BODY = By.tagName("body")
        private val DEMO_BTN = By.xpath(
            "//*[contains(normalize-space(),'Request a Demo') or contains(normalize-space(),'Get a Demo') or contains(normalize-space(),'Request Demo')]" +
                "[self::a or self::button]"
        )
    }

    fun open(baseUrl: String): PlatformPage {
        driver.get("$baseUrl$PATH")
        wait.until(ExpectedConditions.presenceOfElementLocated(BODY))
        return this
    }

    fun h1Text(): String = findVisible(H1).text

    fun isDemoButtonVisible(): Boolean = findVisible(DEMO_BTN).isDisplayed

    fun clickRequestDemo(): DemoPage {
        findClickable(DEMO_BTN).click()
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")))
        return DemoPage(driver, wait, actions)
    }
}
