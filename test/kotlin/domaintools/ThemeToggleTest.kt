package domaintools

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Переключение темы (Toogle theme)")
class ThemeToggleTest : BaseTest() {

    @Test
    @DisplayName("После одного клика тема переключается в тёмную (toggled, aria-pressed=true)")
    fun singleClickEnablesDarkTheme() {
        val toggle = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .themeToggle()
            .ensureVisible()
            .click()

        assertTrue(toggle.isToggled(), "Тема не переключилась в тёмную после первого клика")

        val classes = toggle.classNames()
        assertTrue(
            classes.contains("theme-toggle--toggled"),
            "Ожидался класс 'theme-toggle--toggled', получено: '$classes'"
        )
        assertEquals("true", toggle.ariaPressed(), "aria-pressed должен быть 'true' после первого клика")
    }

    @Test
    @DisplayName("После второго клика тема возвращается в светлую (без toggled, aria-pressed=false)")
    fun secondClickRevertsToLightTheme() {
        val toggle = homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .themeToggle()
            .ensureVisible()
            .click()
            .click()

        assertTrue(toggle.isUntoggled(), "Тема не вернулась в светлую после второго клика")

        val classes = toggle.classNames()
        assertFalse(
            classes.contains("theme-toggle--toggled"),
            "Класс 'theme-toggle--toggled' не должен присутствовать, получено: '$classes'"
        )
        assertEquals("false", toggle.ariaPressed(), "aria-pressed должен быть 'false' после второго клика")
    }
}
