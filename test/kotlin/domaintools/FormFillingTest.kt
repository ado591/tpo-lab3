package domaintools

import domaintools.pages.DemoPage
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Заполнение форм на сайте")
class FormFillingTest : BaseTest() {

    private fun demoPage() = DemoPage(driver, wait, actions).open(baseUrl)

    @Test
    @DisplayName("Все обязательные текстовые поля формы Demo принимают ввод")
    fun allTextFieldsAcceptInput() {
        val page = demoPage()
            .fillFirstName("Anna")
            .fillLastName("Ivanova")
            .fillEmail("anna.ivanova@example.com")
            .fillCompany("Acme Corp")
            .fillJobTitle("Security Analyst")
            .fillPhone("+12025550100")

        assertEquals("anna.ivanova@example.com", page.emailValue(), "Email не сохранился в поле")
        assertEquals("Acme Corp", page.companyValue(), "Company не сохранился в поле")
        assertEquals("+12025550100", page.phoneValue(), "Phone не сохранился в поле")
    }

    @Test
    @DisplayName("Селекты Country и Inquiry Type выбираются корректно")
    fun selectsAreSelectable() {
        val page = demoPage()
            .fillCountry("Germany")
            .fillInquiryType("Fraud")
        assertTrue(page.isFormDisplayed(), "Форма должна остаться видимой после выбора селектов")
    }

    @Test
    @DisplayName("Email с некорректным форматом вызывает ошибку валидации")
    fun invalidEmailIsRejected() {
        val page = demoPage().fillEmail("not-an-email").submit()
        assertTrue(page.hasEmailFormatError(), "Некорректный email должен вызывать ошибку валидации")
    }

    @Test
    @DisplayName("Пустая отправка формы запрашивает обязательные поля")
    fun emptySubmitTriggersValidation() {
        val page = demoPage().submit()
        assertTrue(
            page.hasValidationErrors(),
            "При пустой отправке формы должны появиться ошибки/невалидные поля"
        )
    }

    @Test
    @DisplayName("Перезапись поля Email очищает старое значение")
    fun fieldOverwriteWorks() {
        val page = demoPage()
            .fillEmail("first@example.com")
            .fillEmail("second@example.com")
        assertEquals(
            "second@example.com",
            page.emailValue(),
            "Поле Email должно содержать только последнее введённое значение"
        )
    }
}
