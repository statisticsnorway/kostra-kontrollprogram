package no.ssb.kostra.web.error

import io.kotest.assertions.assertSoftly
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import io.micronaut.context.ApplicationContext
import io.micronaut.http.HttpStatus
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.exceptions.HttpClientResponseException
import io.micronaut.runtime.server.EmbeddedServer

class ApiErrorResponseProcessorTest : BehaviorSpec() {

    private lateinit var embeddedServer: EmbeddedServer
    private lateinit var client: HttpClient

    init {
        beforeSpec {
            embeddedServer = ApplicationContext.run(EmbeddedServer::class.java)
            client = HttpClient.create(embeddedServer.url)
        }

        afterSpec {
            client.close()
            embeddedServer.close()
        }

        Given("ApiErrorResponseProcessor") {
            data class Case(
                val description: String,
                val url: String,
                val expectedHttpStatus: HttpStatus,
            )

            listOf(
                Case("non-existing URL", "/non-existing", HttpStatus.NOT_FOUND),
                Case("URL that throws exception", "/api/kontroller-skjema", HttpStatus.METHOD_NOT_ALLOWED),
            ).forEach { (description, url, expectedHttpStatus) ->

                When(description) {

                    val exception =
                        shouldThrow<HttpClientResponseException> {
                            client.toBlocking().exchange<Any>(url)
                        }

                    Then("receive API error") {
                        exception.status shouldBe expectedHttpStatus

                        assertSoftly(exception.response.getBody(ApiError::class.java).get()) {
                            errorType shouldBe ApiErrorType.SYSTEM_ERROR
                            httpStatusCode shouldBe expectedHttpStatus.code
                            url shouldBe url
                        }
                    }
                }
            }
        }
    }
}
