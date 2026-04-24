package domaintools

import domaintools.pages.DemoPage
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("Запрос демонстрации продукта (Get a Demo)")
class UC05RequestDemoTest : BaseTest() {

    private fun demoPage() = DemoPage(driver, wait, actions).open(baseUrl)

    @Test
    @DisplayName("После клика на 'Request a Demo' открывается страница с формой")
    fun demoButtonLeadsToFormPage() {
        assertTrue(demoPage().isFormDisplayed(), "Форма запроса демо не найдена на странице")
    }

    @Test
    @DisplayName("Валидация: попытка отправить пустую форму показывает ошибки")
    fun emptyFormSubmitShowsValidationErrors() {
        val page = demoPage().submit()
        assertTrue(
            page.hasValidationErrors(),
            "При отправке пустой формы не появилось сообщений об ошибках"
        )
    }

    @Test
    @DisplayName("Заполнение информации о клиенте")
    fun fillRequiredFormFields() {
        val page = demoPage()
            .fillEmail("zubenko.mikhail@example.com")
            .fillCompany("Tune it")

        assertEquals("zubenko.mikhail@example.com", page.emailValue())
        assertEquals("Tune it", page.companyValue())
    }

    @Test
    @DisplayName("Запрос демо: Happy Path")
    fun requestDemoHappyPath() {
        val page = demoPage()
            .fillFirstName("Mikhail")
            .fillLastName("Zubenko")
            .fillJobTitle("crudoshlep")
            .fillEmail("zubenko.mikhail@example.com")
            .fillCompany("Tune it")
            .fillPhone("+79959929900")
            .fillInquiryType("Fraud")
            .fillCountry("Albania")
            .submit()
        assertTrue(
            page.isSuccessRedirect(),
            "Редирект на страницу thank-you-demo не произошёл после отправки формы"
        )
    }

    @Test
    @DisplayName("Валидация: некорректный email не проходит проверку")
    fun invalidEmailFailsValidation() {
        val page = demoPage().fillEmail("not-an-email").submit()
        assertTrue(page.hasEmailFormatError(), "Некорректный email не вызвал ошибку валидации")
    }
}
