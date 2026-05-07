package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.Keys
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class SearchComponent(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val SEARCH_TOGGLE = By.cssSelector(".search-enable, [class*='search-enable']")
        private val SEARCH_INPUT = By.cssSelector("input[name='query']")
        private val SEARCH_FORM = By.cssSelector("form[action='/search']")
    }

    fun openSearchInput(): SearchComponent {
        runCatching {
            findAll(SEARCH_TOGGLE).firstOrNull()?.let { toggle ->
                scrollIntoView(toggle)
                try { toggle.click() } catch (e: Exception) { jsClick(toggle) }
            }
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_INPUT))
        return this
    }

    fun typeQuery(text: String): SearchComponent {
        retryOnStale {
            val input = visibleSearchInput()
            scrollIntoView(input)
            (driver as JavascriptExecutor).executeScript(
                "arguments[0].focus(); arguments[0].value = '';",
                input
            )
            input.sendKeys(text)
        }
        return this
    }

    fun submit(): SearchResultsPage {
        retryOnStale {
            val input = visibleSearchInput()
            try {
                input.sendKeys(Keys.ENTER)
            } catch (e: Exception) {
                val form = findAll(SEARCH_FORM).firstOrNull { it.isDisplayed }
                form?.submit() ?: error("Search form not found")
            }
        }
        wait.until(ExpectedConditions.urlContains("/search"))
        return SearchResultsPage(driver, wait, actions)
    }

    fun searchInputValue(): String = visibleSearchInput().getAttribute("value") ?: ""

    private fun visibleSearchInput(): WebElement {
        return wait.until<WebElement?> { _ ->
            findAll(SEARCH_INPUT).firstOrNull { it.isDisplayed && it.isEnabled }
                ?: findAll(SEARCH_INPUT).firstOrNull()
        }!!
    }

    private fun retryOnStale(action: () -> Unit) {
        var attempts = 0
        while (true) {
            try {
                action()
                return
            } catch (e: StaleElementReferenceException) {
                if (++attempts >= 3) throw e
            }
        }
    }
}

class SearchResultsPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val HEADING = By.xpath("//h1[normalize-space()='Search Results']")
        private val RESULT_LINKS = By.cssSelector("main a, .search-results a, [class*='result'] a")
    }

    fun isOnResultsPage(): Boolean = currentUrl().contains("/search", ignoreCase = true)

    fun headingText(): String = findVisible(HEADING).text

    fun queryParam(): String {
        val url = currentUrl()
        val q = url.substringAfter("query=", "").substringBefore("&")
        return java.net.URLDecoder.decode(q, "UTF-8").replace("+", " ")
    }

    fun hasAnyResults(): Boolean = findAll(RESULT_LINKS).any { it.isDisplayed }

    fun pageTitle(): String = title()
}
