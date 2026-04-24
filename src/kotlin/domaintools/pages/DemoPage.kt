package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.Select
import org.openqa.selenium.support.ui.WebDriverWait

class DemoPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val FORM = By.tagName("form")
        private val EMAIL = By.xpath(
            "//input[@id='Email' or @name='Email' or @type='email']"
        )
        private val COMPANY = By.xpath(
            "//input[@id='Company' or @name='Company']"
        )
        private val INQUIRY_TYPE = By.xpath(
            "//select[@id='Contact_Inquiry_Type__c' or @name='Contact_Inquiry_Type__c']"
        )
        private val PHONE = By.xpath(
            "//input[@id='Phone' or @name='Phone']"
        )
        private val COMMENTS = By.xpath(
            "//input[@id='Comments' or @name='Comments']"
        )
        private val FIRST_NAME = By.xpath(
            "//input[@id='FirstName' or @name='FirstName']"
        )
        private val LAST_NAME = By.xpath(
            "//input[@id='LastName' or @name='LastName']"
        )
        private val JOB_TITLE = By.xpath(
            "//input[@id='Title' or @name='Title']"
        )
        private val COUNTRY = By.xpath(
            "//select[@id='Country' or @name='Country']"
        )
        private val SUBMIT_BTN = By.cssSelector("button.mktoButton")
        private val INVALID_FIELDS = By.cssSelector("input:invalid, input[aria-invalid='true']")
        private val EMAIL_INVALID = By.cssSelector("input[type='email']:invalid")
        private val ERROR_MESSAGE = By.cssSelector(".error, .alert, [class*='error'], [class*='invalid'], [role='alert']")
    }

    fun open(baseUrl: String): DemoPage {
        driver.get("$baseUrl/demo")
        wait.until(ExpectedConditions.presenceOfElementLocated(FORM))
        return this
    }

    fun isOnDemoPath(): Boolean = currentUrl().contains("/demo", ignoreCase = true)

    fun isFormDisplayed(): Boolean = findPresent(FORM).isDisplayed

    fun isEmailFieldVisible(): Boolean = findVisible(EMAIL).isDisplayed
    fun isCompanyFieldVisible(): Boolean = findVisible(COMPANY).isDisplayed
    fun isPhoneFieldVisible(): Boolean = findVisible(PHONE).isDisplayed
    fun isCommentSectionVisible(): Boolean = findVisible(COMMENTS).isDisplayed
    fun isSubmitButtonVisible(): Boolean = findVisible(SUBMIT_BTN).isDisplayed

    fun isSuccessRedirect(): Boolean {
        wait.until(ExpectedConditions.urlContains("thank-you-demo"))
        return currentUrl().contains("thank-you-demo", ignoreCase = true)
    }

    fun submit(): DemoPage {
        val btn = findClickable(SUBMIT_BTN)
        (driver as JavascriptExecutor).executeScript("arguments[0].scrollIntoView(true);", btn)
        (driver as JavascriptExecutor).executeScript("arguments[0].click();", btn)
        return this
    }

    fun hasValidationErrors(): Boolean =
        findAll(INVALID_FIELDS).isNotEmpty() ||
            findAll(ERROR_MESSAGE).any { it.isDisplayed && it.text.isNotBlank() }

    fun hasEmailFormatError(): Boolean =
        findAll(EMAIL_INVALID).isNotEmpty() ||
            pageSource().contains("valid email", ignoreCase = true) ||
            pageSource().contains("Please enter", ignoreCase = true)

    fun fillFirstName(value: String): DemoPage {
        val field = findClickable(FIRST_NAME)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillLastName(value: String): DemoPage {
        val field = findClickable(LAST_NAME)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillJobTitle(value: String): DemoPage {
        val field = findClickable(JOB_TITLE)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillEmail(value: String): DemoPage {
        val field = findClickable(EMAIL)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillCompany(value: String): DemoPage {
        val field = findClickable(COMPANY)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillPhone(value: String): DemoPage {
        val field = findClickable(PHONE)
        field.clear()
        field.sendKeys(value)
        return this
    }

    fun fillInquiryType(value: String): DemoPage {
        val select = Select(findVisible(INQUIRY_TYPE))
        select.selectByVisibleText(value)
        return this
    }

    fun fillCountry(value: String): DemoPage {
        val select = Select(findVisible(COUNTRY))
        select.selectByVisibleText(value)
        return this
    }

    fun emailValue(): String = findClickable(EMAIL).getAttribute("value") ?: ""
    fun commentsValue(): String = findClickable(COMMENTS).getAttribute("value") ?: ""
    fun companyValue(): String = findClickable(COMPANY).getAttribute("value") ?: ""
    fun phoneValue(): String = findClickable(PHONE).getAttribute("value") ?: ""
}
