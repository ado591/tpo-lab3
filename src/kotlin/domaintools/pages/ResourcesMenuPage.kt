package domaintools.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class ResourcesMenuPage(driver: WebDriver, wait: WebDriverWait, actions: Actions) : BasePage(driver, wait, actions) {

    companion object {
        private val BLOG_ITEM = By.xpath("//a[contains(normalize-space(),'Blog')]")
        private val WEBINARS_ITEM = By.xpath("//a[contains(normalize-space(),'Webinar')]")
        private val PODCASTS_ITEM = By.xpath("//a[contains(normalize-space(),'Podcast')]")
        private val WHITE_PAPERS_ITEM = By.xpath(
            "//a[contains(normalize-space(),'White') or contains(normalize-space(),'Paper')]"
        )
        private val BLOG_LINK = By.xpath("//a[contains(@href,'blog')]")
    }

    fun isBlogItemVisible(): Boolean = findVisible(BLOG_ITEM).isDisplayed
    fun isWebinarsItemVisible(): Boolean = findVisible(WEBINARS_ITEM).isDisplayed
    fun isPodcastsItemVisible(): Boolean = findVisible(PODCASTS_ITEM).isDisplayed
    fun isWhitePapersItemVisible(): Boolean = findVisible(WHITE_PAPERS_ITEM).isDisplayed
}
