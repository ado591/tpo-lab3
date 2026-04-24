package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class ProductsMenuPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val PLATFORM_ITEM = By.xpath(
            "//*[contains(@class,'dropdown') or contains(@class,'menu') or contains(@class,'nav')]" +
                "//a[contains(normalize-space(),'Platform')]"
        )
        private val INTEGRATIONS_ITEM = By.xpath("//a[contains(normalize-space(),'Integrations')]")
        private val FEEDS_ITEM = By.xpath("//a[contains(normalize-space(),'Feeds')]")
        private val MCP_ITEM = By.xpath("//a[contains(normalize-space(),'MCP')]")
        private val PLATFORM_LINK = By.xpath(
            "//a[contains(@href,'platform') or contains(@href,'iris') or contains(normalize-space(),'Platform')]"
        )
        private val INTEGRATIONS_LINK = By.xpath("//a[contains(@href,'integrations')]")
        private val MCP_LINK = By.xpath("//a[contains(normalize-space(),'MCP') or contains(@href,'mcp')]")
    }

    fun isPlatformItemVisible(): Boolean = findVisible(PLATFORM_ITEM).isDisplayed
    fun isIntegrationsItemVisible(): Boolean = findVisible(INTEGRATIONS_ITEM).isDisplayed
    fun isFeedsItemVisible(): Boolean = findVisible(FEEDS_ITEM).isDisplayed
    fun isMcpServerItemVisible(): Boolean = findVisible(MCP_ITEM).isDisplayed

    fun clickPlatform(): PlatformPage {
        findClickable(PLATFORM_LINK).click()
        waitUrl("domaintools.com")
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")))
        return PlatformPage(driver, wait, actions)
    }

    fun clickIntegrations(): IntegrationsPage {
        findVisible(INTEGRATIONS_LINK).click()
        waitUrl("integrations")
        return IntegrationsPage(driver, wait, actions)
    }

}
