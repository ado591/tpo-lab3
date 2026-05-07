package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.TimeoutException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class HomePage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val NAV = By.tagName("nav")
        private val LOGIN_BTN = By.xpath(
            "//a[contains(normalize-space(),'Login') or contains(normalize-space(),'Log In')]"
        )
        private val PRODUCTS_MENU = By.xpath(
            "//nav//*[contains(@class,'nav_links_text') and normalize-space()='Products'] | " +
            "//nav//*[contains(normalize-space(),'Products') and (self::a or self::button or self::span)]"
        )
        private val RESOURCES_MENU = By.xpath(
            "//nav//*[contains(@class,'nav_links_text') and normalize-space()='Resources'] | " +
            "//nav//*[contains(normalize-space(),'Resources') and (self::a or self::button or self::span)]"
        )
        private val COMPANY_MENU = By.xpath(
            "//nav//*[contains(@class,'nav_links_text') and normalize-space()='Company'] | " +
            "//nav//*[contains(normalize-space(),'Company') and (self::a or self::button or self::span)]"
        )
        private val INVESTIGATIONS_LINK = By.xpath("//nav//a[contains(normalize-space(),'Investigations')]")
        private val PARTNERS_LINK = By.xpath("//a[@href='/partners' or @href='/partners/' or contains(@href,'/partners')]")
        private val DEMO_BTN = By.xpath(
            "//a[@aria-label='Request DomainTools Demo' or @href='/demo'] | " +
            "//a[contains(normalize-space(),'Demo')] | //button[contains(normalize-space(),'Demo')]"
        )
        val DEMO_LINK_ARIA_LABEL = By.xpath("//a[@aria-label='Request DomainTools Demo']")
        private val FOOTER = By.tagName("footer")
        private val COOKIE_ACCEPT_CSS = By.cssSelector(
            "#onetrust-accept-btn-handler, button[aria-label*='Accept'], button[id*='accept']"
        )
        private val COOKIE_ACCEPT_XPATH = By.xpath(
            "//button[contains(normalize-space(),'Accept All') or contains(normalize-space(),'Accept all') or contains(normalize-space(),'Accept Cookies')]"
        )
    }

    fun open(baseUrl: String): HomePage {
        driver.get(baseUrl)
        wait.until(ExpectedConditions.presenceOfElementLocated(NAV))
        return this
    }

    fun openAndWaitTitle(baseUrl: String): HomePage {
        driver.get(baseUrl)
        wait.until(ExpectedConditions.titleContains("DomainTools"))
        return this
    }

    fun isLoginButtonVisible(): Boolean = findVisible(LOGIN_BTN).isDisplayed

    fun isInvestigationsLinkClickable(): Boolean = findClickable(INVESTIGATIONS_LINK).isDisplayed

    fun openProductsDropdown(): ProductsMenuPage {
        hoverOver(findVisible(PRODUCTS_MENU))
        return ProductsMenuPage(driver, wait, actions)
    }

    fun openResourcesDropdown(): ResourcesMenuPage {
        hoverOver(findVisible(RESOURCES_MENU))
        return ResourcesMenuPage(driver, wait, actions)
    }

    fun openCompanyDropdown(): CompanyMenuPage {
        runCatching { hoverOver(findVisible(COMPANY_MENU)) }
        return CompanyMenuPage(driver, wait, actions)
    }

    fun clickPartners(): PartnersPage {
        navigateViaLink(PARTNERS_LINK, "partners")
        return PartnersPage(driver, wait, actions)
    }

    fun demoLinkAriaLabel(): String =
        findVisible(DEMO_LINK_ARIA_LABEL).getAttribute("aria-label") ?: ""

    fun clickDemo(): DemoPage {
        findClickable(DEMO_BTN).click()
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("form")))
        return DemoPage(driver, wait, actions)
    }

    fun footer(): FooterComponent {
        findPresent(FOOTER)
        return FooterComponent(driver, wait, actions)
    }

    fun dismissCookieBanner(): HomePage {
        val shortWait = WebDriverWait(driver, Duration.ofSeconds(5))
        val attempt: (By) -> Boolean = { locator ->
            try {
                val btn = shortWait.until(ExpectedConditions.elementToBeClickable(locator))
                try {
                    btn.click()
                } catch (e: Exception) {
                    (driver as JavascriptExecutor).executeScript("arguments[0].click();", btn)
                }
                true
            } catch (e: TimeoutException) {
                false
            } catch (e: Exception) {
                false
            }
        }
        if (!attempt(COOKIE_ACCEPT_CSS)) attempt(COOKIE_ACCEPT_XPATH)
        return this
    }

    fun themeToggle(): ThemeToggleComponent = ThemeToggleComponent(driver, wait, actions)

    fun accessibilityWidget(): AccessibilityWidgetComponent = AccessibilityWidgetComponent(driver, wait, actions)

    fun search(): SearchComponent = SearchComponent(driver, wait, actions)

    fun scrollToFooter(): FooterComponent {
        (driver as JavascriptExecutor).executeScript("window.scrollTo(0, document.body.scrollHeight)")
        wait.until(ExpectedConditions.presenceOfElementLocated(FOOTER))
        return FooterComponent(driver, wait, actions)
    }
}
