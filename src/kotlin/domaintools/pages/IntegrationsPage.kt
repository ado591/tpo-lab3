package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class IntegrationsPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val H1 = By.tagName("h1")
        private val BODY = By.tagName("body")
        private val INTEGRATION_ITEMS = By.cssSelector(
            "a[href*='integrations'], .integration-card, .partner-logo, img[alt]"
        )
        const val PATH = "/integrations/"
    }

    fun open(baseUrl: String): IntegrationsPage {
        driver.get("$baseUrl$PATH")
        wait.until(ExpectedConditions.presenceOfElementLocated(BODY))
        return this
    }

    fun h1Text(): String {
        wait.until(ExpectedConditions.presenceOfElementLocated(H1))
        return findVisible(H1).text
    }

    fun integrationItems(): List<WebElement> = findAll(INTEGRATION_ITEMS)
}
