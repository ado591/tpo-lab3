package domaintools.pages

import org.openqa.selenium.By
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
}
