package domaintools

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Открытие и проверка главной страницы")
class UC01HomepageTest : BaseTest() {

    @Test
    @DisplayName("Заголовок вкладки содержит 'DomainTools'")
    fun titleContainsDomainTools() {
        val page = homePage().openAndWaitTitle(baseUrl)
        assertTrue(page.title().contains("DomainTools", ignoreCase = true))
    }

    @Test
    @DisplayName("Кнопка 'Login' отображается в шапке")
    fun loginButtonIsVisible() {
        val page = homePage().open(baseUrl)
        assertTrue(page.isLoginButtonVisible(), "Кнопка 'Login' не найдена")
    }
}
