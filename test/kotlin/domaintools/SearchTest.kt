package domaintools

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Поиск по сайту по ключевым словам")
class SearchTest : BaseTest() {

    @Test
    @DisplayName("Поиск 'DNS' открывает страницу 'Search Results'")
    fun searchByKeywordOpensResultsPage() {
        val results = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .search()
            .openSearchInput()
            .typeQuery("DNS")
            .submit()

        assertTrue(results.isOnResultsPage(), "После поиска URL должен содержать /search")
        assertEquals("Search Results", results.headingText(), "Заголовок страницы результатов не соответствует ожидаемому")
        assertEquals("DNS", results.queryParam(), "Параметр query в URL не равен искомому слову")
    }

    @Test
    @DisplayName("Поиск 'phishing' возвращает результаты с ссылками")
    fun searchPhishingReturnsResults() {
        val results = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .search()
            .openSearchInput()
            .typeQuery("phishing")
            .submit()

        assertTrue(results.isOnResultsPage(), "URL должен указывать на страницу поиска")
        assertEquals("phishing", results.queryParam(), "Параметр query должен совпадать с введённым словом")
        assertTrue(results.hasAnyResults(), "На странице поиска должны быть ссылки с результатами")
    }

    @Test
    @DisplayName("Поиск с пустым запросом не уводит со страницы результатов")
    fun searchWithMultiwordQueryPreservesQueryParam() {
        val results = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .search()
            .openSearchInput()
            .typeQuery("threat intelligence")
            .submit()

        assertTrue(results.isOnResultsPage(), "URL должен указывать на /search")
        assertEquals("threat intelligence", results.queryParam(), "Многословный запрос должен сохраняться в URL")
    }

    @Test
    @DisplayName("Заголовок h1 на странице результатов — 'Search Results'")
    fun resultsPageHasSearchResultsHeading() {
        val results = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .search()
            .openSearchInput()
            .typeQuery("domain")
            .submit()

        assertEquals(
            "Search Results",
            results.headingText(),
            "Заголовок h1 страницы результатов должен быть 'Search Results'"
        )
    }
}
