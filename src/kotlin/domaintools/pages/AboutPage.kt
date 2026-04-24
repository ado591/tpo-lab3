package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class AboutPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val BODY = By.tagName("body")
        const val PATH = "/company/"
    }

    fun open(baseUrl: String): AboutPage {
        driver.get("$baseUrl$PATH")
        wait.until(ExpectedConditions.presenceOfElementLocated(BODY))
        return this
    }
}
