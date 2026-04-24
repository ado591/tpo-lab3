package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class FooterComponent(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val FOOTER = By.tagName("footer")
        private val PRIVACY_LINK = By.xpath(
            "//footer//a[contains(normalize-space(),'Privacy') or contains(@href,'privacy')]"
        )
        private val TERMS_LINK = By.xpath(
            "//footer//a[contains(normalize-space(),'Terms') or contains(@href,'terms')]"
        )
        private val LINKEDIN_LINK = By.xpath("//footer//a[contains(@href,'linkedin')]")
        private val TWITTER_LINK = By.xpath(
            "//footer//a[contains(@href,'twitter') or contains(@href,'x.com')]"
        )
        private val ALL_LINKS = By.xpath("//footer//a[@href]")
    }

    fun isPresent(): Boolean {
        findPresent(FOOTER)
        return true
    }

    fun text(): String = findPresent(FOOTER).text

    fun privacyPolicyLink(): WebElement =
        wait.until(ExpectedConditions.presenceOfElementLocated(PRIVACY_LINK))

    fun termsLink(): WebElement =
        wait.until(ExpectedConditions.presenceOfElementLocated(TERMS_LINK))

    fun linkedInLink(): WebElement =
        wait.until(ExpectedConditions.presenceOfElementLocated(LINKEDIN_LINK))

    fun twitterLink(): WebElement =
        wait.until(ExpectedConditions.presenceOfElementLocated(TWITTER_LINK))

    fun navigationLinks(): List<WebElement> = findAll(ALL_LINKS)

    fun clickPrivacyPolicy(): BasePage {
        findClickable(PRIVACY_LINK).click()
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")))
        return BasePage(driver, wait, actions)
    }
}
