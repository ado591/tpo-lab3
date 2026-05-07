package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.NoSuchElementException
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.TimeoutException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class ThemeToggleComponent(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val TOGGLE_BTN = By.cssSelector("button[data-theme-toggle], button[title='Toggle theme']")
        private val NAV_TRIGGERS = By.cssSelector(
            "header button, header [role='button'], nav button, nav [role='button'], header [aria-haspopup], nav [aria-haspopup]"
        )
        private const val TOGGLED_CLASS = "theme-toggle--toggled"
        private val LONG_TIMEOUT = Duration.ofSeconds(30)
    }

    private val longWait = WebDriverWait(driver, LONG_TIMEOUT)

    fun ensureVisible(): ThemeToggleComponent {
        if (isAlreadyPresent()) return this

        for (trigger in driver.findElements(NAV_TRIGGERS)) {
            try {
                if (!trigger.isDisplayed) continue
                actions.moveToElement(trigger).perform()
                if (waitBriefly()) return this
                try {
                    trigger.click()
                    if (waitBriefly()) return this
                } catch (e: Exception) {
                    // try next candidate
                }
            } catch (e: Exception) {
                continue
            }
        }
        return this
    }

    fun click(): ThemeToggleComponent {
        val previousAria = readAriaPressedSnapshot()
        repeat(5) {
            try {
                val element = waitForToggleElement()
                scrollIntoView(element)
                try {
                    element.click()
                } catch (e: StaleElementReferenceException) {
                    return@repeat
                } catch (e: Exception) {
                    val fresh = waitForToggleElement()
                    jsClick(fresh)
                }
                if (waitForAriaPressedToChange(previousAria)) return this
            } catch (e: StaleElementReferenceException) {
                // retry with a freshly located element
            }
        }
        return this
    }

    private fun readAriaPressedSnapshot(): String = try {
        locateToggleOrNull()?.getAttribute("aria-pressed") ?: ""
    } catch (e: StaleElementReferenceException) {
        ""
    }

    private fun waitForAriaPressedToChange(previous: String): Boolean = try {
        WebDriverWait(driver, Duration.ofSeconds(10)).until {
            try {
                val current = locateToggleOrNull()?.getAttribute("aria-pressed") ?: return@until false
                current != previous
            } catch (e: StaleElementReferenceException) {
                false
            }
        }
        true
    } catch (e: TimeoutException) {
        false
    }

    fun classNames(): String = readAttributeWithRetry("class")

    fun ariaPressed(): String = readAttributeWithRetry("aria-pressed")

    private fun readAttributeWithRetry(attr: String): String {
        repeat(5) {
            try {
                return waitForToggleElement().getAttribute(attr) ?: ""
            } catch (e: StaleElementReferenceException) {
                // retry on stale ref
            }
        }
        return waitForToggleElement().getAttribute(attr) ?: ""
    }

    fun isToggled(): Boolean = longWait.until {
        try {
            val el = locateToggleOrNull() ?: return@until false
            val classes = el.getAttribute("class") ?: ""
            val pressed = el.getAttribute("aria-pressed") ?: ""
            classes.contains(TOGGLED_CLASS) && pressed == "true"
        } catch (e: StaleElementReferenceException) {
            false
        }
    }

    fun isUntoggled(): Boolean = longWait.until {
        try {
            val el = locateToggleOrNull() ?: return@until false
            val classes = el.getAttribute("class") ?: ""
            val pressed = el.getAttribute("aria-pressed") ?: ""
            !classes.contains(TOGGLED_CLASS) && pressed == "false"
        } catch (e: StaleElementReferenceException) {
            false
        }
    }

    private fun isAlreadyPresent(): Boolean = locateToggleOrNull()?.isDisplayed == true

    private fun waitBriefly(): Boolean {
        return try {
            WebDriverWait(driver, Duration.ofSeconds(2)).until {
                locateToggleOrNull()?.isDisplayed == true
            }
            true
        } catch (e: TimeoutException) {
            false
        }
    }

    private fun waitForToggleElement(): WebElement {
        return try {
            longWait.until(ExpectedConditions.presenceOfElementLocated(TOGGLE_BTN))
        } catch (e: TimeoutException) {
            locateInShadowDom() ?: throw e
        }
    }

    private fun locateToggleOrNull(): WebElement? {
        return try {
            driver.findElement(TOGGLE_BTN)
        } catch (e: NoSuchElementException) {
            locateInShadowDom()
        }
    }

    private fun locateInShadowDom(): WebElement? {
        val js = """
            const sel = "button[data-theme-toggle], button[title='Toggle theme']";
            const direct = document.querySelector(sel);
            if (direct) return direct;
            const all = document.querySelectorAll('*');
            for (const el of all) {
                if (el.shadowRoot) {
                    const found = el.shadowRoot.querySelector(sel);
                    if (found) return found;
                }
            }
            return null;
        """.trimIndent()
        val result = (driver as JavascriptExecutor).executeScript(js)
        return result as? WebElement
    }
}
