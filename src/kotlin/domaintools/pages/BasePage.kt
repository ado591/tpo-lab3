package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

open class BasePage(
    protected val driver: WebDriver,
    protected val wait: WebDriverWait,
    protected val actions: Actions
) {
    fun currentUrl(): String = driver.currentUrl
    fun pageSource(): String = driver.pageSource
    fun title(): String = driver.title

    protected fun findVisible(by: By): WebElement =
        wait.until(ExpectedConditions.visibilityOfElementLocated(by))

    protected fun findPresent(by: By): WebElement =
        wait.until(ExpectedConditions.presenceOfElementLocated(by))

    protected fun findClickable(by: By): WebElement =
        wait.until(ExpectedConditions.elementToBeClickable(by))

    protected fun findAll(by: By): List<WebElement> =
        driver.findElements(by)

    protected fun hoverOver(element: WebElement) {
        actions.moveToElement(element).perform()
    }

    protected fun waitUrl(substring: String) {
        wait.until(ExpectedConditions.urlContains(substring))
    }

    protected fun scrollIntoView(element: WebElement) {
        (driver as JavascriptExecutor).executeScript(
            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
            element
        )
    }

    protected fun jsClick(element: WebElement) {
        (driver as JavascriptExecutor).executeScript("arguments[0].click();", element)
    }

    protected fun clickSafely(by: By): WebElement {
        val element = findClickable(by)
        scrollIntoView(element)
        try {
            element.click()
        } catch (e: Exception) {
            jsClick(element)
        }
        return element
    }

    protected fun navigateViaLink(by: By, urlSubstring: String) {
        val js = driver as JavascriptExecutor
        val href = runCatching {
            findAll(by).firstOrNull()?.getAttribute("href")
        }.getOrNull()
            ?: js.executeScript(
                "return Array.from(document.querySelectorAll('a[href]'))" +
                    ".map(a => a.href).find(h => h.includes(arguments[0])) || null",
                urlSubstring
            ) as? String
            ?: throw org.openqa.selenium.NoSuchElementException(
                "Link with href containing '$urlSubstring' not found in DOM"
            )
        js.executeScript("window.location.href = arguments[0]", href)
        waitUrl(urlSubstring)
    }
}
