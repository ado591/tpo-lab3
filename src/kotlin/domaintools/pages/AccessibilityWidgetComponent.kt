package domaintools.pages

import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.StaleElementReferenceException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class AccessibilityWidgetComponent(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private const val TRIGGER_SELECTOR = "[data-testid='acsb-trigger'], [part='acsb-trigger']"
        private const val WIDGET_TITLE_SELECTOR = "[data-acsb='widget'] span.title, span.title"
        private const val WIDGET_ROOT_SELECTOR = "[data-acsb='widget']"
        private const val CLOSE_SELECTOR = "[aria-label='Close Accessibility Interface']"
        private val LONG_TIMEOUT = Duration.ofSeconds(45)

        // values match data-test attributes inside the widget shadow root
        const val PROFILE_SEIZURE = "seizures"
        const val PROFILE_VISION = "vision"
        const val PROFILE_ADHD = "adhd"
        const val PROFILE_COGNITIVE = "cognitive"
        const val PROFILE_BLIND = "blind"
        const val PROFILE_KEYBOARD = "motor"
        const val PROFILE_SENIOR = "senior"

        private const val DEEP_FIND_SCRIPT = """
            const sel = arguments[0];
            const find = (root) => {
                try {
                    const direct = root.querySelector(sel);
                    if (direct) return direct;
                } catch (e) { /* invalid in this context */ }
                const all = root.querySelectorAll('*');
                for (const node of all) {
                    if (node.shadowRoot) {
                        const found = find(node.shadowRoot);
                        if (found) return found;
                    }
                }
                return null;
            };
            return find(document);
        """

        private const val DEEP_EXISTS_SCRIPT = """
            const sel = arguments[0];
            const find = (root) => {
                try {
                    if (root.querySelector(sel)) return true;
                } catch (e) { /* ignore */ }
                const all = root.querySelectorAll('*');
                for (const node of all) {
                    if (node.shadowRoot) {
                        if (find(node.shadowRoot)) return true;
                    }
                }
                return false;
            };
            return find(document);
        """
    }

    private val longWait = WebDriverWait(driver, LONG_TIMEOUT)

    fun clickTrigger(): AccessibilityWidgetComponent {
        retryOnStale { click(TRIGGER_SELECTOR) }
        waitForDeep(WIDGET_ROOT_SELECTOR)
        return this
    }

    fun widgetTitleText(): String = waitForDeep(WIDGET_TITLE_SELECTOR).text

    fun isWidgetOpen(): Boolean = deepExists(WIDGET_ROOT_SELECTOR)

    fun close(): AccessibilityWidgetComponent {
        runCatching { retryOnStale { click(CLOSE_SELECTOR) } }
        return this
    }

    fun toggleProfile(profileId: String): AccessibilityWidgetComponent {
        val selector = "[data-test='$profileId'][role='switch']"
        retryOnStale { click(selector) }
        return this
    }

    fun isProfileActive(profileId: String): Boolean {
        val activeSelector = "[data-test='$profileId'][role='switch'][aria-checked='true']"
        return longWait.until<Boolean> {
            try { deepExists(activeSelector) } catch (e: StaleElementReferenceException) { false }
        }
    }

    fun isProfileInactive(profileId: String): Boolean {
        val inactiveSelector = "[data-test='$profileId'][role='switch'][aria-checked='false']"
        return longWait.until<Boolean> {
            try { deepExists(inactiveSelector) } catch (e: StaleElementReferenceException) { false }
        }
    }

    private fun click(selector: String) {
        val element = waitForDeep(selector)
        scrollIntoView(element)
        try {
            element.click()
        } catch (e: Exception) {
            jsClick(element)
        }
    }

    private fun deepFind(selector: String): WebElement? {
        val result = (driver as JavascriptExecutor).executeScript(DEEP_FIND_SCRIPT, selector)
        return result as? WebElement
    }

    private fun deepExists(selector: String): Boolean {
        val result = (driver as JavascriptExecutor).executeScript(DEEP_EXISTS_SCRIPT, selector)
        return result == true
    }

    private fun waitForDeep(selector: String): WebElement = longWait.until<WebElement?> {
        try {
            deepFind(selector)
        } catch (e: StaleElementReferenceException) {
            null
        }
    }!!

    private fun retryOnStale(action: () -> Unit) {
        var attempts = 0
        while (true) {
            try { action(); return }
            catch (e: StaleElementReferenceException) {
                if (++attempts >= 5) throw e
                Thread.sleep(200)
            }
        }
    }
}
