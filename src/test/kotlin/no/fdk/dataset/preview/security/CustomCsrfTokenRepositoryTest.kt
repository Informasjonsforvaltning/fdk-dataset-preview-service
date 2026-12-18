package no.fdk.dataset.preview.security

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.springframework.mock.web.MockHttpServletRequest
import java.util.Base64

@Tag("unit")
class CustomCsrfTokenRepositoryTest {
    private val repository = CustomCsrfTokenRepository.withHttpOnlyFalse()

    @Test
    fun `generated token is 256 bits and unique`() {
        val request = MockHttpServletRequest()
        val token = repository.generateToken(request)

        assertEquals(32, Base64.getUrlDecoder().decode(token.token).size)
        assertNotEquals(token.token, repository.generateToken(request).token)
    }
}
