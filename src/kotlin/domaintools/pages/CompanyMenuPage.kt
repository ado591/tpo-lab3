package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class CompanyMenuPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val ABOUT_ITEM = By.xpath("//a[contains(normalize-space(),'About')]")
        private val CAREERS_ITEM = By.xpath("//a[contains(normalize-space(),'Career')]")
        private val NEWSROOM_ITEM = By.xpath("//a[contains(normalize-space(),'News')]")
        private val COMPANY_TRIGGER = By.xpath(
            "//*[contains(normalize-space(),'Company') and (self::a or self::button or self::span)]"
        )
        private val ABOUT_LINK = By.xpath(
            "//a[contains(@href,'/company/about') or contains(@href,'company/about')]"
        )
        private val CAREERS_LINK = By.xpath("//a[contains(@href,'career') or contains(@href,'job')]")
    }

    fun isAboutItemVisible(): Boolean = findVisible(ABOUT_ITEM).isDisplayed
    fun isCareersItemVisible(): Boolean = findVisible(CAREERS_ITEM).isDisplayed
    fun isNewsroomItemVisible(): Boolean = findVisible(NEWSROOM_ITEM).isDisplayed

    fun clickAbout(): AboutPage {
        runCatching { hoverOver(findVisible(COMPANY_TRIGGER)) }
        navigateViaLink(ABOUT_LINK, "about")
        return AboutPage(driver, wait, actions)
    }

    fun clickCareers(): BasePage {
        findClickable(CAREERS_LINK).click()
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")))
        return BasePage(driver, wait, actions)
    }
}
