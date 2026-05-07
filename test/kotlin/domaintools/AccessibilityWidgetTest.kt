package domaintools

import domaintools.pages.AccessibilityWidgetComponent
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Виджет специальных возможностей (acsb-trigger)")
class AccessibilityWidgetTest : BaseTest() {

    private fun openWidget(): AccessibilityWidgetComponent =
        homePage()
            .open(baseUrl)
            .dismissCookieBanner()
            .accessibilityWidget()
            .clickTrigger()

    @Test
    @DisplayName("Клик по триггеру открывает виджет 'Accessibility Adjustments'")
    fun clickingTriggerOpensAccessibilityWidget() {
        val widget = openWidget()
        assertEquals(
            "Accessibility Adjustments",
            widget.widgetTitleText(),
            "Заголовок виджета не соответствует ожидаемому"
        )
        assertTrue(widget.isWidgetOpen(), "Виджет должен быть открыт")
    }

    @Test
    @DisplayName("Включение профиля 'ADHD Friendly' активирует кнопку")
    fun adhdFriendlyProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_ADHD)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_ADHD),
            "Профиль ADHD Friendly не помечен как активный после клика"
        )
    }

    @Test
    @DisplayName("Включение профиля 'Vision Impaired' активирует кнопку")
    fun visionImpairedProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_VISION)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_VISION),
            "Профиль Vision Impaired не помечен как активный после клика"
        )
    }

    @Test
    @DisplayName("Включение профиля 'Cognitive Disability' активирует кнопку")
    fun cognitiveDisabilityProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_COGNITIVE)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_COGNITIVE),
            "Профиль Cognitive Disability не помечен как активный после клика"
        )
    }

    @Test
    @DisplayName("Включение профиля 'Seizure Safe' активирует кнопку")
    fun seizureSafeProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_SEIZURE)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_SEIZURE),
            "Профиль Seizure Safe не помечен как активный после клика"
        )
    }

    @Test
    @DisplayName("Включение профиля 'Blind Users' активирует кнопку")
    fun blindUsersProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_BLIND)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_BLIND),
            "Профиль Blind Users не помечен как активный после клика"
        )
    }

    @Test
    @DisplayName("Включение профиля 'Keyboard Navigation' активирует кнопку")
    fun keyboardNavProfileActivates() {
        val widget = openWidget().toggleProfile(AccessibilityWidgetComponent.PROFILE_KEYBOARD)
        assertTrue(
            widget.isProfileActive(AccessibilityWidgetComponent.PROFILE_KEYBOARD),
            "Профиль Keyboard Navigation не помечен как активный после клика"
        )
    }
    
}
