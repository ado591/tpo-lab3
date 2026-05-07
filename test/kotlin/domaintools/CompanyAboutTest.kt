package domaintools

import domaintools.pages.AboutPage
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Раздел Company / About")
class CompanyAboutTest : BaseTest() {

    private fun aboutPage(): AboutPage = AboutPage(driver, wait, actions)

    @Test
    @DisplayName("Прямое открытие /company/about загружает страницу About")
    fun directOpenLoadsAboutPage() {
        val page = aboutPage().open(baseUrl)

        assertTrue(
            page.currentUrl().contains("about", ignoreCase = true),
            "Текущий URL должен содержать 'about', получено: '${page.currentUrl()}'"
        )
        assertTrue(page.h1Text().isNotBlank(), "Заголовок H1 страницы About пуст")
    }

    @Test
    @DisplayName("Навигация Company → About через выпадающее меню")
    fun companyMenuAboutNavigates() {
        val page = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .openCompanyDropdown()
            .clickAbout()

        assertTrue(
            page.currentUrl().contains("about", ignoreCase = true),
            "После выбора Company → About URL должен содержать 'about', получено: '${page.currentUrl()}'"
        )
    }

    @Test
    @DisplayName("Страница About содержит информацию о компании")
    fun aboutPageContainsCompanyInfo() {
        val page = aboutPage().open(baseUrl)

        assertTrue(page.h1Text().isNotBlank(), "H1 на странице About не найден")

        val text = page.bodyText().lowercase()
        val keywords = listOf("about", "domaintools", "mission", "company")
        assertTrue(
            keywords.any { text.contains(it) },
            "Контент страницы About не содержит ни одного ключевого слова: $keywords"
        )
    }
}
