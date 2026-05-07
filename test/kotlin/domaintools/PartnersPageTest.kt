package domaintools

import domaintools.pages.PartnersPage
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Раздел Partners")
class PartnersPageTest : BaseTest() {

    private fun partnersPage(): PartnersPage = PartnersPage(driver, wait, actions)

    @Test
    @DisplayName("Прямое открытие /partners загружает страницу партнёрской программы")
    fun directOpenLoadsPartnersPage() {
        val page = partnersPage().open(baseUrl)

        assertTrue(
            page.currentUrl().contains("partners", ignoreCase = true),
            "Текущий URL должен содержать 'partners', получено: '${page.currentUrl()}'"
        )
        assertTrue(page.h1Text().isNotBlank(), "Заголовок H1 страницы Partners пуст")
    }

    @Test
    @DisplayName("Страница Partners содержит ключевые секции и CTA")
    fun partnersPageContainsKeySections() {
        val page = partnersPage().open(baseUrl)

        assertTrue(page.h1Text().isNotBlank(), "H1 на странице Partners не найден")
        assertTrue(
            page.hasPartnerContent(),
            "На странице Partners не найдено упоминания о партнёрской программе"
        )
        assertTrue(
            page.hasCtaLinks(),
            "На странице Partners нет ни одной CTA-ссылки или кнопки"
        )
    }
}
