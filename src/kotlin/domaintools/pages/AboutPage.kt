package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class AboutPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        const val PATH = "/company/about/"
        private val BODY = By.tagName("body")
        private val H1 = By.tagName("h1")
        private val MAIN = By.tagName("main")
    }

    fun open(baseUrl: String): AboutPage {
        driver.get("$baseUrl$PATH")
        wait.until(ExpectedConditions.presenceOfElementLocated(BODY))
        return this
    }

    fun h1Text(): String {
        wait.until(ExpectedConditions.presenceOfElementLocated(H1))
        return findVisible(H1).text
    }

    fun bodyText(): String {
        val main = findAll(MAIN).firstOrNull()
        return main?.text ?: findPresent(BODY).text
    }
}
