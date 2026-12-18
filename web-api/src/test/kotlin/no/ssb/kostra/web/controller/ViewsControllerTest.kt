package no.ssb.kostra.web.controller

import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe
import io.micronaut.context.ApplicationContext
import io.micronaut.core.type.Argument
import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpStatus
import io.micronaut.http.client.HttpClient
import io.micronaut.runtime.server.EmbeddedServer

class ViewsControllerTest : BehaviorSpec() {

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

        Given("index") {
            val request: HttpRequest<Any> = HttpRequest.GET("/")

            When("request") {
                val response = client.toBlocking().exchange(request, Argument.of(Any::class.java))

                Then("response should be OK") {
                    response.status shouldBe HttpStatus.OK
                }
            }
        }
    }
}
