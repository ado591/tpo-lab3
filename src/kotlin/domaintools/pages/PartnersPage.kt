package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class PartnersPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        const val PATH = "/partners/"
        private val BODY = By.tagName("body")
        private val H1 = By.tagName("h1")
        private val PARTNER_TEXT = By.xpath(
            "//main//*[contains(translate(normalize-space(),'PARTNERSHIP','partnership'),'partner')]"
        )
        private val CTA_LINK = By.xpath("//main//a | //main//button")
    }

    fun open(baseUrl: String): PartnersPage {
        driver.get("$baseUrl$PATH")
        wait.until(ExpectedConditions.presenceOfElementLocated(BODY))
        return this
    }

    fun h1Text(): String {
        wait.until(ExpectedConditions.presenceOfElementLocated(H1))
        return findVisible(H1).text
    }

    fun hasPartnerContent(): Boolean = findAll(PARTNER_TEXT).isNotEmpty()

    fun hasCtaLinks(): Boolean = findAll(CTA_LINK).isNotEmpty()
}
